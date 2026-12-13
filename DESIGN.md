---
version: alpha
name: Skills-led
description: Portfolio of Mohamed ElSherbini. Light page, white surfaces, graphite bands, blue for links and main actions.
colors:
  background: "#f7f8fa"
  surface: "#ffffff"
  graphite: "#20242b"
  slate: "#566171"
  mist: "#dce3ee"
  border: "#dce3ec"
  blue: "#2456a8"
typography:
  display:
    fontFamily: Manrope
    fontSize: clamp(40px, 7.2vw, 104px)
    fontWeight: "600"
    lineHeight: 1.04
  section:
    fontFamily: Manrope
    fontSize: 40px
    fontWeight: "600"
    lineHeight: 1.2
  body:
    fontFamily: IBM Plex Sans
    fontSize: 16px
    fontWeight: "400"
    lineHeight: 1.6
rounded:
  control: 8px
  card: 16px
  showcase: 24px
spacing:
  gap: 24px
  section: 96px
  section-mobile: 56px
components:
  button-primary:
    backgroundColor: "{colors.blue}"
    textColor: "{colors.surface}"
    rounded: "{rounded.control}"
    height: 48px
    padding: "0 24px"
  card:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.graphite}"
    rounded: "{rounded.card}"
    padding: 32px
---

## Overview

This file describes the public site as it looks today. The values come from the "Skills-led home design" section of `bootstrap/src/main/resources/static/css/style.css`, where they are the `--ds-*` variables. The HTML is built in `infrastructure/.../web/view/components/`.

The same stylesheet still has older rules above that section, from a paper-and-blueprint design. The later rules override them. Do not build new work on the old variables.

## Colors

| Token | Use |
|---|---|
| `background` | Page |
| `surface` | Cards and alternate sections |
| `graphite` | Headings, dark bands, featured project card, footer |
| `slate` | Body text and captions |
| `mist` | Text on graphite |
| `border` | Card and section lines |
| `blue` | Links, main buttons, eyebrow labels |

The admin panel has its own dark style and does not follow this file.

## Typography

Manrope for headings, IBM Plex Sans for body text and controls. Headings use sentence case. Small eyebrow and status labels are uppercase.

## Layout

- Content width: 1200px, with 24px side padding (20px on phones)
- Section spacing: 96px, 56px on phones
- Grids become one column below 960px
- Buttons are at least 48px high

## Shapes

8px radius on buttons and tags, 16px on cards, 24px on the large project cards. The portrait is a circle.

## Motion

Cards lift slightly on hover. A welcome card and a contact companion animate on the home page. With `prefers-reduced-motion`, transitions stop.

## Do and don't

- Use the `--ds-*` variables for color.
- Keep headings in sentence case.
- Add German text for any new interface label.
- Update the snapshots after changing markup.
