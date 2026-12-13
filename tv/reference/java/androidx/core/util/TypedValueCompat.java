package androidx.core.util;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class TypedValueCompat {
    private static final float INCHES_PER_MM = 0.03937008f;
    private static final float INCHES_PER_PT = 0.013888889f;

    @RequiresApi(34)
    public static class Api34Impl {
        private Api34Impl() {
        }

        @DoNotInline
        public static float deriveDimension(int i9, float f9, DisplayMetrics displayMetrics) {
            return TypedValue.deriveDimension(i9, f9, displayMetrics);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ComplexDimensionUnit {
    }

    private TypedValueCompat() {
    }

    public static float deriveDimension(int i9, float f9, @NonNull DisplayMetrics displayMetrics) {
        float f10;
        float f11;
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.deriveDimension(i9, f9, displayMetrics);
        }
        if (i9 == 0) {
            return f9;
        }
        if (i9 == 1) {
            float f12 = displayMetrics.density;
            if (f12 == 0.0f) {
                return 0.0f;
            }
            return f9 / f12;
        }
        if (i9 == 2) {
            float f13 = displayMetrics.scaledDensity;
            if (f13 == 0.0f) {
                return 0.0f;
            }
            return f9 / f13;
        }
        if (i9 == 3) {
            float f14 = displayMetrics.xdpi;
            if (f14 == 0.0f) {
                return 0.0f;
            }
            f10 = f9 / f14;
            f11 = INCHES_PER_PT;
        } else {
            if (i9 == 4) {
                float f15 = displayMetrics.xdpi;
                if (f15 == 0.0f) {
                    return 0.0f;
                }
                return f9 / f15;
            }
            if (i9 != 5) {
                throw new IllegalArgumentException("Invalid unitToConvertTo " + i9);
            }
            float f16 = displayMetrics.xdpi;
            if (f16 == 0.0f) {
                return 0.0f;
            }
            f10 = f9 / f16;
            f11 = INCHES_PER_MM;
        }
        return f10 / f11;
    }

    public static float dpToPx(float f9, @NonNull DisplayMetrics displayMetrics) {
        return TypedValue.applyDimension(1, f9, displayMetrics);
    }

    @SuppressLint({"WrongConstant"})
    public static int getUnitFromComplexDimension(int i9) {
        return i9 & 15;
    }

    public static float pxToDp(float f9, @NonNull DisplayMetrics displayMetrics) {
        return deriveDimension(1, f9, displayMetrics);
    }

    public static float pxToSp(float f9, @NonNull DisplayMetrics displayMetrics) {
        return deriveDimension(2, f9, displayMetrics);
    }

    public static float spToPx(float f9, @NonNull DisplayMetrics displayMetrics) {
        return TypedValue.applyDimension(2, f9, displayMetrics);
    }
}
