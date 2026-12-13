package com.google.android.material.math;

/* JADX INFO: loaded from: classes2.dex */
public final class MathUtils {
    public static final float DEFAULT_EPSILON = 1.0E-4f;

    private MathUtils() {
    }

    public static float dist(float f9, float f10, float f11, float f12) {
        return (float) Math.hypot(f11 - f9, f12 - f10);
    }

    public static float distanceToFurthestCorner(float f9, float f10, float f11, float f12, float f13, float f14) {
        return max(dist(f9, f10, f11, f12), dist(f9, f10, f13, f12), dist(f9, f10, f13, f14), dist(f9, f10, f11, f14));
    }

    public static float floorMod(float f9, int i9) {
        float f10 = i9;
        int i10 = (int) (f9 / f10);
        if (Math.signum(f9) * f10 < 0.0f && i10 * i9 != f9) {
            i10--;
        }
        return f9 - (i10 * i9);
    }

    public static boolean geq(float f9, float f10, float f11) {
        return f9 + f11 >= f10;
    }

    public static float lerp(float f9, float f10, float f11) {
        return ((1.0f - f11) * f9) + (f11 * f10);
    }

    private static float max(float f9, float f10, float f11, float f12) {
        if (f9 > f10 && f9 > f11 && f9 > f12) {
            return f9;
        }
        if (f10 <= f11 || f10 <= f12) {
            return f11 > f12 ? f11 : f12;
        }
        return f10;
    }

    public static int floorMod(int i9, int i10) {
        int i11 = i9 / i10;
        if ((i9 ^ i10) < 0 && i11 * i10 != i9) {
            i11--;
        }
        return i9 - (i11 * i10);
    }
}
