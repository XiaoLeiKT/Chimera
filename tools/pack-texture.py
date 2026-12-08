#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Chimera 贴图压缩工具：最近邻缩放 + alpha 阈值化

用法：
    python pack-texture.py <输入图片或文件夹> [输出文件夹] [--size 64]

默认输出 64x64，输出到「<输入目录>/压缩后的图片」。
支持 .png / .webp / .jpg 等 Pillow 可读格式。
"""

import argparse
import os
import sys

from PIL import Image


def nearest_threshold(img: Image.Image, size: int) -> Image.Image:
    small = img.resize((size, size), Image.NEAREST)
    px = small.load()
    for y in range(size):
        for x in range(size):
            r, g, b, a = px[x, y]
            px[x, y] = (r, g, b, 255 if a >= 128 else 0)
    return small


def process(src: str, outdir: str, size: int) -> None:
    os.makedirs(outdir, exist_ok=True)

    if os.path.isdir(src):
        files = [
            os.path.join(src, f)
            for f in sorted(os.listdir(src))
            if os.path.splitext(f)[1].lower() in {".png", ".webp", ".jpg", ".jpeg"}
        ]
    else:
        files = [src]

    for path in files:
        name = os.path.splitext(os.path.basename(path))[0]
        img = Image.open(path).convert("RGBA")
        result = nearest_threshold(img, size)
        target = os.path.join(outdir, f"{name}.png")
        result.save(target)

        alpha = list(result.getchannel("A").getdata())
        semi = sum(1 for v in alpha if 0 < v < 255)
        print(f"{name}: {img.size[0]}x{img.size[1]} -> {size}x{size}, 半透明像素 {semi}  ->  {target}")


def main() -> int:
    parser = argparse.ArgumentParser(description="最近邻缩放 + alpha 阈值化")
    parser.add_argument("source", help="输入图片或文件夹")
    parser.add_argument("output", nargs="?", help="输出文件夹（默认：<输入目录>/压缩后的图片）")
    parser.add_argument("--size", type=int, default=64, help="输出边长，默认 64")
    args = parser.parse_args()

    if not os.path.exists(args.source):
        print(f"找不到路径：{args.source}")
        return 1

    outdir = args.output
    if not outdir:
        base = args.source if os.path.isdir(args.source) else os.path.dirname(args.source)
        outdir = os.path.join(base, "压缩后的图片")

    process(args.source, outdir, args.size)
    return 0


if __name__ == "__main__":
    sys.exit(main())
