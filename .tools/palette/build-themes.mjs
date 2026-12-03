/**
 * Emits web/front/public/styles/themes.css from one role table.
 *
 * Usage: node .tools/palette/build-themes.mjs [--check]
 *   --check  fail (exit 1) when any audited pair misses its WCAG threshold
 *
 * Selector scheme, and why it is not simply `:root[data-theme]` everywhere:
 *   light, seasky     :root, html[data-theme="seasky"]                  (0,1,0) + (0,1,1)
 *   light, other      : html[data-theme="<theme>"]                      (0,1,1)
 *   dark,  seasky     : html[data-theme="seasky"][data-mode="dark"],
 *                       html[data-mode="dark"]:not([data-theme])         (0,2,1)
 *   dark,  other      : html[data-theme="<theme>"][data-mode="dark"]    (0,2,1)
 *
 * Dark blocks carry one more attribute, so they outrank every light block
 * regardless of source order; `:root` stays as the no-JS fallback and loses
 * to any explicit theme attribute. Nothing depends on stylesheet order here.
 */

import { mkdirSync, writeFileSync } from 'node:fs';
import { tone, contrast, overlay } from './model.mjs';

const OUT = new URL('../../web/front/public/styles/themes.css', import.meta.url);

// Hue + chroma peaks per theme; neutral chroma stays near zero so surfaces read
// as tinted gray rather than as color (§3.2 of docs/ui-design.md).
const THEMES = {
  seasky: {
    label: '海天 SeaSky',
    palettes: {
      primary: [245, 0.155], secondary: [228, 0.07], tertiary: [196, 0.095],
      neutral: [245, 0.007], neutralVariant: [245, 0.016],
    },
  },
  starvast: {
    label: '星渺 StarVast',
    palettes: {
      primary: [268, 0.038], secondary: [268, 0.022], tertiary: [250, 0.055],
      neutral: [270, 0.005], neutralVariant: [270, 0.011],
    },
  },
  purpleraccoon: {
    label: '紫狸 PurpleRaccoon',
    palettes: {
      primary: [300, 0.15], secondary: [322, 0.075], tertiary: [262, 0.1],
      neutral: [300, 0.008], neutralVariant: [300, 0.017],
    },
  },
};

// Status and brand accent palettes are shared by every theme: error means error
// regardless of skin, and the logo's yellow is the product mark, not a theme hue.
const STATUS = {
  error: [28, 0.17], success: [148, 0.13], warning: [85, 0.15], brand: [95, 0.16],
};

const DARK = Symbol('dark');

// [lightFamily, lightTone, darkFamily, darkTone] — family is a ramp name.
const C = (family, light, dark) => ({
  [0]: [family, light],
  [DARK]: dark === undefined ? [family, light + 50] : [family, dark],
});
const fam = (lightFamily, lightTone, darkFamily, darkTone) => ({ light: [lightFamily, lightTone], dark: [darkFamily, darkTone] });

