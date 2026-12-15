package com.google.android.material.color.utilities;

public final class Cam16 {
    static final double[][] CAM16RGB_TO_XYZ = new double[][]{
        {1.8620678, -1.0112547, 0.14918678}, {0.38752654, 0.62144744, -0.00897398}, {-0.0158415, -0.03412294, 1.0499644}
    };
    static final double[][] XYZ_TO_CAM16RGB = new double[][]{{0.401288, 0.650173, -0.051461}, {-0.250268, 1.204414, 0.045854}, {-0.002079, 0.048952, 0.953127}};
    private final double astar;
    private final double bstar;
    private final double chroma;
    private final double hue;
    private final double j;
    private final double jstar;
    private final double m;
    private final double q;
    private final double s;
    private final double[] tempArray = new double[]{0.0, 0.0, 0.0};

    private Cam16(double hue, double chroma, double amount, double amount2, double amount3, double amount4, double jstar, double astar, double bstar) {
        this.hue = hue;
        this.chroma = chroma;
        this.j = amount;
        this.q = amount2;
        this.m = amount3;
        this.s = amount4;
        this.jstar = jstar;
        this.astar = astar;
        this.bstar = bstar;
    }

    public static Cam16 fromInt(int number) {
        return fromIntInViewingConditions(number, ViewingConditions.DEFAULT);
    }

    public static Cam16 fromIntInViewingConditions(int number, ViewingConditions viewingConditions) {
        double amount = ColorUtils.linearized((0xFF0000 & number) >> 16);
        double amount2 = ColorUtils.linearized((0xFF00 & number) >> 8);
        double amount3 = ColorUtils.linearized(number & 0xFF);
        return fromXyzInViewingConditions(
            0.41233895 * amount + 0.35762064 * amount2 + 0.18051042 * amount3,
            0.2126 * amount + 0.7152 * amount2 + 0.0722 * amount3,
            amount * 0.01932141 + amount2 * 0.11916382 + amount3 * 0.95034478,
            viewingConditions
        );
    }

    public static Cam16 fromJch(double amount, double amount2, double amount3) {
        return fromJchInViewingConditions(amount, amount2, amount3, ViewingConditions.DEFAULT);
    }

    private static Cam16 fromJchInViewingConditions(double amount, double amount2, double amount3, ViewingConditions viewingConditions) {
        double amount4 = 4.0 / viewingConditions.getC();
        double amount5 = amount / 100.0;
        double amount6 = Math.sqrt(amount5);
        double aw = viewingConditions.getAw();
        double flRoot = viewingConditions.getFlRoot();
        double amount7 = amount2 * viewingConditions.getFlRoot();
        amount5 = Math.sqrt(amount2 / Math.sqrt(amount5) * viewingConditions.getC() / (viewingConditions.getAw() + 4.0));
        double amount8 = Math.toRadians(amount3);
        double amount9 = 1.7000000000000002 * amount / (0.007 * amount + 1.0);
        double amount10 = 43.859649122807014 * Math.log1p(amount7 * 0.0228);
        return new Cam16(amount3, amount2, amount, amount4 * amount6 * (aw + 4.0) * flRoot, amount7, amount5 * 50.0, amount9, Math.cos(amount8) * amount10, Math.sin(amount8) * amount10);
    }

    public static Cam16 fromUcs(double amount, double amount2, double amount3) {
        return fromUcsInViewingConditions(amount, amount2, amount3, ViewingConditions.DEFAULT);
    }

    public static Cam16 fromUcsInViewingConditions(double amount, double amount2, double amount3, ViewingConditions viewingConditions) {
        double amount4 = Math.expm1(Math.hypot(amount2, amount3) * 0.0228) / 0.0228 / viewingConditions.getFlRoot();
        amount3 = Math.atan2(amount3, amount2) * (180.0 / Math.PI);
        amount2 = amount3;
        if (amount3 < 0.0) {
            amount2 = amount3 + 360.0;
        }

        return fromJchInViewingConditions(amount / (1.0 - (amount - 100.0) * 0.007), amount4, amount2, viewingConditions);
    }

