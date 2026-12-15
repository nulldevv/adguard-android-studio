package com.google.android.material.color.utilities;

/** sRGB, XYZ and CIE Lab conversions using a D65 reference white. */
public class ColorUtils {
    static final double[] WHITE_POINT_D65 = {95.047, 100.0, 108.883};
    static final double[][] SRGB_TO_XYZ = {
        {0.41233895, 0.35762064, 0.18051042},
        {0.2126, 0.7152, 0.0722},
        {0.01932141, 0.11916382, 0.95034478}
    };
    static final double[][] XYZ_TO_SRGB = {
        {3.2413774792388685, -1.5376652402851851, -0.49885366846268053},
        {-0.9691452513005321, 1.8758853451067872, 0.04156585616912061},
        {0.05562093689691305, -0.20395524564742123, 1.0571799111220335}
    };

    private ColorUtils() {}

    public static int alphaFromArgb(int argb) { return argb >>> 24; }
    public static int redFromArgb(int argb) { return (argb >>> 16) & 0xff; }
    public static int greenFromArgb(int argb) { return (argb >>> 8) & 0xff; }
    public static int blueFromArgb(int argb) { return argb & 0xff; }
    public static boolean isOpaque(int argb) { return alphaFromArgb(argb) == 255; }

    public static int argbFromRgb(int red, int green, int blue) {
        return 0xff000000 | ((red & 0xff) << 16) | ((green & 0xff) << 8) | (blue & 0xff);
    }

    public static int argbFromLinrgb(double[] rgb) {
        return argbFromRgb(delinearized(rgb[0]), delinearized(rgb[1]), delinearized(rgb[2]));
    }

    public static int argbFromLstar(double lightness) {
        int gray = delinearized(yFromLstar(lightness));
        return argbFromRgb(gray, gray, gray);
    }

    public static int argbFromLab(double lightness, double a, double b) {
        double fy = (lightness + 16.0) / 116.0;
        double fx = a / 500.0 + fy;
        double fz = fy - b / 200.0;
        return argbFromXyz(
                labInvf(fx) * WHITE_POINT_D65[0],
                labInvf(fy) * WHITE_POINT_D65[1],
                labInvf(fz) * WHITE_POINT_D65[2]);
    }

    public static int argbFromXyz(double x, double y, double z) {
        return argbFromLinrgb(MathUtils.matrixMultiply(new double[] {x, y, z}, XYZ_TO_SRGB));
    }

    public static double[] xyzFromArgb(int argb) {
        double[] rgb = {
            linearized(redFromArgb(argb)),
            linearized(greenFromArgb(argb)),
            linearized(blueFromArgb(argb))
        };
        return MathUtils.matrixMultiply(rgb, SRGB_TO_XYZ);
    }

    public static double[] labFromArgb(int argb) {
        double[] xyz = xyzFromArgb(argb);
        double fx = labF(xyz[0] / WHITE_POINT_D65[0]);
        double fy = labF(xyz[1] / WHITE_POINT_D65[1]);
        double fz = labF(xyz[2] / WHITE_POINT_D65[2]);
        return new double[] {116.0 * fy - 16.0, (fx - fy) * 500.0, (fy - fz) * 200.0};
    }

    public static double linearized(int channel) {
        double encoded = channel / 255.0;
        double linear = encoded <= 0.040449936
                ? encoded / 12.92 : Math.pow((encoded + 0.055) / 1.055, 2.4);
        return linear * 100.0;
    }

    public static int delinearized(double channel) {
        double linear = channel / 100.0;
        double encoded = linear <= 0.0031308
                ? linear * 12.92 : Math.pow(linear, 1.0 / 2.4) * 1.055 - 0.055;
        return MathUtils.clampInt(0, 255, (int) Math.round(encoded * 255.0));
    }

    public static double labF(double ratio) {
        return ratio > 0.008856451679035631
                ? Math.pow(ratio, 1.0 / 3.0) : (ratio * 903.2962962962963 + 16.0) / 116.0;
    }

    public static double labInvf(double value) {
        double cube = value * value * value;
        return cube > 0.008856451679035631 ? cube : (value * 116.0 - 16.0) / 903.2962962962963;
    }

    public static double lstarFromArgb(int argb) {
        return lstarFromY(xyzFromArgb(argb)[1]);
    }

    public static double lstarFromY(double y) {
        return labF(y / 100.0) * 116.0 - 16.0;
    }

    public static double yFromLstar(double lightness) {
        return labInvf((lightness + 16.0) / 116.0) * 100.0;
    }

    public static double[] whitePointD65() {
        return WHITE_POINT_D65;
    }
}
