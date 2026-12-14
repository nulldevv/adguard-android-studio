package androidx.core.util;

/** SizeFCompat.java */
public final class SizeFCompat {
    private final float mHeight;
    private final float mWidth;

    public SizeFCompat(float value, float value2) {
        float value3 = androidx.core.util.Preconditions.checkArgumentFinite(value, "width");
        this.mWidth = value3;
        float value4 = androidx.core.util.Preconditions.checkArgumentFinite(value2, "height");
        this.mHeight = value4;
    }

    public static androidx.core.util.SizeFCompat toSizeFCompat(android.util.SizeF sizeF) {
        return androidx.core.util.SizeFCompat$Api21Impl.toSizeFCompat(sizeF);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.core.util.SizeFCompat;
            if (flag) {
                androidx.core.util.SizeFCompat sizeFCompat = (androidx.core.util.SizeFCompat) object;
                float value = sizeFCompat.mWidth;
                float value2 = this.mWidth;
                int value3 = (value == value2 ? 0 : value > value2 ? 1 : -1);
                if (value3 != 0) {
                    return false;
                }
                float value4 = sizeFCompat.mHeight;
                float value5 = this.mHeight;
                int value6 = (value4 == value5 ? 0 : value4 > value5 ? 1 : -1);
                if (value6 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public float getHeight() {
        return this.mHeight;
    }

    public float getWidth() {
        return this.mWidth;
    }

    public int hashCode() {
        float value = this.mWidth;
        int value2 = Float.floatToIntBits(value);
        float value3 = this.mHeight;
        int value4 = Float.floatToIntBits(value3);
        return (value2 ^ value4);
    }

    public android.util.SizeF toSizeF() {
        return androidx.core.util.SizeFCompat$Api21Impl.toSizeF(this);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        float value = this.mWidth;
        stringBuilder.append(value);
        stringBuilder.append("x");
        float value2 = this.mHeight;
        stringBuilder.append(value2);
        return stringBuilder.toString();
    }
}