const ROLES = {
  // surfaces: elevation steps away from the surface tone in both modes,
  // so a raised card is darker than the page in light and lighter in dark.
  background: fam('neutral', 92, 'neutral', 4),
  surface: fam('neutral', 98, 'neutral', 8),
  'surface-dim': fam('neutral', 87, 'neutral', 6),
  'surface-bright': fam('neutral', 100, 'neutral', 24),
  'surface-container-lowest': fam('neutral', 100, 'neutral', 6),
  'surface-container-low': fam('neutral', 96, 'neutral', 10),
  'surface-container': fam('neutral', 94, 'neutral', 12),
  'surface-container-high': fam('neutral', 90, 'neutral', 17),
  'surface-container-highest': fam('neutral', 87, 'neutral', 22),

  // text scale
  'text-primary': fam('neutral', 10, 'neutral', 90),
  'on-surface': fam('neutral', 10, 'neutral', 90),
  'text-secondary': fam('neutral', 30, 'neutral', 80),
  'on-surface-variant': fam('neutral', 30, 'neutral', 80),
  'text-muted': fam('neutral', 40, 'neutral', 70),
  'text-disabled': fam('neutral', 70, 'neutral', 50),
  'inverse-on-surface': fam('neutral', 95, 'neutral', 20),

  // lines: strong carries text, subtle is decoration only (§3.3)
  'border-strong': fam('neutralVariant', 48, 'neutralVariant', 60),
  'outline': fam('neutralVariant', 48, 'neutralVariant', 60),
  'border-subtle': fam('neutralVariant', 80, 'neutralVariant', 30),
  'outline-variant': fam('neutralVariant', 80, 'neutralVariant', 30),
  'focus-ring': fam('primary', 40, 'primary', 80),

  // Light accents stop at tone 34 rather than the M3 baseline 40. An accent
  // doubles as the text color of text/outline buttons, and its own 8-12% state
  // layer sits between that text and the surface — at tone 40 the worst pair
  // (surface-dim + 12%) measures 3.92 and fails AA, and tone 36 only reaches
  // 4.51, close enough to the line that rounding elsewhere could tip it back
  // under. Tone 34 measures 4.83 with no visible change in hue (see the
  // `state` rows of the audit); anything lower starts washing out the brand.
  primary: fam('primary', 34, 'primary', 80),
  'on-primary': fam('neutral', 100, 'primary', 20),
  'primary-container': fam('primary', 90, 'primary', 30),
  'on-primary-container': fam('primary', 10, 'primary', 90),
  'surface-tint': fam('primary', 34, 'primary', 80),

  secondary: fam('secondary', 34, 'secondary', 80),
  'on-secondary': fam('neutral', 100, 'secondary', 20),
  'secondary-container': fam('secondary', 90, 'secondary', 30),
  'on-secondary-container': fam('secondary', 10, 'secondary', 90),

  tertiary: fam('tertiary', 34, 'tertiary', 80),
  'on-tertiary': fam('neutral', 100, 'tertiary', 20),
  'tertiary-container': fam('tertiary', 90, 'tertiary', 30),
  'on-tertiary-container': fam('tertiary', 10, 'tertiary', 90),

  // status: identity state, never decoration (§3.4)
  error: fam('error', 34, 'error', 80),
  // status text is read mid-scan, so it takes the same headroom as accents
  // and then one stop more: error@12% over surface-dim is the tightest pair.
  'on-error': fam('neutral', 100, 'error', 20),
  'error-container': fam('error', 90, 'error', 30),
  'on-error-container': fam('error', 10, 'error', 90),
  success: fam('success', 34, 'success', 80),
  'on-success': fam('neutral', 100, 'success', 20),
  'success-container': fam('success', 90, 'success', 30),
  'on-success-container': fam('success', 10, 'success', 90),
  warning: fam('warning', 35, 'warning', 80),
  'on-warning': fam('neutral', 100, 'warning', 20),
  'warning-container': fam('warning', 90, 'warning', 30),
  'on-warning-container': fam('warning', 10, 'warning', 90),

  // 启动页是品牌时刻，不是主题的一部分：黄块是产品标记，星形是从黄块里挖空的，
  // 挖空处画的就是启动页底色。两者都固定，启动页在亮色模式下也保持深底——
  // 一旦让它跟随主题，浅色底上的 #f5d327 与底色只有 1.2:1，色块会整个糊掉。
  // 这几个角色刻意在两种模式下取同一值。
  'splash-surface': fam('neutral', 6, 'neutral', 6),
  'on-splash': fam('neutral', 94, 'neutral', 94),
  'on-splash-muted': fam('neutral', 72, 'neutral', 72),
  'brand-accent': fam('brand', 85, 'brand', 85),
  'on-brand-accent': fam('brand', 15, 'brand', 15),

  'inverse-surface': fam('neutral', 20, 'neutral', 90),
  'inverse-primary': fam('primary', 80, 'primary', 40),
  scrim: fam('neutral', 0, 'neutral', 0),
  shadow: fam('neutral', 0, 'neutral', 0),
};

// Text pairs, 3:1 boundary pairs, and — the part hand-written audits miss —
// the same pairs measured *with a state layer already composited on top*.
// A hovered text button is `accent` text over `accent@8-12%` over the surface;
// comparing only the resting colors is how a palette passes on paper and fails
// on screen.
const SURFACES = ['surface', 'background', 'surface-dim', 'surface-container-lowest',
  'surface-container-low', 'surface-container', 'surface-container-high', 'surface-container-highest'];

const TEXT_ROLES = ['text-primary', 'text-secondary', 'text-muted'];
const ACCENT_ROLES = ['primary', 'secondary', 'tertiary', 'error', 'success', 'warning'];
const FILLED_ROLES = ['primary', 'secondary', 'tertiary', 'error', 'success', 'warning'];
const STATE_ALPHAS = [0, 0.08, 0.12];

