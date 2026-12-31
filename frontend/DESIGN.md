---
name: LinkForge
colors:
  surface: '#0b1326'
  surface-dim: '#0b1326'
  surface-bright: '#31394d'
  surface-container-lowest: '#060e20'
  surface-container-low: '#131b2e'
  surface-container: '#171f33'
  surface-container-high: '#222a3d'
  surface-container-highest: '#2d3449'
  on-surface: '#dae2fd'
  on-surface-variant: '#c7c4d7'
  inverse-surface: '#dae2fd'
  inverse-on-surface: '#283044'
  outline: '#908fa0'
  outline-variant: '#464554'
  surface-tint: '#c0c1ff'
  primary: '#c0c1ff'
  on-primary: '#1000a9'
  primary-container: '#8083ff'
  on-primary-container: '#0d0096'
  inverse-primary: '#494bd6'
  secondary: '#d0bcff'
  on-secondary: '#3c0091'
  secondary-container: '#571bc1'
  on-secondary-container: '#c4abff'
  tertiary: '#4cd7f6'
  on-tertiary: '#003640'
  tertiary-container: '#009eb9'
  on-tertiary-container: '#002f38'
  error: '#ffb4ab'
  on-error: '#690005'
  error-container: '#93000a'
  on-error-container: '#ffdad6'
  primary-fixed: '#e1e0ff'
  primary-fixed-dim: '#c0c1ff'
  on-primary-fixed: '#07006c'
  on-primary-fixed-variant: '#2f2ebe'
  secondary-fixed: '#e9ddff'
  secondary-fixed-dim: '#d0bcff'
  on-secondary-fixed: '#23005c'
  on-secondary-fixed-variant: '#5516be'
  tertiary-fixed: '#acedff'
  tertiary-fixed-dim: '#4cd7f6'
  on-tertiary-fixed: '#001f26'
  on-tertiary-fixed-variant: '#004e5c'
  background: '#0b1326'
  on-background: '#dae2fd'
  surface-variant: '#2d3449'
typography:
  headline-xl:
    fontFamily: Geist
    fontSize: 48px
    fontWeight: '600'
    lineHeight: 56px
    letterSpacing: -0.03em
  headline-xl-mobile:
    fontFamily: Geist
    fontSize: 32px
    fontWeight: '600'
    lineHeight: 40px
    letterSpacing: -0.02em
  headline-lg:
    fontFamily: Geist
    fontSize: 32px
    fontWeight: '600'
    lineHeight: 40px
    letterSpacing: -0.02em
  headline-lg-mobile:
    fontFamily: Geist
    fontSize: 24px
    fontWeight: '600'
    lineHeight: 32px
    letterSpacing: -0.01em
  headline-md:
    fontFamily: Geist
    fontSize: 24px
    fontWeight: '500'
    lineHeight: 32px
    letterSpacing: -0.015em
  headline-sm:
    fontFamily: Geist
    fontSize: 18px
    fontWeight: '500'
    lineHeight: 26px
    letterSpacing: -0.01em
  body-lg:
    fontFamily: Geist
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
  body-md:
    fontFamily: Geist
    fontSize: 14px
    fontWeight: '400'
    lineHeight: 20px
  body-sm:
    fontFamily: Geist
    fontSize: 12px
    fontWeight: '400'
    lineHeight: 18px
  code-lg:
    fontFamily: JetBrains Mono
    fontSize: 14px
    fontWeight: '500'
    lineHeight: 20px
  code-sm:
    fontFamily: JetBrains Mono
    fontSize: 12px
    fontWeight: '400'
    lineHeight: 16px
  label-md:
    fontFamily: JetBrains Mono
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
    letterSpacing: 0.04em
  label-sm:
    fontFamily: JetBrains Mono
    fontSize: 10px
    fontWeight: '500'
    lineHeight: 14px
    letterSpacing: 0.06em
