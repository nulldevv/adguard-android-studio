package androidx.core.graphics;

import android.graphics.Color;
import androidx.core.content.res.CamColor;
import androidx.core.graphics.ColorUtils$Api26Impl;

public final class ColorUtils {
    private static final int MIN_ALPHA_SEARCH_MAX_ITERATIONS = 10;
    private static final int MIN_ALPHA_SEARCH_PRECISION = 1;
    private static final ThreadLocal TEMP_ARRAY = new ThreadLocal();
    private static final double XYZ_EPSILON = 0.008856;
    private static final double XYZ_KAPPA = 903.3;
    private static final double XYZ_WHITE_REFERENCE_X = 95.047;
    private static final double XYZ_WHITE_REFERENCE_Y = 100.0;
    private static final double XYZ_WHITE_REFERENCE_Z = 108.883;

    private ColorUtils() {
    }

    public static int HSLToColor(float[] values) {
        float amount = values[0];
        float amount2 = values[1];
        float amount3 = values[2];
        amount2 = (1.0F - Math.abs(amount3 * 2.0F - 1.0F)) * amount2;
        float amount4 = amount3 - 0.5F * amount2;
        amount3 = (1.0F - Math.abs(amount / 60.0F % 2.0F - 1.0F)) * amount2;
        int number;
        int number2;
        int number3;
        switch ((int)amount / 60) {
            case 0:
                number = Math.round((amount2 + amount4) * 255.0F);
                number2 = Math.round((amount3 + amount4) * 255.0F);
                number3 = Math.round(amount4 * 255.0F);
                break;
            case 1:
                number = Math.round((amount3 + amount4) * 255.0F);
                number2 = Math.round((amount2 + amount4) * 255.0F);
                number3 = Math.round(amount4 * 255.0F);
                break;
            case 2:
                number = Math.round(amount4 * 255.0F);
                number2 = Math.round((amount2 + amount4) * 255.0F);
                number3 = Math.round((amount3 + amount4) * 255.0F);
                break;
            case 3:
                number = Math.round(amount4 * 255.0F);
                number2 = Math.round((amount3 + amount4) * 255.0F);
                number3 = Math.round((amount2 + amount4) * 255.0F);
                break;
            case 4:
                number = Math.round((amount3 + amount4) * 255.0F);
                number2 = Math.round(amount4 * 255.0F);
                number3 = Math.round((amount2 + amount4) * 255.0F);
                break;
            case 5:
            case 6:
                number = Math.round((amount2 + amount4) * 255.0F);
                number2 = Math.round(amount4 * 255.0F);
                number3 = Math.round((amount3 + amount4) * 255.0F);
                break;
            default:
                number3 = 0;
                number = 0;
                number2 = number;
        }

        return Color.rgb(constrain(number, 0, 255), constrain(number2, 0, 255), constrain(number3, 0, 255));
    }

    public static int LABToColor(double amount, double amount2, double amount3) {
        double[] values = getTempDouble3Array();
        LABToXYZ(amount, amount2, amount3, values);
        return XYZToColor(values[0], values[1], values[2]);
    }

    public static void LABToXYZ(double amount, double amount2, double amount3, double[] values) {
        double amount4 = (amount + 16.0) / 116.0;
        double amount5 = amount2 / 500.0 + amount4;
        double amount6 = amount4 - amount3 / 200.0;
        amount2 = Math.pow(amount5, 3.0);
        if (!(amount2 > 0.008856)) {
            amount2 = (amount5 * 116.0 - 16.0) / 903.3;
        }

        if (amount > 7.9996247999999985) {
            amount = Math.pow(amount4, 3.0);
        } else {
            amount /= 903.3;
        }

        amount3 = Math.pow(amount6, 3.0);
        if (!(amount3 > 0.008856)) {
            amount3 = (amount6 * 116.0 - 16.0) / 903.3;
        }

        values[0] = amount2 * 95.047;
        values[1] = amount * 100.0;
        values[2] = amount3 * 108.883;
    }

    public static int M3HCTToColor(float amount, float amount2, float amount3) {
        return CamColor.toColor(amount, amount2, amount3);
    }

    public static void RGBToHSL(int number, int number2, int number3, float[] values) {
        float amount = number / 255.0F;
        float amount2 = number2 / 255.0F;
        float amount3 = number3 / 255.0F;
        float amount4 = Math.max(amount, Math.max(amount2, amount3));
        float amount5 = Math.min(amount, Math.min(amount2, amount3));
        float amount6 = amount4 - amount5;
        float amount7 = (amount4 + amount5) / 2.0F;
        if (amount4 == amount5) {
            amount6 = 0.0F;
            amount2 = 0.0F;
        } else {
            if (amount4 == amount) {
                amount2 = (amount2 - amount3) / amount6 % 6.0F;
            } else if (amount4 == amount2) {
                amount2 = (amount3 - amount) / amount6 + 2.0F;
            } else {
                amount2 = 4.0F + (amount - amount2) / amount6;
            }

            amount4 = amount6 / (1.0F - Math.abs(2.0F * amount7 - 1.0F));
            amount6 = amount2;
            amount2 = amount4;
        }

        amount4 = amount6 * 60.0F % 360.0F;
        amount6 = amount4;
        if (amount4 < 0.0F) {
            amount6 = amount4 + 360.0F;
        }

        values[0] = constrain(amount6, 0.0F, 360.0F);
        values[1] = constrain(amount2, 0.0F, 1.0F);
        values[2] = constrain(amount7, 0.0F, 1.0F);
    }