const AUDIT = [
  ...TEXT_ROLES.flatMap((role) => SURFACES.map((surface) => [role, surface, 4.5])),
  // accent as text, resting and under its own state layer
  ...ACCENT_ROLES.flatMap((role) => SURFACES.map((surface) => [role, surface, 4.5])),
  // on-X over a filled X, resting and with on-X as the state layer (M3 does this)
  ...FILLED_ROLES.map((role) => [`on-${role}`, role, 4.5]),
  // container pairs
  ...['primary', 'secondary', 'tertiary', 'error', 'success', 'warning']
    .map((role) => [`on-${role}-container`, `${role}-container`, 4.5]),
  // boundary / non-text, WCAG 1.4.11
  ['border-strong', 'surface', 3], ['border-strong', 'surface-container-lowest', 3],
  ['border-strong', 'surface-container', 3], ['border-strong', 'surface-container-highest', 3],
  ['focus-ring', 'surface', 3], ['focus-ring', 'surface-container', 3],
  // 启动页：黄块要能从深底上被认出来（WCAG 1.4.11 非文本图形），
  // 描边与文字则按正文标准。黄块本身是 logo，属于豁免项，不比正文。
  ['brand-accent', 'splash-surface', 3],
  ['on-splash', 'splash-surface', 4.5],
  ['on-splash-muted', 'splash-surface', 4.5],
  ...SURFACES.map((surface) => ['primary', surface, 3]),
  // non-text by design: decorative divider, kept only so a regression is visible
  ['text-disabled', 'surface', 1.6],
];

function tonesFor() {
  const used = new Map();
  for (const role of Object.values(ROLES)) {
    for (const [family, t] of [role.light, role.dark]) {
      if (!used.has(family)) used.set(family, new Set());
      used.get(family).add(t);
    }
  }
  return used;
}

function ramps() {
  const used = tonesFor();
  const all = {};
  for (const [name, theme] of Object.entries(THEMES)) {
    const perFamily = {};
    for (const [family, tones] of used) {
      const seed = theme.palettes[family] ?? STATUS[family];
      perFamily[family] = [...tones].sort((a, b) => a - b)
        .map((t) => [`--tone-${family}-${t}`, tone(t, seed[0], seed[1])]);
    }
    all[name] = perFamily;
  }
  return all;
}

const kebab = (role) => `--color-${role}`;

function semanticBlock(mode) {
  const lines = [];
  for (const [role, value] of Object.entries(ROLES)) {
    const [family, t] = value[mode];
    lines.push(`    ${kebab(role)}: var(--tone-${family}-${t});`);
  }
  return lines;
}

function generate() {
  const rampSets = ramps();
  const sharedFamilies = Object.keys(STATUS);
  const out = [];

  out.push('/* GENERATED by .tools/palette/build-themes.mjs — do not edit by hand.');
  out.push(' * Regenerate: node .tools/palette/build-themes.mjs');
  out.push(' * Layer 1 tone ramps (CIE L* axis, chroma bisected at the sRGB boundary)');
  out.push(' * plus Layer 2 semantic roles for 3 themes x light/dark. */');
  out.push('');
  out.push('@layer tokens {');

  // shared status ramps live outside the theme blocks
  const statusLines = new Set();
  for (const family of sharedFamilies) {
    for (const [, familyMap] of Object.entries(rampSets)) {
      for (const [name] of familyMap[family] ?? []) statusLines.add(name);
    }
  }
  const first = rampSets.seasky;
  out.push('  /* status palettes — shared by all themes */');
  out.push('  :root {');
  for (const family of sharedFamilies) {
    for (const [name, value] of first[family] ?? []) out.push(`    ${name}: ${value.hex};`);
  }
  out.push('  }');
  out.push('');

  const themeOrder = Object.keys(THEMES);
  for (const name of themeOrder) {
    const selector = name === 'seasky'
      ? ':root,\n  html[data-theme="seasky"]'
      : `html[data-theme="${name}"]`;
    out.push(`  /* ${THEMES[name].label} */`);
    out.push(`  ${selector} {`);
    for (const [family, entries] of Object.entries(rampSets[name])) {
      if (sharedFamilies.includes(family)) continue;
      for (const [tokenName, value] of entries) out.push(`    ${tokenName}: ${value.hex};`);
    }
    out.push('  }');
    out.push('');
  }

  out.push('  /* ---- Layer 2: semantic roles ---- */');
  const lightSelector = (name) => (name === 'seasky'
    ? ':root,\n  html[data-theme="seasky"]'
    : `html[data-theme="${name}"]`);
  const darkSelector = (name) => (name === 'seasky'
    ? 'html[data-theme="seasky"][data-mode="dark"],\n  html[data-mode="dark"]:not([data-theme])'
    : `html[data-theme="${name}"][data-mode="dark"]`);

  for (const name of themeOrder) {
    out.push(`  /* ${THEMES[name].label} · light */`);
    out.push(`  ${lightSelector(name)} {`);
    out.push('    color-scheme: light;');
    out.push(...semanticBlock('light'));
    out.push('  }');
    out.push('');
  }
  for (const name of themeOrder) {
    out.push(`  /* ${THEMES[name].label} · dark */`);
    out.push(`  ${darkSelector(name)} {`);
    out.push('    color-scheme: dark;');
    out.push(...semanticBlock('dark'));
    out.push('  }');
    out.push('');
  }

  out.push('}');
  out.push('');
  return out.join('\n');
}

