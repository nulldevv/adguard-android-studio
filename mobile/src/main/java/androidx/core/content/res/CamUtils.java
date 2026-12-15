package androidx.core.content.res;

import android.graphics.Color;
import androidx.core.graphics.ColorUtils;

final class CamUtils {
    static final float[][] CAM16RGB_TO_XYZ = new float[][]{
        {1.8620678F, -1.0112547F, 0.14918678F}, {0.38752654F, 0.62144744F, -0.00897398F}, {-0.0158415F, -0.03412294F, 1.0499644F}
    };
    static final float[][] SRGB_TO_XYZ = new float[][]{
        {0.41233894F, 0.35762063F, 0.18051042F}, {0.2126F, 0.7152F, 0.0722F}, {0.01932141F, 0.11916382F, 0.9503448F}
    };
    static final float[] WHITE_POINT_D65 = new float[]{95.047F, 100.0F, 108.883F};
    static final float[][] XYZ_TO_CAM16RGB = new float[][]{
        {0.401288F, 0.650173F, -0.051461F}, {-0.250268F, 1.204414F, 0.045854F}, {-0.002079F, 0.048952F, 0.953127F}
    };

    private CamUtils() {
    }

    public static int intFromLStar(float amount) {
        if (amount < 1.0F) {
            return -16777216;
        } else if (amount > 99.0F) {
            return -1;
        } else {
            float amount2 = (amount + 16.0F) / 116.0F;
            if (amount > 8.0F) {
                amount = amount2 * amount2 * amount2;
            } else {
                amount /= 903.2963F;
            }

            float amount3 = amount2 * amount2 * amount2;
            boolean flag = amount3 > 0.008856452F;

            float amount4;
            if (flag) {
                amount4 = amount3;
            } else {
                amount4 = (amount2 * 116.0F - 16.0F) / 903.2963F;
            }

            if (!flag) {
                amount3 = (amount2 * 116.0F - 16.0F) / 903.2963F;
            }

            float[] values = WHITE_POINT_D65;
            return ColorUtils.XYZToColor(amount4 * values[0], amount * values[1], amount3 * values[2]);
        }
    }

    public static float lStarFromInt(int number) {
        return lStarFromY(yFromInt(number));
    }

    public static float lStarFromY(float amount) {
        amount /= 100.0F;
        return amount <= 0.008856452F ? amount * 903.2963F : (float)Math.cbrt(amount) * 116.0F - 16.0F;
    }

    public static float lerp(float amount, float amount2, float amount3) {
        return amount + (amount2 - amount) * amount3;
    }

    public static float linearized(int number) {
        float amount = number / 255.0F;
        if (amount <= 0.04045F) {
            amount /= 12.92F;
        } else {
            amount = (float)Math.pow((amount + 0.055F) / 1.055F, 2.4F);
        }

        return amount * 100.0F;
    }

    public static void xyzFromInt(int number, float[] values) {
        float amount = linearized(Color.red(number));
        float amount2 = linearized(Color.green(number));
        float amount3 = linearized(Color.blue(number));
        float[][] values2 = SRGB_TO_XYZ;
        float[] values3 = values2[0];
        values[0] = values3[0] * amount + values3[1] * amount2 + values3[2] * amount3;
        values3 = values2[1];
        values[1] = values3[0] * amount + values3[1] * amount2 + values3[2] * amount3;
        float[] values4 = values2[2];
        values[2] = amount * values4[0] + amount2 * values4[1] + amount3 * values4[2];
    }

    public static float yFromInt(int number) {
        float amount = linearized(Color.red(number));
        float amount2 = linearized(Color.green(number));
        float amount3 = linearized(Color.blue(number));
        float[] values = SRGB_TO_XYZ[1];
        return amount * values[0] + amount2 * values[1] + amount3 * values[2];
    }

    public static float yFromLStar(float amount) {
        if (amount > 8.0F) {
            amount = (float)Math.pow((amount + 16.0) / 116.0, 3.0);
        } else {
            amount /= 903.2963F;
        }

        return amount * 100.0F;
    }
}
