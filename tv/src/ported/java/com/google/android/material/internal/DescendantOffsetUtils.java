package com.google.android.material.internal;

/** DescendantOffsetUtils.java */
public class DescendantOffsetUtils {
    private static final ThreadLocal matrix;
    private static final ThreadLocal rectF;

    static {
        ThreadLocal threadLocal = new ThreadLocal();
        matrix = threadLocal;
        ThreadLocal threadLocal2 = new ThreadLocal();
        rectF = threadLocal2;
    }

    public DescendantOffsetUtils() {}

    public static void getDescendantRect(android.view.ViewGroup viewGroup, android.view.View view, android.graphics.Rect rect) {
        int value = view.getWidth();
        int value2 = view.getHeight();
        rect.set(0, 0, value, value2);
        com.google.android.material.internal.DescendantOffsetUtils.offsetDescendantRect(viewGroup, view, rect);
    }

    private static void offsetDescendantMatrix(android.view.ViewParent viewParent, android.view.View view, android.graphics.Matrix matrix) {
        android.view.ViewParent viewParent2 = view.getParent();
        boolean flag = viewParent2 instanceof android.view.View;
        if (!flag) {
            int value = view.getLeft();
            float value2 = (float) value;
            int value3 = view.getTop();
            float value4 = (float) value3;
            matrix.preTranslate(value2, value4);
            android.graphics.Matrix matrix2 = view.getMatrix();
            boolean flag2 = matrix2.isIdentity();
            if (flag2) {
                return;
            }
            android.graphics.Matrix matrix3 = view.getMatrix();
            matrix.preConcat(matrix3);
            return;
        }
        if (viewParent2 == viewParent) {
            int value5 = view.getLeft();
            float value6 = (float) value5;
            int value7 = view.getTop();
            float value8 = (float) value7;
            matrix.preTranslate(value6, value8);
            android.graphics.Matrix matrix4 = view.getMatrix();
            boolean flag3 = matrix4.isIdentity();
            if (flag3) {
                return;
            }
            android.graphics.Matrix matrix5 = view.getMatrix();
            matrix.preConcat(matrix5);
            return;
        }
        android.view.View view2 = (android.view.View) viewParent2;
        com.google.android.material.internal.DescendantOffsetUtils.offsetDescendantMatrix(viewParent, view2, matrix);
        int value9 = view2.getScrollX();
        int value10 = -value9;
        float value11 = (float) value10;
        int value12 = view2.getScrollY();
        int value13 = -value12;
        float value14 = (float) value13;
        matrix.preTranslate(value11, value14);
        int value15 = view.getLeft();
        float value16 = (float) value15;
        int value17 = view.getTop();
        float value18 = (float) value17;
        matrix.preTranslate(value16, value18);
        android.graphics.Matrix matrix6 = view.getMatrix();
        boolean flag4 = matrix6.isIdentity();
        if (flag4) {
            return;
        }
        android.graphics.Matrix matrix7 = view.getMatrix();
        matrix.preConcat(matrix7);
    }

    public static void offsetDescendantRect(android.view.ViewGroup viewGroup, android.view.View view, android.graphics.Rect rect) {
        ThreadLocal threadLocal = com.google.android.material.internal.DescendantOffsetUtils.matrix;
        Object object = threadLocal.get();
        android.graphics.Matrix matrix2 = (android.graphics.Matrix) object;
        if (matrix2 != null) {
            matrix2.reset();
            com.google.android.material.internal.DescendantOffsetUtils.offsetDescendantMatrix((android.view.ViewParent) viewGroup, view, matrix2);
            ThreadLocal threadLocal2 = com.google.android.material.internal.DescendantOffsetUtils.rectF;
            Object object2 = threadLocal2.get();
            android.graphics.RectF rectF2 = (android.graphics.RectF) object2;
            if (rectF2 != null) {
                rectF2.set(rect);
                matrix2.mapRect(rectF2);
                float value = rectF2.left;
                float value2 = (value + 0.5f);
                int value3 = (int) value2;
                float value4 = rectF2.top;
                float value5 = (value4 + 0.5f);
                int value6 = (int) value5;
                float value7 = rectF2.right;
                float value8 = (value7 + 0.5f);
                int value9 = (int) value8;
                float value10 = rectF2.bottom;
                float value11 = (value10 + 0.5f);
                int value12 = (int) value11;
                rect.set(value3, value6, value9, value12);
                return;
            }
            android.graphics.RectF rectF3 = new android.graphics.RectF();
            threadLocal2.set((Object) rectF3);
            rectF3.set(rect);
            matrix2.mapRect(rectF3);
            float value13 = rectF3.left;
            float value14 = (value13 + 0.5f);
            int value15 = (int) value14;
            float value16 = rectF3.top;
            float value17 = (value16 + 0.5f);
            int value18 = (int) value17;
            float value19 = rectF3.right;
            float value20 = (value19 + 0.5f);
            int value21 = (int) value20;
            float value22 = rectF3.bottom;
            float value23 = (value22 + 0.5f);
            int value24 = (int) value23;
            rect.set(value15, value18, value21, value24);
            return;
        }
        android.graphics.Matrix matrix3 = new android.graphics.Matrix();
        threadLocal.set((Object) matrix3);
        com.google.android.material.internal.DescendantOffsetUtils.offsetDescendantMatrix((android.view.ViewParent) viewGroup, view, matrix3);
        ThreadLocal threadLocal3 = com.google.android.material.internal.DescendantOffsetUtils.rectF;
        Object object3 = threadLocal3.get();
        android.graphics.RectF rectF4 = (android.graphics.RectF) object3;
        if (rectF4 != null) {
            rectF4.set(rect);
            matrix3.mapRect(rectF4);
            float value25 = rectF4.left;
            float value26 = (value25 + 0.5f);
            int value27 = (int) value26;
            float value28 = rectF4.top;
            float value29 = (value28 + 0.5f);
            int value30 = (int) value29;
            float value31 = rectF4.right;
            float value32 = (value31 + 0.5f);
            int value33 = (int) value32;
            float value34 = rectF4.bottom;
            float value35 = (value34 + 0.5f);
            int value36 = (int) value35;
            rect.set(value27, value30, value33, value36);
            return;
        }
        android.graphics.RectF rectF5 = new android.graphics.RectF();
        threadLocal3.set((Object) rectF5);
        rectF5.set(rect);
        matrix3.mapRect(rectF5);
        float value37 = rectF5.left;
        float value38 = (value37 + 0.5f);
        int value39 = (int) value38;
        float value40 = rectF5.top;
        float value41 = (value40 + 0.5f);
        int value42 = (int) value41;
        float value43 = rectF5.right;
        float value44 = (value43 + 0.5f);
        int value45 = (int) value44;
        float value46 = rectF5.bottom;
        float value47 = (value46 + 0.5f);
        int value48 = (int) value47;
        rect.set(value39, value42, value45, value48);
    }
}
