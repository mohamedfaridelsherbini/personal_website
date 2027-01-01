#!/usr/bin/env python3
"""Decides what a run of main or develop should do. Run from the repository root.

gate.py check  <state dir> <branch>   prints "decision|reason"
    publish  code changed and BUILD_NUMBER went up since the last successful run
    tests    code changed, same BUILD_NUMBER: lint and test only
    skip     only ignored files changed
gate.py record <state dir> <branch>   remember this commit (one record per branch)
"""
import fnmatch
import json
import os
import re
import subprocess
import sys

VERSION_FILE = "version.properties"
IGNORED = ["*.md", "docs/*", "design/*"]


def git(*args):
    return subprocess.run(["git", *args], capture_output=True, text=True, check=True).stdout


def build_number():
    with open(VERSION_FILE) as f:
        return int(re.search(r"^BUILD_NUMBER=(\d+)", f.read(), re.M)[1])


def decide(last):
    if not last:
        return "publish", "no earlier successful run"
    try:
        # --no-renames: code moved into an ignored folder still counts as a change.
        changed = git("diff", "--name-only", "--no-renames", "-z", last["sha"], "HEAD").split("\0")
    except subprocess.CalledProcessError:
        changed = ["(the last recorded commit is gone)"]
    code = [p for p in changed if p and not any(fnmatch.fnmatchcase(p, rule) for rule in IGNORED)]
    if not code:
        return "skip", f"no code changes since {last['sha'][:7]}"
    now = build_number()
    if now <= last["build"]:
        return "tests", f"{len(code)} code files changed, build {now} not raised"
    return "publish", f"{len(code)} code files changed, build {last['build']} -> {now}"


def main(action, state_dir, branch):
    record = os.path.join(state_dir, f"{branch}.json")
    if action == "check":
        last = None
        if os.path.exists(record):
            with open(record) as f:
                last = json.load(f)
        print("|".join(decide(last)))
    elif action == "record":
        os.makedirs(state_dir, exist_ok=True)
        with open(record, "w") as f:
            json.dump({"sha": git("rev-parse", "HEAD").strip(), "build": build_number()}, f)
    else:
        sys.exit(f"unknown action: {action}")


if __name__ == "__main__":
    main(*sys.argv[1:])
