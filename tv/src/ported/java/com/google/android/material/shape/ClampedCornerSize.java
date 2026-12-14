package com.google.android.material.shape;

/** ClampedCornerSize.java */
public final class ClampedCornerSize implements com.google.android.material.shape.CornerSize {
    private final float target;

    public ClampedCornerSize(float value) {
        this.target = value;
    }

    public static com.google.android.material.shape.ClampedCornerSize createFromCornerSize(com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize) {
        float value = absoluteCornerSize.getCornerSize();
        return new com.google.android.material.shape.ClampedCornerSize(value);
    }

    private static float getMaxCornerSize(android.graphics.RectF rectF) {
        float value = rectF.width();
        float value2 = (value / 2.0f);
        float value3 = rectF.height();
        float value4 = (value3 / 2.0f);
        return Math.min(value2, value4);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.google.android.material.shape.ClampedCornerSize;
            if (flag) {
                com.google.android.material.shape.ClampedCornerSize clampedCornerSize = (com.google.android.material.shape.ClampedCornerSize) object;
                float value = this.target;
                float value2 = clampedCornerSize.target;
                int value3 = (value == value2 ? 0 : value > value2 ? 1 : -1);
                if (value3 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public float getCornerSize(android.graphics.RectF rectF) {
        float value = this.target;
        float value2 = com.google.android.material.shape.ClampedCornerSize.getMaxCornerSize(rectF);
        return Math.min(value, value2);
    }

    public int hashCode() {
        float value = this.target;
        Float item = Float.valueOf(value);
        Object[] array = new Object[] {item};
        return java.util.Arrays.hashCode(array);
    }
}