rounded:
  sm: 0.125rem
  DEFAULT: 0.25rem
  md: 0.375rem
  lg: 0.5rem
  xl: 0.75rem
  full: 9999px
spacing:
  gutter: 1.25rem
  gutter-desktop: 1.5rem
  margin: 1rem
  margin-tablet: 2rem
  margin-desktop: 3rem
  space-xs: 0.25rem
  space-sm: 0.5rem
  space-md: 1rem
  space-lg: 1.5rem
  space-xl: 2.5rem
---

## Brand & Style

The brand identity targets software engineers, growth marketers, and DevOps professionals who prioritize infrastructure-grade reliability, low latency, and granular analytical insights. The experience evokes speed, developer empathy, and technical sophistication.

The visual style is a hybrid of Modern Technical Minimalism and Subtle Glassmorphism. Crisp, geometric structures ground dense telemetry grids, while translucent glass surfaces and restrained electric-violet illumination signal high-velocity routing and modern network infrastructure. Interface elements avoid decorative clutter, favoring functional density, crisp code-level typography, and clean contrast.

## Colors

The interface defaults to a dark mode optimized for telemetry monitoring and extended session use. 

- **Primary (`#6366F1` - Electric Indigo):** Represents action paths, primary routing triggers, link status signals, and core interactive states.
- **Secondary (`#8B5CF6` - Vivid Violet):** Used for elevated actions, batch operations, webhook notifications, and API key token highlights.
- **Tertiary (`#06B6D4` - Cyber Cyan):** Reserved for live traffic indicators, real-time analytics graphs, click rate spikes, and edge cache status badges.
- **Neutral (`#0F172A` - Midnight Slate):** Governs canvas backgrounds, tiered surfaces, and technical borders.

### Surface Color Mapping
- Canvas Base: `#0B0F19`
- Layer 1 Surface (Cards, Panels): `rgba(15, 23, 42, 0.7)` with subtle border strokes.
- Layer 2 Surface (Modals, Overlays, Popovers): `rgba(30, 41, 59, 0.85)`.
- Borders & Dividers: `rgba(148, 163, 184, 0.12)` for standard boundaries; `rgba(99, 102, 241, 0.35)` on active or focused states.

## Typography

The typographic hierarchy balances modern product legibility with developer-centric precision. 

- **Display & Body (`Geist`):** Delivers clean geometry, tight apertures, and balanced tracking across all analytical displays, parameter forms, and navigation panels.
- **Labels, Telemetry, and Identifiers (`JetBrains Mono`):** Applied to generated slugs, short links, HTTP status codes, API payload previews, QR payload parameters, and data visualization axes.
- **Capitalization Rule:** `label-sm` tokens are rendered in uppercase with wide letter tracking (`0.06em`) for status flags, system metrics, and protocol badges.

## Layout & Spacing

The platform uses a 12-column responsive fluid grid designed for high-density information display.

- **Desktop (>= 1280px):** 12-column grid with `margin-desktop` (3rem) and `gutter-desktop` (1.5rem). High-density layout splits analytics and active links across 8-column primary telemetry and 4-column side inspector panes.
- **Tablet (768px - 1279px):** 8-column grid with `margin-tablet` (2rem) and `gutter` (1.25rem). Secondary inspector drawers collapse into slide-out sheets or stacked blocks.
- **Mobile (< 768px):** 4-column grid with `margin` (1rem) and `gutter` (1.25rem). Data tables reflow into unified vertical link cards with inline telemetry chips.
- **Vertical Rhythm:** Multi-item groups inside panels use `space-sm` (8px). Sibling analytical metrics within widgets use `space-md` (16px). Major dashboard cards and modules maintain `space-lg` (24px) separation.

## Elevation & Depth

Visual hierarchy relies on restrained glassmorphism, surface translucency, and electric luminance rather than high-contrast dropshadows.