    public static Cam16 fromXyzInViewingConditions(double amount, double rgbD, double amount2, ViewingConditions viewingConditions) {
        double[][] values = XYZ_TO_CAM16RGB;
        double[] values2 = values[0];
        double amount3 = values2[0];
        double rgbD2 = values2[1];
        double amount4 = values2[2];
        values2 = values[1];
        double rgbD3 = values2[0];
        double flRoot = values2[1];
        double amount5 = values2[2];
        double[] values3 = values[2];
        double aw = values3[0];
        double amount6 = values3[1];
        double amount7 = values3[2];
        rgbD2 = viewingConditions.getRgbD()[0] * (amount3 * amount + rgbD2 * rgbD + amount4 * amount2);
        rgbD3 = viewingConditions.getRgbD()[1] * (rgbD3 * amount + flRoot * rgbD + amount5 * amount2);
        rgbD = viewingConditions.getRgbD()[2] * (aw * amount + amount6 * rgbD + amount7 * amount2);
        amount = Math.pow(viewingConditions.getFl() * Math.abs(rgbD2) / 100.0, 0.42);
        amount6 = Math.pow(viewingConditions.getFl() * Math.abs(rgbD3) / 100.0, 0.42);
        amount2 = Math.pow(viewingConditions.getFl() * Math.abs(rgbD) / 100.0, 0.42);
        amount = Math.signum(rgbD2) * 400.0 * amount / (amount + 27.13);
        rgbD2 = Math.signum(rgbD3) * 400.0 * amount6 / (amount6 + 27.13);
        rgbD = Math.signum(rgbD) * 400.0 * amount2 / (amount2 + 27.13);
        amount2 = (amount * 11.0 + -12.0 * rgbD2 + rgbD) / 11.0;
        amount6 = (amount + rgbD2 - rgbD * 2.0) / 9.0;
        rgbD2 *= 20.0;
        rgbD3 = (amount * 20.0 + rgbD2 + 21.0 * rgbD) / 20.0;
        amount7 = (amount * 40.0 + rgbD2 + rgbD) / 20.0;
        rgbD = Math.toDegrees(Math.atan2(amount6, amount2));
        if (rgbD < 0.0) {
            amount = rgbD + 360.0;
        } else {
            amount = rgbD;
            if (rgbD >= 360.0) {
                amount = rgbD - 360.0;
            }
        }

        rgbD2 = Math.toRadians(amount);
        amount5 = Math.pow(amount7 * viewingConditions.getNbb() / viewingConditions.getAw(), viewingConditions.getC() * viewingConditions.getZ()) * 100.0;
        amount7 = 4.0 / viewingConditions.getC();
        amount4 = amount5 / 100.0;
        amount3 = Math.sqrt(amount4);
        aw = viewingConditions.getAw();
        flRoot = viewingConditions.getFlRoot();
        if (amount < 20.14) {
            rgbD = amount + 360.0;
        } else {
            rgbD = amount;
        }

        rgbD = (Math.cos(Math.toRadians(rgbD) + 2.0) + 3.8)
            * 0.25
            * 3846.153846153846
            * viewingConditions.getNc()
            * viewingConditions.getNcb()
            * Math.hypot(amount2, amount6)
            / (rgbD3 + 0.305);
        amount6 = Math.pow(1.64 - Math.pow(0.29, viewingConditions.getN()), 0.73) * Math.pow(rgbD, 0.9);
        amount2 = Math.sqrt(amount4) * amount6;
        rgbD = amount2 * viewingConditions.getFlRoot();
        rgbD3 = Math.sqrt(amount6 * viewingConditions.getC() / (viewingConditions.getAw() + 4.0));
        amount6 = 1.7000000000000002 * amount5 / (0.007 * amount5 + 1.0);
        amount4 = Math.log1p(rgbD * 0.0228) * 43.859649122807014;
        return new Cam16(amount, amount2, amount5, amount7 * amount3 * (aw + 4.0) * flRoot, rgbD, rgbD3 * 50.0, amount6, amount4 * Math.cos(rgbD2), amount4 * Math.sin(rgbD2));
    }

    public double distance(Cam16 cam16) {
        double jstar = this.getJstar() - cam16.getJstar();
        double astar = this.getAstar() - cam16.getAstar();
        double bstar = this.getBstar() - cam16.getBstar();
        return Math.pow(Math.sqrt(jstar * jstar + astar * astar + bstar * bstar), 0.63) * 1.41;
    }

