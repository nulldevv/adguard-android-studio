package androidx.core.util;

import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.core.util.TypedValueCompat$Api34Impl;

public class TypedValueCompat {
    private static final float INCHES_PER_MM = 0.03937008F;
    private static final float INCHES_PER_PT = 0.013888889F;

    private TypedValueCompat() {
    }

    public static float deriveDimension(int number, float amount, DisplayMetrics displayMetrics) {
        if (VERSION.SDK_INT >= 34) {
            return TypedValueCompat$Api34Impl.deriveDimension(number, amount, displayMetrics);
        } else {
            float amount2 = amount;
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        if (number != 3) {
                            if (number == 4) {
                                amount2 = displayMetrics.xdpi;
                                if (amount2 == 0.0F) {
                                    return 0.0F;
                                }

                                return amount / amount2;
                            }

                            if (number != 5) {
                                StringBuilder builder = new StringBuilder();
                                builder.append("Invalid unitToConvertTo ");
                                builder.append(number);
                                throw new IllegalArgumentException(builder.toString());
                            }

                            amount2 = displayMetrics.xdpi;
                            if (amount2 == 0.0F) {
                                return 0.0F;
                            }

                            amount2 = amount / amount2;
                            amount = 0.03937008F;
                        } else {
                            amount2 = displayMetrics.xdpi;
                            if (amount2 == 0.0F) {
                                return 0.0F;
                            }

                            amount2 = amount / amount2;
                            amount = 0.013888889F;
                        }

                        return amount2 / amount;
                    }

                    amount2 = displayMetrics.scaledDensity;
                    if (amount2 == 0.0F) {
                        return 0.0F;
                    }

                    return amount / amount2;
                }

                amount2 = displayMetrics.density;
                if (amount2 == 0.0F) {
                    return 0.0F;
                }

                amount2 = amount / amount2;
            }

            return amount2;
        }
    }

    public static float dpToPx(float amount, DisplayMetrics displayMetrics) {
        return TypedValue.applyDimension(1, amount, displayMetrics);
    }

    public static int getUnitFromComplexDimension(int number) {
        return number & 15;
    }

    public static float pxToDp(float amount, DisplayMetrics displayMetrics) {
        return deriveDimension(1, amount, displayMetrics);
    }

    public static float pxToSp(float amount, DisplayMetrics displayMetrics) {
        return deriveDimension(2, amount, displayMetrics);
    }

    public static float spToPx(float amount, DisplayMetrics displayMetrics) {
        return TypedValue.applyDimension(2, amount, displayMetrics);
    }
}