function audit() {
  const rows = [];
  const failures = [];
  const rampsForMode = (theme, mode) => {
    const cache = new Map();
    return (role) => {
      if (!cache.has(role)) {
        const [family, t] = ROLES[role][mode];
        const seed = theme.palettes[family] ?? STATUS[family];
        cache.set(role, tone(t, seed[0], seed[1]));
      }
      return cache.get(role);
    };
  };

  for (const [name, theme] of Object.entries(THEMES)) {
    for (const mode of ['light', 'dark']) {
      const resolve = rampsForMode(theme, mode);
      for (const [foreground, background, min] of AUDIT) {
        const fg = resolve(foreground);
        const bg = resolve(background);
        const ratio = contrast(fg, bg);
        rows.push({ kind: 'resting', theme: name, mode, foreground, background, ratio, min });
        if (ratio < min) failures.push(rows[rows.length - 1]);
      }

      // accent text over its own state layer over each surface
      for (const accent of ACCENT_ROLES) {
        const fg = resolve(accent);
        for (const surface of SURFACES) {
          const bg = resolve(surface);
          for (const alpha of STATE_ALPHAS.slice(1)) {
            const composited = overlay(fg, bg, alpha);
            const ratio = contrast(fg, composited);
            const row = {
              kind: 'state', theme: name, mode, foreground: accent,
              background: `${surface}@${Math.round(alpha * 100)}%`, ratio, min: 4.5,
            };
            rows.push(row);
            if (ratio < row.min) failures.push(row);
          }
        }
      }

      // on-accent text over a filled accent whose state layer is on-accent
      for (const accent of FILLED_ROLES) {
        const bg = resolve(accent);
        const fg = resolve(`on-${accent}`);
        for (const alpha of STATE_ALPHAS.slice(1)) {
          const composited = overlay(fg, bg, alpha);
          const ratio = contrast(fg, composited);
          const row = {
            kind: 'filled', theme: name, mode, foreground: `on-${accent}`,
            background: `${accent}@${Math.round(alpha * 100)}%`, ratio, min: 4.5,
          };
          rows.push(row);
          if (ratio < row.min) failures.push(row);
        }
      }
    }
  }
  return { rows, failures };
}

const css = generate();
writeFileSync(OUT, css);

const { rows, failures } = audit();
for (const row of rows) {
  if (!process.argv.includes('--all')) continue;
  console.log(`${row.theme.padEnd(13)} ${row.mode.padEnd(5)} ${row.foreground}@${row.background} = ${row.ratio.toFixed(2)} (min ${row.min})`);
}
const byKind = ['resting', 'state', 'filled'];
const worstOf = (list) => list.reduce((acc, row) => {
  const margin = row.ratio / row.min;
  return margin < acc.margin ? { ...row, margin } : acc;
}, { margin: Infinity });
console.log(`pairs: ${rows.length}`);
for (const kind of byKind) {
  const subset = rows.filter((row) => row.kind === kind);
  if (!subset.length) continue;
  const worst = worstOf(subset);
  console.log(`worst ${kind.padEnd(7)} ${worst.theme}/${worst.mode} ${worst.foreground}@${worst.background} = ${worst.ratio.toFixed(2)} (min ${worst.min})`);
}
if (failures.length) {
  console.log(`FAIL ${failures.length}`);
  for (const f of failures) console.log(`  ${f.theme}/${f.mode} ${f.foreground}@${f.background} ${f.ratio.toFixed(2)} < ${f.min}`);
  process.exitCode = 1;
} else {
  console.log('ALL PASS');
}
writeFileSync(new URL('./last-audit.json', import.meta.url), JSON.stringify(rows, null, 1));
