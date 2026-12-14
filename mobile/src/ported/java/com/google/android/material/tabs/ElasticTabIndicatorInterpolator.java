package com.google.android.material.tabs;

/** ElasticTabIndicatorInterpolator.java */
class ElasticTabIndicatorInterpolator extends com.google.android.material.tabs.TabIndicatorInterpolator {
    public ElasticTabIndicatorInterpolator() {
        super();
    }

    private static float accInterp(float value) {
        double value2 = (double) value;
        double value3 = (value2 * 3.141592653589793d);
        double value4 = (value3 / 2.0d);
        double value5 = Math.cos(value4);
        double value6 = (1.0d - value5);
        return (float) value6;
    }

    private static float decInterp(float value) {
        double value2 = (double) value;
        double value3 = (value2 * 3.141592653589793d);
        double value4 = (value3 / 2.0d);
        double value5 = Math.sin(value4);
        return (float) value5;
    }

    public void updateIndicatorForOffset(com.google.android.material.tabs.TabLayout tabLayout, android.view.View view, android.view.View view2, float value, android.graphics.drawable.Drawable drawable) {
        android.graphics.RectF rectF = com.google.android.material.tabs.TabIndicatorInterpolator.calculateIndicatorWidthForTab(tabLayout, view);
        android.graphics.RectF rectF2 = com.google.android.material.tabs.TabIndicatorInterpolator.calculateIndicatorWidthForTab(tabLayout, view2);
        float value2 = rectF.left;
        float value3 = rectF2.left;
        int value4 = (value2 == value3 ? 0 : value2 < value3 ? -1 : 1);
        if (value4 >= 0) {
            float value5 = com.google.android.material.tabs.ElasticTabIndicatorInterpolator.decInterp(value);
            float value6 = com.google.android.material.tabs.ElasticTabIndicatorInterpolator.accInterp(value);
            float value7 = rectF.left;
            int value8 = (int) value7;
            float value9 = rectF2.left;
            int value10 = (int) value9;
            int value11 = com.google.android.material.animation.AnimationUtils.lerp(value8, value10, value5);
            android.graphics.Rect rect = drawable.getBounds();
            int value12 = rect.top;
            float value13 = rectF.right;
            int value14 = (int) value13;
            float value15 = rectF2.right;
            int value16 = (int) value15;
            int value17 = com.google.android.material.animation.AnimationUtils.lerp(value14, value16, value6);
            android.graphics.Rect rect2 = drawable.getBounds();
            int value18 = rect2.bottom;
            drawable.setBounds(value11, value12, value17, value18);
            return;
        }
        float value19 = com.google.android.material.tabs.ElasticTabIndicatorInterpolator.accInterp(value);
        float value20 = com.google.android.material.tabs.ElasticTabIndicatorInterpolator.decInterp(value);
        float value21 = rectF.left;
        int value22 = (int) value21;
        float value23 = rectF2.left;
        int value24 = (int) value23;
        int value25 = com.google.android.material.animation.AnimationUtils.lerp(value22, value24, value19);
        android.graphics.Rect rect3 = drawable.getBounds();
        int value26 = rect3.top;
        float value27 = rectF.right;
        int value28 = (int) value27;
        float value29 = rectF2.right;
        int value30 = (int) value29;
        int value31 = com.google.android.material.animation.AnimationUtils.lerp(value28, value30, value20);
        android.graphics.Rect rect4 = drawable.getBounds();
        int value32 = rect4.bottom;
        drawable.setBounds(value25, value26, value31, value32);
    }
}