    public static void RGBToLAB(int number, int number2, int number3, double[] values) {
        RGBToXYZ(number, number2, number3, values);
        XYZToLAB(values[0], values[1], values[2], values);
    }

    public static void RGBToXYZ(int number, int number2, int number3, double[] values) {
        if (values.length == 3) {
            double amount = number / 255.0;
            if (amount < 0.04045) {
                amount /= 12.92;
            } else {
                amount = Math.pow((amount + 0.055) / 1.055, 2.4);
            }

            double amount2 = number2 / 255.0;
            if (amount2 < 0.04045) {
                amount2 /= 12.92;
            } else {
                amount2 = Math.pow((amount2 + 0.055) / 1.055, 2.4);
            }

            double amount3 = number3 / 255.0;
            if (amount3 < 0.04045) {
                amount3 /= 12.92;
            } else {
                amount3 = Math.pow((amount3 + 0.055) / 1.055, 2.4);
            }

            values[0] = (0.4124 * amount + 0.3576 * amount2 + 0.1805 * amount3) * 100.0;
            values[1] = (0.2126 * amount + 0.7152 * amount2 + 0.0722 * amount3) * 100.0;
            values[2] = (amount * 0.0193 + amount2 * 0.1192 + amount3 * 0.9505) * 100.0;
        } else {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
    }

    public static int XYZToColor(double amount, double amount2, double amount3) {
        double amount4 = (3.2406 * amount + -1.5372 * amount2 + -0.4986 * amount3) / 100.0;
        double amount5 = (-0.9689 * amount + 1.8758 * amount2 + 0.0415 * amount3) / 100.0;
        amount3 = (0.0557 * amount + -0.204 * amount2 + 1.057 * amount3) / 100.0;
        if (amount4 > 0.0031308) {
            amount = Math.pow(amount4, 0.4166666666666667) * 1.055 - 0.055;
        } else {
            amount = amount4 * 12.92;
        }

        if (amount5 > 0.0031308) {
            amount2 = Math.pow(amount5, 0.4166666666666667) * 1.055 - 0.055;
        } else {
            amount2 = amount5 * 12.92;
        }

        if (amount3 > 0.0031308) {
            amount3 = Math.pow(amount3, 0.4166666666666667) * 1.055 - 0.055;
        } else {
            amount3 *= 12.92;
        }

        return Color.rgb(
            constrain((int)Math.round(amount * 255.0), 0, 255),
            constrain((int)Math.round(amount2 * 255.0), 0, 255),
            constrain((int)Math.round(amount3 * 255.0), 0, 255)
        );
    }

    public static void XYZToLAB(double amount, double amount2, double amount3, double[] values) {
        if (values.length == 3) {
            amount = pivotXyzComponent(amount / 95.047);
            amount2 = pivotXyzComponent(amount2 / 100.0);
            amount3 = pivotXyzComponent(amount3 / 108.883);
            values[0] = Math.max(0.0, 116.0 * amount2 - 16.0);
            values[1] = (amount - amount2) * 500.0;
            values[2] = (amount2 - amount3) * 200.0;
        } else {
            throw new IllegalArgumentException("outLab must have a length of 3.");
        }
    }

    public static int blendARGB(int number, int number2, float amount) {
        float amount2 = 1.0F - amount;
        float amount3 = Color.alpha(number);
        float amount4 = Color.alpha(number2);
        float amount5 = Color.red(number);
        float amount6 = Color.red(number2);
        float amount7 = Color.green(number);
        float amount8 = Color.green(number2);
        float amount9 = Color.blue(number);
        float amount10 = Color.blue(number2);
        return Color.argb(
            (int)(amount3 * amount2 + amount4 * amount), (int)(amount5 * amount2 + amount6 * amount), (int)(amount7 * amount2 + amount8 * amount), (int)(amount9 * amount2 + amount10 * amount)
        );
    }

    public static void blendHSL(float[] values, float[] values2, float amount, float[] values3) {
        if (values3.length == 3) {
            float amount2 = 1.0F - amount;
            values3[0] = circularInterpolate(values[0], values2[0], amount);
            values3[1] = values[1] * amount2 + values2[1] * amount;
            values3[2] = values[2] * amount2 + values2[2] * amount;
        } else {
            throw new IllegalArgumentException("result must have a length of 3.");
        }
    }

    public static void blendLAB(double[] values, double[] values2, double amount, double[] values3) {
        if (values3.length == 3) {
            double amount2 = 1.0 - amount;
            values3[0] = values[0] * amount2 + values2[0] * amount;
            values3[1] = values[1] * amount2 + values2[1] * amount;
            values3[2] = values[2] * amount2 + values2[2] * amount;
        } else {
            throw new IllegalArgumentException("outResult must have a length of 3.");
        }
    }

    public static double calculateContrast(int number, int number2) {
        if (Color.alpha(number2) == 255) {
            int number3 = number;
            if (Color.alpha(number) < 255) {
                number3 = compositeColors(number, number2);
            }

            double amount = calculateLuminance(number3) + 0.05;
            double amount2 = calculateLuminance(number2) + 0.05;
            return Math.max(amount, amount2) / Math.min(amount, amount2);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("background can not be translucent: #");
            builder.append(Integer.toHexString(number2));
            throw new IllegalArgumentException(builder.toString());
        }
    }

    public static double calculateLuminance(int number) {
        double[] values = getTempDouble3Array();
        colorToXYZ(number, values);
        return values[1] / 100.0;
    }

    public static int calculateMinimumAlpha(int number, int number2, float amount) {
        int number3 = Color.alpha(number2);
        int number4 = 255;
        if (number3 != 255) {
            StringBuilder builder = new StringBuilder();
            builder.append("background can not be translucent: #");
            builder.append(Integer.toHexString(number2));
            throw new IllegalArgumentException(builder.toString());
        } else {
            double amount2 = calculateContrast(setAlphaComponent(number, 255), number2);
            double amount3 = amount;
            if (amount2 < amount3) {
                return -1;
            } else {
                number3 = 0;

                for (int index = 0; number3 <= 10 && number4 - index > 1; number3++) {
                    int number5 = (index + number4) / 2;
                    if (calculateContrast(setAlphaComponent(number, number5), number2) < amount3) {
                        index = number5;
                    } else {
                        number4 = number5;
                    }
                }

                return number4;
            }
        }
    }

    public static float circularInterpolate(float amount, float amount2, float amount3) {
        float amount4 = amount;
        float amount5 = amount2;
        if (Math.abs(amount2 - amount) > 180.0F) {
            if (amount2 > amount) {
                amount4 = amount + 360.0F;
                amount5 = amount2;
            } else {
                amount5 = amount2 + 360.0F;
                amount4 = amount;
            }
        }

        return (amount4 + (amount5 - amount4) * amount3) % 360.0F;
    }

    public static void colorToHSL(int number, float[] values) {
        RGBToHSL(Color.red(number), Color.green(number), Color.blue(number), values);
    }

    public static void colorToLAB(int number, double[] values) {
        RGBToLAB(Color.red(number), Color.green(number), Color.blue(number), values);
    }

    public static void colorToM3HCT(int number, float[] values) {
        CamColor.getM3HCTfromColor(number, values);
    }

    public static void colorToXYZ(int number, double[] values) {
        RGBToXYZ(Color.red(number), Color.green(number), Color.blue(number), values);
    }

    private static int compositeAlpha(int number, int number2) {
        return 255 - (255 - number2) * (255 - number) / 255;
    }

    public static int compositeColors(int number, int number2) {
        int number3 = Color.alpha(number2);
        int number4 = Color.alpha(number);
        int number5 = compositeAlpha(number4, number3);
        return Color.argb(
            number5,
            compositeComponent(Color.red(number), number4, Color.red(number2), number3, number5),
            compositeComponent(Color.green(number), number4, Color.green(number2), number3, number5),
            compositeComponent(Color.blue(number), number4, Color.blue(number2), number3, number5)
        );
    }

    public static Color compositeColors(Color color, Color color2) {
        return ColorUtils$Api26Impl.compositeColors(color, color2);
    }

    private static int compositeComponent(int number, int number2, int number3, int number4, int number5) {
        return number5 == 0 ? 0 : (number * 255 * number2 + number3 * number4 * (255 - number2)) / (number5 * 255);
    }

    private static float constrain(float amount, float amount2, float amount3) {
        if (!(amount < amount2)) {
            amount2 = Math.min(amount, amount3);
        }

        return amount2;
    }

    private static int constrain(int number, int number2, int number3) {
        if (number >= number2) {
            number2 = Math.min(number, number3);
        }

        return number2;
    }

    public static double distanceEuclidean(double[] values, double[] values2) {
        return Math.sqrt(Math.pow(values[0] - values2[0], 2.0) + Math.pow(values[1] - values2[1], 2.0) + Math.pow(values[2] - values2[2], 2.0));
    }

    private static double[] getTempDouble3Array() {
        ThreadLocal threadLocal = TEMP_ARRAY;
        double[] values = (double[])threadLocal.get();
        double[] values2 = values;
        if (values == null) {
            values2 = new double[3];
            threadLocal.set(values2);
        }

        return values2;
    }

    private static double pivotXyzComponent(double amount) {
        if (amount > 0.008856) {
            amount = Math.pow(amount, 0.3333333333333333);
        } else {
            amount = (amount * 903.3 + 16.0) / 116.0;
        }

        return amount;
    }

    public static int setAlphaComponent(int number, int number2) {
        if (number2 >= 0 && number2 <= 255) {
            return number & 16777215 | number2 << 24;
        } else {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
    }
}
