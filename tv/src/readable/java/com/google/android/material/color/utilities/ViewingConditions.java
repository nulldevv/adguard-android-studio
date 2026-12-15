package com.google.android.material.color.utilities;

public final class ViewingConditions {
    public static final ViewingConditions DEFAULT = defaultWithBackgroundLstar(50.0);
    private final double aw;
    private final double c;
    private final double fl;
    private final double flRoot;
    private final double n;
    private final double nbb;
    private final double nc;
    private final double ncb;
    private final double[] rgbD;
    private final double z;

    private ViewingConditions(
        double var1, double var3, double var5, double var7, double var9, double var11, double[] var13, double var14, double var16, double var18
    ) {
        this.n = var1;
        this.aw = var3;
        this.nbb = var5;
        this.ncb = var7;
        this.c = var9;
        this.nc = var11;
        this.rgbD = var13;
        this.fl = var14;
        this.flRoot = var16;
        this.z = var18;
    }

    public static ViewingConditions defaultWithBackgroundLstar(double amount) {
        return make(ColorUtils.whitePointD65(), ColorUtils.yFromLstar(50.0) * 63.66197723675813 / 100.0, amount, 2.0, false);
    }

    public static ViewingConditions make(double[] values, double amount, double amount2, double amount3, boolean flag) {
        double amount4 = Math.max(0.1, amount2);
        double[][] values2 = Cam16.XYZ_TO_CAM16RGB;
        double amount5 = values[0];
        double[] values3 = values2[0];
        double amount6 = values3[0];
        double amount7 = values[1];
        double amount8 = values3[1];
        amount2 = values[2];
        amount6 = amount6 * amount5 + amount8 * amount7 + values3[2] * amount2;
        values3 = values2[1];
        amount8 = values3[0] * amount5 + values3[1] * amount7 + values3[2] * amount2;
        double[] values4 = values2[2];
        amount5 = amount5 * values4[0] + amount7 * values4[1] + amount2 * values4[2];
        amount7 = amount3 / 10.0 + 0.8;
        if (amount7 >= 0.9) {
            amount2 = MathUtils.lerp(0.59, 0.69, (amount7 - 0.9) * 10.0);
        } else {
            amount2 = MathUtils.lerp(0.525, 0.59, (amount7 - 0.8) * 10.0);
        }

        if (flag) {
            amount3 = 1.0;
        } else {
            amount3 = (1.0 - Math.exp((-amount - 42.0) / 92.0) * 0.2777777777777778) * amount7;
        }

        amount3 = MathUtils.clampDouble(0.0, 1.0, amount3);
        double amount9 = 100.0 / amount6;
        double amount10 = 100.0 / amount8;
        double amount11 = 100.0 / amount5;
        double[] values5 = new double[]{amount9 * amount3 + 1.0 - amount3, amount10 * amount3 + 1.0 - amount3, amount11 * amount3 + 1.0 - amount3};
        amount3 = 5.0 * amount;
        amount11 = 1.0 / (amount3 + 1.0);
        amount10 = amount11 * amount11 * amount11 * amount11;
        amount11 = 1.0 - amount10;
        amount = amount10 * amount + 0.1 * amount11 * amount11 * Math.cbrt(amount3);
        amount4 = ColorUtils.yFromLstar(amount4) / values[1];
        amount3 = Math.sqrt(amount4);
        amount11 = 0.725 / Math.pow(amount4, 0.2);
        amount6 = Math.pow(values5[0] * amount * amount6 / 100.0, 0.42);
        amount8 = Math.pow(values5[1] * amount * amount8 / 100.0, 0.42);
        amount5 = Math.pow(values5[2] * amount * amount5 / 100.0, 0.42);
        values = new double[]{amount6, amount8, amount5};
        amount8 = values[0];
        amount8 = amount8 * 400.0 / (amount8 + 27.13);
        amount6 = values[1];
        amount6 = amount6 * 400.0 / (amount6 + 27.13);
        amount5 = values[2];
        amount5 = 400.0 * amount5 / (amount5 + 27.13);
        values = new double[]{amount8, amount6, amount5};
        return new ViewingConditions(
            amount4, (values[0] * 2.0 + values[1] + values[2] * 0.05) * amount11, amount11, amount11, amount2, amount7, values5, amount, Math.pow(amount, 0.25), amount3 + 1.48
        );
    }

    public double getAw() {
        return this.aw;
    }

    public double getC() {
        return this.c;
    }

    public double getFl() {
        return this.fl;
    }

    public double getFlRoot() {
        return this.flRoot;
    }

    public double getN() {
        return this.n;
    }

    public double getNbb() {
        return this.nbb;
    }

    public double getNc() {
        return this.nc;
    }

    public double getNcb() {
        return this.ncb;
    }

    public double[] getRgbD() {
        return this.rgbD;
    }

    public double getZ() {
        return this.z;
    }
}
