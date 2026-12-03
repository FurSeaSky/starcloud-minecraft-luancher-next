/**
 * OKLCH tonal ramp model, ported from the retired .tools/palette.py.
 *
 * The tone axis is CIE L*, not OKLab L: feeding L* into OKLab's L crushes the
 * dark end (tone 6 -> #010101), and surface / container / outline all collapse
 * into the same near-black.
 *
 * Out-of-gamut tones reduce chroma by bisection instead of clipping RGB:
 * clipping moves the hue, which drags the brand color off-course in mid tones.
 */

const ENVELOPE = [
  [0, 0.2], [10, 0.45], [20, 0.62], [30, 0.78], [40, 0.92], [50, 1.0],
  [60, 0.98], [70, 0.9], [80, 0.72], [90, 0.48], [95, 0.32], [100, 0.18],
];

function chromaEnvelope(tone) {
  for (let i = 0; i < ENVELOPE.length - 1; i += 1) {
    const [lowTone, lowChroma] = ENVELOPE[i];
    const [highTone, highChroma] = ENVELOPE[i + 1];
    if (tone >= lowTone && tone <= highTone) {
      const t = (tone - lowTone) / (highTone - lowTone);
      return lowChroma + (highChroma - lowChroma) * t;
    }
  }
  return ENVELOPE[ENVELOPE.length - 1][1];
}

export function luminanceForTone(tone) {
  if (tone <= 8) return tone / 903.3;
  return ((tone + 16) / 116) ** 3;
}

function oklabToLinear(L, a, b) {
  const l1 = L + 0.3963377774 * a + 0.2158037573 * b;
  const m1 = L - 0.1055613458 * a - 0.0638541728 * b;
  const s1 = L - 0.0894841775 * a - 1.291485548 * b;
  const l = l1 ** 3;
  const m = m1 ** 3;
  const s = s1 ** 3;
  return [
    4.0767416621 * l - 3.3077115913 * m + 0.2309699292 * s,
    -1.2684380046 * l + 2.6097574011 * m - 0.3413193965 * s,
    -0.0041960863 * l - 0.7034186147 * m + 1.707614701 * s,
  ];
}

const linearAt = (L, chroma, hue) => {
  const rad = (hue * Math.PI) / 180;
  return oklabToLinear(L, chroma * Math.cos(rad), chroma * Math.sin(rad));
};

const relativeLuminance = ([r, g, b]) => 0.2126 * r + 0.7152 * g + 0.0722 * b;
const inGamut = (rgb) => rgb.every((channel) => channel >= -1e-6 && channel <= 1 + 1e-6);

function solveLightness(targetLuminance, chroma, hue) {
  let low = 0;
  let high = 1;
  for (let i = 0; i < 48; i += 1) {
    const mid = (low + high) / 2;
    if (relativeLuminance(linearAt(mid, chroma, hue)) < targetLuminance) low = mid;
    else high = mid;
  }
  return (low + high) / 2;
}

const encode = (channel) => {
  const c = Math.min(1, Math.max(0, channel));
  const v = c <= 0.0031308 ? 12.92 * c : 1.055 * c ** (1 / 2.4) - 0.055;
  return Math.round(Math.min(1, Math.max(0, v)) * 255);
};

/** One tone of a ramp: exact CIE L*, largest in-gamut chroma up to the envelope peak. */
export function tone(value, hue, peakChroma) {
  const target = luminanceForTone(value);
  let chroma = peakChroma * chromaEnvelope(value);
  let lightness = solveLightness(target, chroma, hue);
  let linear = linearAt(lightness, chroma, hue);
  if (!inGamut(linear)) {
    let low = 0;
    let high = chroma;
    for (let i = 0; i < 32; i += 1) {
      const mid = (low + high) / 2;
      if (inGamut(linearAt(solveLightness(target, mid, hue), mid, hue))) low = mid;
      else high = mid;
    }
    chroma = low;
    lightness = solveLightness(target, chroma, hue);
    linear = linearAt(lightness, chroma, hue);
  }
  const clamped = linear.map((channel) => Math.min(1, Math.max(0, channel)));
  return {
    tone: value,
    hex: toHex(clamped),
    linear: clamped,
    luminance: relativeLuminance(clamped),
  };
}

export function toHex(linear) {
  return `#${linear.map((channel) => encode(channel).toString(16).padStart(2, '0')).join('')}`;
}

const decode = (channel) => {
  const c = channel / 255;
  return c <= 0.04045 ? c / 12.92 : ((c + 0.055) / 1.055) ** 2.4;
};

export function fromHex(hex) {
  const value = hex.replace('#', '');
  const linear = [0, 2, 4].map((i) => decode(parseInt(value.slice(i, i + 2), 16)));
  return { hex, linear, luminance: relativeLuminance(linear) };
}

function linearToOklab([r, g, b]) {
  const l = Math.cbrt(0.4122214708 * r + 0.5363325363 * g + 0.0514459929 * b);
  const m = Math.cbrt(0.2119034982 * r + 0.6806995451 * g + 0.1073969566 * b);
  const s = Math.cbrt(0.0883024619 * r + 0.2817188376 * g + 0.6299787005 * b);
  return [
    0.2104542553 * l + 0.793617785 * m - 0.0040720468 * s,
    1.9779984951 * l - 2.428592205 * m + 0.4505937099 * s,
    0.0259040371 * l + 0.7827717662 * m - 0.808675766 * s,
  ];
}

/** `color-mix(in oklab, a <t>%, b)` — oklab is cartesian, so this is a plain lerp. */
export function mixOklab(a, b, t) {
  const [aL, aa, ab] = linearToOklab(a.linear);
  const [bL, ba, bb] = linearToOklab(b.linear);
  const linear = oklabToLinear(aL + (bL - aL) * t, aa + (ba - aa) * t, ab + (bb - ab) * t);
  const clamped = linear.map((channel) => Math.min(1, Math.max(0, channel)));
  return { hex: toHex(clamped), linear: clamped, luminance: relativeLuminance(clamped) };
}

/**
 * `color-mix(in srgb, fg <alpha>, transparent)` painted over bg.
 * CSS compositing happens in the canvas space (sRGB, non-linear), and mixing
 * with `transparent` keeps fg's color while scaling its alpha — so this is an
 * alpha blend of the two sRGB values, not an oklab lerp.
 */
export function overlay(fg, bg, alpha) {
  const mix = (i) => (decode2(fg.linear[i]) * alpha + decode2(bg.linear[i]) * (1 - alpha));
  const linear = [0, 1, 2].map((i) => decode3(mix(i)));
  const clamped = linear.map((channel) => Math.min(1, Math.max(0, channel)));
  return { hex: toHex(clamped), linear: clamped, luminance: relativeLuminance(clamped) };
}

// encode/decode round-trip on 8-bit values, to model what the GPU actually gets.
const decode2 = (linear) => Math.round((linear <= 0.0031308
  ? 12.92 * linear
  : 1.055 * linear ** (1 / 2.4) - 0.055) * 255);
const decode3 = decode;

export function contrast(foreground, background) {
  const [lighter, darker] = foreground.luminance > background.luminance
    ? [foreground, background]
    : [background, foreground];
  return (lighter.luminance + 0.05) / (darker.luminance + 0.05);
}
