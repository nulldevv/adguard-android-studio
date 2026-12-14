package com.google.android.material.tabs;

/** FadeTabIndicatorInterpolator.java */
class FadeTabIndicatorInterpolator extends com.google.android.material.tabs.TabIndicatorInterpolator {
    private static final float FADE_THRESHOLD = 0.5f;

    public FadeTabIndicatorInterpolator() {
        super();
    }

    public void updateIndicatorForOffset(com.google.android.material.tabs.TabLayout tabLayout, android.view.View view, android.view.View view2, float value, android.graphics.drawable.Drawable drawable) {
        int value2 = (value == 0.5f ? 0 : value < 0.5f ? -1 : 1);
        if (value2 >= 0) {
            android.graphics.RectF rectF = com.google.android.material.tabs.TabIndicatorInterpolator.calculateIndicatorWidthForTab(tabLayout, view2);
            if (value2 >= 0) {
                float value3 = com.google.android.material.animation.AnimationUtils.lerp(0.0f, 1.0f, 0.5f, 1.0f, value);
                float value4 = rectF.left;
                int value5 = (int) value4;
                android.graphics.Rect rect = drawable.getBounds();
                int value6 = rect.top;
                float value7 = rectF.right;
                int value8 = (int) value7;
                android.graphics.Rect rect2 = drawable.getBounds();
                int value9 = rect2.bottom;
                drawable.setBounds(value5, value6, value8, value9);
                float value10 = (value3 * 255.0f);
                int value11 = (int) value10;
                drawable.setAlpha(value11);
                return;
            }
            float value12 = com.google.android.material.animation.AnimationUtils.lerp(1.0f, 0.0f, 0.0f, 0.5f, value);
            float value13 = rectF.left;
            int value14 = (int) value13;
            android.graphics.Rect rect3 = drawable.getBounds();
            int value15 = rect3.top;
            float value16 = rectF.right;
            int value17 = (int) value16;
            android.graphics.Rect rect4 = drawable.getBounds();
            int value18 = rect4.bottom;
            drawable.setBounds(value14, value15, value17, value18);
            float value19 = (value12 * 255.0f);
            int value20 = (int) value19;
            drawable.setAlpha(value20);
            return;
        }
        android.graphics.RectF rectF2 = com.google.android.material.tabs.TabIndicatorInterpolator.calculateIndicatorWidthForTab(tabLayout, view);
        if (value2 >= 0) {
            float value21 = com.google.android.material.animation.AnimationUtils.lerp(0.0f, 1.0f, 0.5f, 1.0f, value);
            float value22 = rectF2.left;
            int value23 = (int) value22;
            android.graphics.Rect rect5 = drawable.getBounds();
            int value24 = rect5.top;
            float value25 = rectF2.right;
            int value26 = (int) value25;
            android.graphics.Rect rect6 = drawable.getBounds();
            int value27 = rect6.bottom;
            drawable.setBounds(value23, value24, value26, value27);
            float value28 = (value21 * 255.0f);
            int value29 = (int) value28;
            drawable.setAlpha(value29);
            return;
        }
        float value30 = com.google.android.material.animation.AnimationUtils.lerp(1.0f, 0.0f, 0.0f, 0.5f, value);
        float value31 = rectF2.left;
        int value32 = (int) value31;
        android.graphics.Rect rect7 = drawable.getBounds();
        int value33 = rect7.top;
        float value34 = rectF2.right;
        int value35 = (int) value34;
        android.graphics.Rect rect8 = drawable.getBounds();
        int value36 = rect8.bottom;
        drawable.setBounds(value32, value33, value35, value36);
        float value37 = (value30 * 255.0f);
        int value38 = (int) value37;
        drawable.setAlpha(value38);
    }
}
