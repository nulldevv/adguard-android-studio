package androidx.core.util;

/** Half.kt */
public final class HalfKt {
    private HalfKt() {}

    public static final android.util.Half toHalf(double value) {
        float value2 = (float) value;
        return android.util.Half.valueOf(value2);
    }

    public static final android.util.Half toHalf(float value) {
        return android.util.Half.valueOf(value);
    }

    public static final android.util.Half toHalf(String text) {
        return android.util.Half.valueOf(text);
    }

    public static final android.util.Half toHalf(short value) {
        return android.util.Half.valueOf(value);
    }
}
