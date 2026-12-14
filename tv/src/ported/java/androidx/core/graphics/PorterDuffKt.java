package androidx.core.graphics;

/** PorterDuff.kt */
public final class PorterDuffKt {
    private PorterDuffKt() {}

    public static final android.graphics.PorterDuffColorFilter toColorFilter(android.graphics.PorterDuff.Mode mode, int value) {
        return new android.graphics.PorterDuffColorFilter(value, mode);
    }

    public static final android.graphics.PorterDuffXfermode toXfermode(android.graphics.PorterDuff.Mode mode) {
        return new android.graphics.PorterDuffXfermode(mode);
    }
}
