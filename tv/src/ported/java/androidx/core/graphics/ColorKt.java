package androidx.core.graphics;

/** Color.kt */
public final class ColorKt {
    private ColorKt() {}

    public static final float component1(long value) {
        return android.graphics.Color.red(value);
    }

    public static final float component1(android.graphics.Color color) {
        return color.getComponent(0);
    }

    public static final int component1(int value) {
        int value2 = (value >> 24);
        return (value2 & 255);
    }

    public static final float component2(long value) {
        return android.graphics.Color.green(value);
    }

    public static final float component2(android.graphics.Color color) {
        return color.getComponent(1);
    }

    public static final int component2(int value) {
        int value2 = (value >> 16);
        return (value2 & 255);
    }

    public static final float component3(long value) {
        return android.graphics.Color.blue(value);
    }

    public static final float component3(android.graphics.Color color) {
        return color.getComponent(2);
    }

    public static final int component3(int value) {
        int value2 = (value >> 8);
        return (value2 & 255);
    }

    public static final float component4(long value) {
        return android.graphics.Color.alpha(value);
    }

    public static final float component4(android.graphics.Color color) {
        return color.getComponent(3);
    }

    public static final int component4(int value) {
        return (value & 255);
    }

    public static final long convertTo(int value, android.graphics.ColorSpace.Named named) {
        android.graphics.ColorSpace colorSpace = android.graphics.ColorSpace.get(named);
        return android.graphics.Color.convert(value, colorSpace);
    }

    public static final long convertTo(int value, android.graphics.ColorSpace colorSpace) {
        return android.graphics.Color.convert(value, colorSpace);
    }

    public static final long convertTo(long value, android.graphics.ColorSpace.Named named) {
        android.graphics.ColorSpace colorSpace = android.graphics.ColorSpace.get(named);
        return android.graphics.Color.convert(value, colorSpace);
    }

    public static final long convertTo(long value, android.graphics.ColorSpace colorSpace) {
        return android.graphics.Color.convert(value, colorSpace);
    }

    public static final android.graphics.Color convertTo(android.graphics.Color color, android.graphics.ColorSpace.Named named) {
        android.graphics.ColorSpace colorSpace = android.graphics.ColorSpace.get(named);
        return color.convert(colorSpace);
    }

    public static final android.graphics.Color convertTo(android.graphics.Color color, android.graphics.ColorSpace colorSpace) {
        return color.convert(colorSpace);
    }

    public static final float getAlpha(long value) {
        return android.graphics.Color.alpha(value);
    }

    public static final int getAlpha(int value) {
        int value2 = (value >> 24);
        return (value2 & 255);
    }

    public static final float getBlue(long value) {
        return android.graphics.Color.blue(value);
    }

    public static final int getBlue(int value) {
        return (value & 255);
    }

    public static final android.graphics.ColorSpace getColorSpace(long value) {
        return android.graphics.Color.colorSpace(value);
    }

    public static final float getGreen(long value) {
        return android.graphics.Color.green(value);
    }

    public static final int getGreen(int value) {
        int value2 = (value >> 8);
        return (value2 & 255);
    }

    public static final float getLuminance(int value) {
        return android.graphics.Color.luminance(value);
    }

    public static final float getLuminance(long value) {
        return android.graphics.Color.luminance(value);
    }

    public static final float getRed(long value) {
        return android.graphics.Color.red(value);
    }

    public static final int getRed(int value) {
        int value2 = (value >> 16);
        return (value2 & 255);
    }

    public static final boolean isSrgb(long value) {
        return android.graphics.Color.isSrgb(value);
    }

    public static final boolean isWideGamut(long value) {
        return android.graphics.Color.isWideGamut(value);
    }

    public static final android.graphics.Color plus(android.graphics.Color color, android.graphics.Color color2) {
        return androidx.core.graphics.ColorUtils.compositeColors(color2, color);
    }

    public static final android.graphics.Color toColor(int value) {
        return android.graphics.Color.valueOf(value);
    }

    public static final android.graphics.Color toColor(long value) {
        return android.graphics.Color.valueOf(value);
    }

    public static final int toColorInt(long value) {
        return android.graphics.Color.toArgb(value);
    }

    public static final int toColorInt(String text) {
        return android.graphics.Color.parseColor(text);
    }

    public static final long toColorLong(int value) {
        return android.graphics.Color.pack(value);
    }
}
