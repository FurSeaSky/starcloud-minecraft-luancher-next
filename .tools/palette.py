"""OKLCH -> sRGB tonal ramps for the Starcloud launcher themes.

Two decisions worth keeping:

1. Tone is CIE L*, not OKLab L. Material 3 defines a tonal palette against
   perceptual lightness (HCT's tone axis is L*). Feeding L* into OKLab's L
   instead crushes every dark tone: tone 6 lands on #010101 instead of #131314,
   so surfaces, containers and outlines all collapse into the same near-black
   and the dark scheme loses its elevation ladder.

2. Out-of-gamut tones reduce chroma, never clip RGB. Clipping shifts hue, which
   drags the brand color to a different hue in the mid tones; chroma bisection
   keeps hue and L* exact so the three themes stay comparable tone for tone.
"""

import json
import math

ENV = [
    (0, 0.20), (10, 0.45), (20, 0.62), (30, 0.78), (40, 0.92), (50, 1.00),
    (60, 0.98), (70, 0.90), (80, 0.72), (90, 0.48), (95, 0.32), (100, 0.18),
]

TONES = [0, 4, 6, 10, 12, 17, 20, 22, 24, 30, 40, 48, 50, 60, 70, 80, 87,
         90, 92, 94, 95, 96, 98, 99, 100]

SEEDS = {
    'SeaSkyBlue': dict(
        primary=(245, 0.155), secondary=(228, 0.070), tertiary=(196, 0.095),
        neutral=(245, 0.007), neutralVariant=(245, 0.016),
    ),
    'StarVastGray': dict(
        primary=(268, 0.038), secondary=(268, 0.022), tertiary=(250, 0.055),
        neutral=(270, 0.005), neutralVariant=(270, 0.011),
    ),
    'GrasslandGreen': dict(
        primary=(148, 0.130), secondary=(122, 0.060), tertiary=(178, 0.070),
        neutral=(145, 0.006), neutralVariant=(145, 0.013),
    ),
    'Error': dict(error=(28, 0.170)),
}


def envelope(tone_value):
    for (low, low_chroma), (high, high_chroma) in zip(ENV, ENV[1:]):
        if low <= tone_value <= high:
            t = (tone_value - low) / (high - low)
            return low_chroma + (high_chroma - low_chroma) * t
    return ENV[-1][1]


def luminance_for_tone(tone_value):
    """Relative luminance of a CIE L* tone."""
    if tone_value <= 8:
        return tone_value / 903.3
    linear = (tone_value + 16) / 116
    return linear ** 3


def oklab_to_linear(lightness, a, b):
    l_ = lightness + 0.3963377774 * a + 0.2158037573 * b
    m_ = lightness - 0.1055613458 * a - 0.0638541728 * b
    s_ = lightness - 0.0894841775 * a - 1.2914855480 * b
    l, m, s = l_ ** 3, m_ ** 3, s_ ** 3
    return (
        4.0767416621 * l - 3.3077115913 * m + 0.2309699292 * s,
        -1.2684380046 * l + 2.6097574011 * m - 0.3413193965 * s,
        -0.0041960863 * l - 0.7034186147 * m + 1.7076147010 * s,
    )


def _linear_at(lightness, chroma, hue):
    radians = math.radians(hue)
    return oklab_to_linear(lightness, chroma * math.cos(radians), chroma * math.sin(radians))


def _luminance(linear):
    red, green, blue = linear
    return 0.2126 * red + 0.7152 * green + 0.0722 * blue


def _in_gamut(linear):
    return all(-1e-6 <= channel <= 1 + 1e-6 for channel in linear)


def _solve_lightness(target_luminance, chroma, hue):
    """OKLab L that puts this chroma+hue on the requested luminance."""
    low, high = 0.0, 1.0
    for _ in range(48):
        middle = (low + high) / 2
        if _luminance(_linear_at(middle, chroma, hue)) < target_luminance:
            low = middle
        else:
            high = middle
    return (low + high) / 2


def encode(channel):
    channel = max(0.0, min(1.0, channel))
    value = 12.92 * channel if channel <= 0.0031308 else 1.055 * channel ** (1 / 2.4) - 0.055
    return round(max(0.0, min(1.0, value)) * 255)


def tone(tone_value, hue, peak_chroma):
    target = luminance_for_tone(tone_value)
    peak = peak_chroma * envelope(tone_value)

    lightness = _solve_lightness(target, peak, hue)
    linear = _linear_at(lightness, peak, hue)
    if not _in_gamut(linear):
        low, high = 0.0, peak
        for _ in range(32):
            middle = (low + high) / 2
            candidate = _solve_lightness(target, middle, hue)
            if _in_gamut(_linear_at(candidate, middle, hue)):
                low = middle
            else:
                high = middle
        lightness = _solve_lightness(target, low, hue)
        linear = _linear_at(lightness, low, hue)

    return tuple(encode(channel) for channel in linear)


def ramp(hue, peak_chroma):
    return {value: tone(value, hue, peak_chroma) for value in TONES}


def build():
    return {
        name: {role: ramp(hue, peak) for role, (hue, peak) in seeds.items()}
        for name, seeds in SEEDS.items()
    }


if __name__ == '__main__':
    print(json.dumps(build(), indent=1))
