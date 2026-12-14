package com.google.android.material.shape;

/** AbsoluteCornerSize.java */
public final class AbsoluteCornerSize implements com.google.android.material.shape.CornerSize {
    private final float size;

    public AbsoluteCornerSize(float value) {
        this.size = value;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.google.android.material.shape.AbsoluteCornerSize;
            if (flag) {
                com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize = (com.google.android.material.shape.AbsoluteCornerSize) object;
                float value = this.size;
                float value2 = absoluteCornerSize.size;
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

    public float getCornerSize() {
        return this.size;
    }

    public float getCornerSize(android.graphics.RectF rectF) {
        return this.size;
    }

    public int hashCode() {
        float value = this.size;
        Float item = Float.valueOf(value);
        Object[] array = new Object[] {item};
        return java.util.Arrays.hashCode(array);
    }
}
