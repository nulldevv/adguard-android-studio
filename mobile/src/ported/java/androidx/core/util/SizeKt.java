package androidx.core.util;

/** Size.kt */
public final class SizeKt {
    private SizeKt() {}

    public static final float component1(android.util.SizeF sizeF) {
        return sizeF.getWidth();
    }

    public static final float component1(androidx.core.util.SizeFCompat sizeFCompat) {
        return sizeFCompat.getWidth();
    }

    public static final int component1(android.util.Size size) {
        return size.getWidth();
    }

    public static final float component2(android.util.SizeF sizeF) {
        return sizeF.getHeight();
    }

    public static final float component2(androidx.core.util.SizeFCompat sizeFCompat) {
        return sizeFCompat.getHeight();
    }

    public static final int component2(android.util.Size size) {
        return size.getHeight();
    }
}
