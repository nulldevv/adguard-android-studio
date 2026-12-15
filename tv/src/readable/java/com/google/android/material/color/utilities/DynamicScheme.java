package com.google.android.material.color.utilities;

public class DynamicScheme {
    public final double contrastLevel;
    public final TonalPalette errorPalette;
    public final boolean isDark;
    public final TonalPalette neutralPalette;
    public final TonalPalette neutralVariantPalette;
    public final TonalPalette primaryPalette;
    public final TonalPalette secondaryPalette;
    public final int sourceColorArgb;
    public final Hct sourceColorHct;
    public final TonalPalette tertiaryPalette;
    public final Variant variant;

    public DynamicScheme(
        Hct var1, Variant var2, boolean var3, double var4, TonalPalette var6, TonalPalette var7, TonalPalette var8, TonalPalette var9, TonalPalette var10
    ) {
        this.sourceColorArgb = var1.toInt();
        this.sourceColorHct = var1;
        this.variant = var2;
        this.isDark = var3;
        this.contrastLevel = var4;
        this.primaryPalette = var6;
        this.secondaryPalette = var7;
        this.tertiaryPalette = var8;
        this.neutralPalette = var9;
        this.neutralVariantPalette = var10;
        this.errorPalette = TonalPalette.fromHueAndChroma(25.0, 84.0);
    }

    public static double getRotatedHue(Hct hct, double[] values, double[] values2) {
        double hue = hct.getHue();
        int number = values2.length;
        int number2 = 0;
        if (number == 1) {
            return MathUtils.sanitizeDegreesDouble(hue + values2[0]);
        } else {
            int number3 = values.length;

            while (number2 <= number3 - 2) {
                double amount = values[number2];
                number = number2 + 1;
                double amount2 = values[number];
                if (amount < hue && hue < amount2) {
                    return MathUtils.sanitizeDegreesDouble(hue + values2[number2]);
                }

                number2 = number;
            }

            return hue;
        }
    }
}