- **Base Canvas:** Deep, matte `#0B0F19` without elevation.
- **Layer 1 (Cards, Analytics Containers):** `background: rgba(15, 23, 42, 0.65)` layered with `backdrop-filter: blur(12px)`. Enclosed by a 1px border of `rgba(148, 163, 184, 0.08)`.
- **Layer 2 (Dropdowns, Floating Inspector, Tooltips):** `background: rgba(30, 41, 59, 0.85)` with `backdrop-filter: blur(16px)` and an ambient shadow: `0 12px 32px -8px rgba(0, 0, 0, 0.45)`.
- **Active / Accent Glow:** Interactive focus rings and focused cards apply an electric indigo aura: `0 0 0 1px rgba(99, 102, 241, 0.4)`, augmented by a subtle ambient bleed of `0 8px 24px -4px rgba(99, 102, 241, 0.15)`.

## Shapes

The design system employs a soft, technical shape language (`roundedness: 1`). Radii are kept compact to mirror engineering consoles, terminal windows, and IDE interfaces.

- **Micro elements (Badges, Chips, Code Snippets):** `0.25rem` (4px).
- **Controls & Inputs (Buttons, Field Elements, Slugs):** `0.25rem` (4px) to `0.5rem` (8px).
- **Surface Containers (Cards, Modals, Flyouts):** `0.5rem` (8px) using `rounded-lg`.
- **Hero Containers / Large Drawers:** `0.75rem` (12px) using `rounded-xl`.

## Components

### Buttons
- **Primary:** Background of `#6366F1`, text `#FFFFFF`, font `Geist` weight 500. Focus: 2px ring of `#8B5CF6` with 2px offset. Hover: `#4F46E5`.
- **Secondary / Ghost:** Translucent background `rgba(255, 255, 255, 0.04)`, 1px border `rgba(148, 163, 184, 0.16)`, text `#F1F5F9`. Hover: `rgba(99, 102, 241, 0.12)` with border `#6366F1`.
- **Copy / Quick-Action Buttons:** Compact footprint (`28px` height) with monospaced micro-labels and immediate feedback state transitions (e.g., changing from slate to cyan on slug copy).

### Input Fields & URL Shortening Bar
- Monospace domain prefix lockup (`link.dev/`) in low-opacity slate, followed by editable slug field.
- Dark fill `rgba(15, 23, 42, 0.85)` with a 1px border of `rgba(148, 163, 184, 0.15)`.
- Focus state activates an electric indigo border with subtle edge lighting.
- Integrated keyboard shortcut indicators (e.g., `⌘K`, `Enter`) styled as small, bordered tags on the trailing edge.

### Chips & Protocol Badges
- Strict monospaced typography using `label-sm`.
- Status indicators feature a 6px status dot: green (`#10B981`) for live, red (`#EF4444`) for expired or broken destination, and cyan (`#06B6D4`) for rate-limited or monitored routes.
- Backgrounds use 10% opacity tints matching their respective semantic status colors.

### Cards & Analytical Widgets
- Backdrop-blurred translucent surfaces with 1px hairline borders.
- Header bars include title in `headline-sm`, trailing live traffic indicators, and compact duration pickers (`1h`, `24h`, `7d`, `30d`).
- Embedded charts feature subtle gradient fills below sparklines (Electric Indigo to transparent) without heavy grid lines.

### Lists & Link Tables
- High-density rows with zebra striping via `rgba(255, 255, 255, 0.01)`.
- Each row contains: short URL, target redirect URL with truncation, click sparkline, real-time counter, and quick-action triggers (QR, Webhook, Analytics, Delete).
- Hovering rows triggers an illumination line along the left border in `#6366F1`.

### Code & Payload Previews
- Terminal-inspired containers with a matte black background (`#070A11`), monospaced syntax highlights using `#06B6D4` (keys), `#818CF8` (strings), and `#A5B4FC` (values).
- Floating top-right one-click copy button with instant checkmark feedback.