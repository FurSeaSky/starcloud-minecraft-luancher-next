import sys
import numpy as np
from PIL import Image

# 文本带：y0,y1,x0,x1 —— 覆盖 labelSmall / bodySmall / bodyMedium / titleMedium / headlineSmall 五档
BANDS = [
    ("topbar-brand", 18, 42, 40, 240),
    ("page-header", 62, 110, 240, 900),
    ("switch-label", 168, 200, 268, 420),
    ("color-block", 300, 340, 268, 700),
    ("type-sample", 2600, 2660, 400, 1000),
    ("button-label", 1760, 1800, 268, 900),
]


def coverage(block, bg, ink):
    lum = block @ np.array([0.2126, 0.7152, 0.0722])
    return lum, np.clip((bg - lum) / (bg - ink), 0, 1)


def metrics(path):
    img = np.asarray(Image.open(path).convert("RGB")).astype(np.float64)
    rows = []
    for name, y0, y1, x0, x1 in BANDS:
        if y1 > img.shape[0] or x1 > img.shape[1]:
            continue
        block = img[y0:y1, x0:x1].reshape(-1, 3)
        lum = block @ np.array([0.2126, 0.7152, 0.0722])
        bg = float(np.percentile(lum, 95))
        ink = float(np.percentile(lum, 0.5))
        if bg - ink < 40:
            rows.append((name, None))
            continue
        cov = np.clip((bg - lum) / (bg - ink), 0, 1)
        text = cov > 0.1
        if text.sum() < 50:
            rows.append((name, None))
            continue
        dark = np.sort(lum[text])[: max(1, int(text.sum() * 0.1))]
        rows.append(
            (
                name,
                dict(
                    ink=round(ink, 1),
                    bg=round(bg, 1),
                    reach=round(bg - float(dark.mean()), 1),
                    solid=round(float((cov > 0.9).sum()) / text.sum() * 100, 1),
                    edge=round(float(((cov > 0.1) & (cov < 0.9)).sum()) / text.sum() * 100, 1),
                ),
            )
        )
    return rows


for path in sys.argv[1:]:
    print("==", path)
    for name, m in metrics(path):
        if m is None:
            print(f"   {name:14s} <no text>")
        else:
            print(
                "   %-14s reach=%5.1f solid=%5.1f%% edge=%5.1f%% ink=%5.1f" % (name, m["reach"], m["solid"], m["edge"], m["ink"])
            )
