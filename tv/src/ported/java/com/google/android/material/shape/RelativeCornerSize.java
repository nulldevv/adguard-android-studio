package com.google.android.material.shape;

/** RelativeCornerSize.java */
public final class RelativeCornerSize implements com.google.android.material.shape.CornerSize {
    private final float percent;

    public RelativeCornerSize(float value) {
        this.percent = value;
    }

    public static com.google.android.material.shape.RelativeCornerSize createFromCornerSize(android.graphics.RectF rectF, com.google.android.material.shape.CornerSize cornerSize) {
        boolean flag = cornerSize instanceof com.google.android.material.shape.RelativeCornerSize;
        if (!flag) {
            float value = cornerSize.getCornerSize(rectF);
            float value2 = com.google.android.material.shape.RelativeCornerSize.getMaxCornerSize(rectF);
            float value3 = (value / value2);
            com.google.android.material.shape.RelativeCornerSize relativeCornerSize = new com.google.android.material.shape.RelativeCornerSize(value3);
            return relativeCornerSize;
        }
        com.google.android.material.shape.RelativeCornerSize relativeCornerSize2 = (com.google.android.material.shape.RelativeCornerSize) cornerSize;
        return relativeCornerSize2;
    }

    private static float getMaxCornerSize(android.graphics.RectF rectF) {
        float value = rectF.width();
        float value2 = rectF.height();
        return Math.min(value, value2);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.google.android.material.shape.RelativeCornerSize;
            if (flag) {
                com.google.android.material.shape.RelativeCornerSize relativeCornerSize = (com.google.android.material.shape.RelativeCornerSize) object;
                float value = this.percent;
                float value2 = relativeCornerSize.percent;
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
        float value = this.percent;
        float value2 = com.google.android.material.shape.RelativeCornerSize.getMaxCornerSize(rectF);
        return (value * value2);
    }

    public float getRelativePercent() {
        return this.percent;
    }

    public int hashCode() {
        float value = this.percent;
        Float item = Float.valueOf(value);
        Object[] array = new Object[] {item};
        return java.util.Arrays.hashCode(array);
    }
}
