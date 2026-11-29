"""Write the tonal ramps from palette.py into Kotlin theme files."""

import json
import os

import palette

ROLES = ['primary', 'secondary', 'tertiary', 'neutral', 'neutralVariant']
HEADER = ['package cn.starcloud.ui.theme', '', 'import androidx.compose.ui.graphics.Color', '']


def hex_of(rgb):
    return '0xFF%02X%02X%02X' % rgb


def ramp_block(entries, indent):
    pad = ' ' * indent
    lines = [f'{pad}{tone} to Color({hex_of(rgb)}),' for tone, rgb in entries]
    return '\n'.join(lines)


def palette_file(variable, seeds):
    out = [*HEADER, f'internal val {variable}: StarcloudPalette = StarcloudPalette(']
    for role in ROLES:
        hue, peak = seeds[role]
        entries = [(t, palette.tone(t, hue, peak)) for t in palette.TONES]
        out.append(f'    {role} = ColorRamp.of(')
        out.append(ramp_block(entries, 8))
        out.append('    ),')
    out.append('    error = StandardErrorPalette.error,')
    out.append(')')
    return '\n'.join(out) + '\n'


def error_file():
    hue, peak = palette.SEEDS['Error']['error']
    entries = [(t, palette.tone(t, hue, peak)) for t in palette.TONES]
    out = [*HEADER, 'internal object StandardErrorPalette {']
    out.append('    val error: ColorRamp = ColorRamp.of(')
    out.append(ramp_block(entries, 8))
    out.append('    )')
    out.append('}')
    return '\n'.join(out) + '\n'


def main():
    target = os.path.join('ui', 'src', 'main', 'kotlin', 'cn', 'starcloud', 'ui', 'theme')
    for name in ['SeaSkyBlue', 'StarVastGray', 'GrasslandGreen']:
        path = os.path.join(target, f'{name}Palette.kt')
        with open(path, 'w') as handle:
            handle.write(palette_file(f'{name}Palette', palette.SEEDS[name]))
        print(f'wrote {path}')

    path = os.path.join(target, 'StandardErrorPalette.kt')
    with open(path, 'w') as handle:
        handle.write(error_file())
    print(f'wrote {path}')

    with open(os.path.join('.tools', 'ramps.json'), 'w') as handle:
        json.dump(palette.build(), handle, indent=1)
    print('wrote .tools/ramps.json')


if __name__ == '__main__':
    main()