    public double getAstar() {
        return this.astar;
    }

    public double getBstar() {
        return this.bstar;
    }

    public double getChroma() {
        return this.chroma;
    }

    public double getHue() {
        return this.hue;
    }

    public double getJ() {
        return this.j;
    }

    public double getJstar() {
        return this.jstar;
    }

    public double getM() {
        return this.m;
    }

    public double getQ() {
        return this.q;
    }

    public double getS() {
        return this.s;
    }

    public int toInt() {
        return this.viewed(ViewingConditions.DEFAULT);
    }

    public int viewed(ViewingConditions viewingConditions) {
        double[] values = this.xyzInViewingConditions(viewingConditions, this.tempArray);
        return ColorUtils.argbFromXyz(values[0], values[1], values[2]);
    }

    public double[] xyzInViewingConditions(ViewingConditions viewingConditions, double[] values) {
        double chroma;
        if (this.getChroma() != 0.0 && this.getJ() != 0.0) {
            chroma = this.getChroma() / Math.sqrt(this.getJ() / 100.0);
        } else {
            chroma = 0.0;
        }

        double amount = Math.pow(chroma / Math.pow(1.64 - Math.pow(0.29, viewingConditions.getN()), 0.73), 1.1111111111111112);
        double amount2 = Math.toRadians(this.getHue());
        double amount3 = Math.cos(2.0 + amount2);
        double aw = viewingConditions.getAw();
        chroma = Math.pow(this.getJ() / 100.0, 1.0 / viewingConditions.getC() / viewingConditions.getZ());
        double nc = viewingConditions.getNc();
        double ncb = viewingConditions.getNcb();
        chroma = aw * chroma / viewingConditions.getNbb();
        aw = Math.sin(amount2);
        amount2 = Math.cos(amount2);
        amount3 = (0.305 + chroma) * 23.0 * amount / ((amount3 + 3.8) * 0.25 * 3846.153846153846 * nc * ncb * 23.0 + 11.0 * amount * amount2 + amount * 108.0 * aw);
        nc = amount2 * amount3;
        aw = amount3 * aw;
        amount = chroma * 460.0;
        chroma = (451.0 * nc + amount + 288.0 * aw) / 1403.0;
        amount3 = (amount - 891.0 * nc - 261.0 * aw) / 1403.0;
        amount2 = (amount - nc * 220.0 - aw * 6300.0) / 1403.0;
        aw = Math.max(0.0, Math.abs(chroma) * 27.13 / (400.0 - Math.abs(chroma)));
        nc = Math.signum(chroma);
        chroma = 100.0 / viewingConditions.getFl();
        aw = Math.pow(aw, 2.380952380952381);
        ncb = Math.max(0.0, Math.abs(amount3) * 27.13 / (400.0 - Math.abs(amount3)));
        amount3 = Math.signum(amount3);
        amount = 100.0 / viewingConditions.getFl();
        ncb = Math.pow(ncb, 2.380952380952381);
        double amount4 = Math.max(0.0, Math.abs(amount2) * 27.13 / (400.0 - Math.abs(amount2)));
        amount2 = Math.signum(amount2);
        double amount5 = 100.0 / viewingConditions.getFl();
        amount4 = Math.pow(amount4, 2.380952380952381);
        chroma = nc * chroma * aw / viewingConditions.getRgbD()[0];
        nc = amount3 * amount * ncb / viewingConditions.getRgbD()[1];
        amount = amount2 * amount5 * amount4 / viewingConditions.getRgbD()[2];
        double[][] values2 = CAM16RGB_TO_XYZ;
        double[] values3 = values2[0];
        aw = values3[0] * chroma + values3[1] * nc + values3[2] * amount;
        values3 = values2[1];
        amount3 = values3[0] * chroma + values3[1] * nc + values3[2] * amount;
        double[] values4 = values2[2];
        chroma = chroma * values4[0] + nc * values4[1] + amount * values4[2];
        if (values != null) {
            values[0] = aw;
            values[1] = amount3;
            values[2] = chroma;
            return values;
        } else {
            return new double[]{aw, amount3, chroma};
        }
    }
}
