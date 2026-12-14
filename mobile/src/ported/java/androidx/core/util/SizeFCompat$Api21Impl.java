package androidx.core.util;

/** SizeFCompat.java */
final class SizeFCompat$Api21Impl {
    private SizeFCompat$Api21Impl() {}

    public static android.util.SizeF toSizeF(androidx.core.util.SizeFCompat sizeFCompat) {
        androidx.core.util.Preconditions.checkNotNull((Object) sizeFCompat);
        float value = sizeFCompat.getWidth();
        float value2 = sizeFCompat.getHeight();
        return new android.util.SizeF(value, value2);
    }

    public static androidx.core.util.SizeFCompat toSizeFCompat(android.util.SizeF sizeF) {
        androidx.core.util.Preconditions.checkNotNull((Object) sizeF);
        float value = sizeF.getWidth();
        float value2 = sizeF.getHeight();
        return new androidx.core.util.SizeFCompat(value, value2);
    }
}
