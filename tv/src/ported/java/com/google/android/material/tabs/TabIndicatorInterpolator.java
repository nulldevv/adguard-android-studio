package com.google.android.material.tabs;

/** TabIndicatorInterpolator.java */
class TabIndicatorInterpolator {
    private static final int MIN_INDICATOR_WIDTH = 24;

    public TabIndicatorInterpolator() {}

    public static android.graphics.RectF calculateIndicatorWidthForTab(com.google.android.material.tabs.TabLayout tabLayout, android.view.View view) {
        if (view != null) {
            boolean flag = tabLayout.isTabIndicatorFullWidth();
            if (flag) {
                int value = view.getLeft();
                float value2 = (float) value;
                int value3 = view.getTop();
                float value4 = (float) value3;
                int value5 = view.getRight();
                float value6 = (float) value5;
                int value7 = view.getBottom();
                float value8 = (float) value7;
                return new android.graphics.RectF(value2, value4, value6, value8);
            }
            boolean flag2 = view instanceof com.google.android.material.tabs.TabLayout$TabView;
            if (!flag2) {
                int value9 = view.getLeft();
                float value10 = (float) value9;
                int value11 = view.getTop();
                float value12 = (float) value11;
                int value13 = view.getRight();
                float value14 = (float) value13;
                int value15 = view.getBottom();
                float value16 = (float) value15;
                return new android.graphics.RectF(value10, value12, value14, value16);
            }
            com.google.android.material.tabs.TabLayout$TabView tabView = (com.google.android.material.tabs.TabLayout$TabView) view;
            return com.google.android.material.tabs.TabIndicatorInterpolator.calculateTabViewContentBounds(tabView, 24);
        }
        return new android.graphics.RectF();
    }

    public static android.graphics.RectF calculateTabViewContentBounds(com.google.android.material.tabs.TabLayout$TabView tabView, int value) {
        int value2 = tabView.getContentWidth();
        int value3 = tabView.getContentHeight();
        android.content.Context context = ((android.view.View) tabView).getContext();
        float value4 = com.google.android.material.internal.ViewUtils.dpToPx(context, value);
        int value5 = (int) value4;
        if (value2 >= value5) {
            int value6 = ((android.view.View) tabView).getLeft();
            int value7 = ((android.view.View) tabView).getRight();
            int value8 = (value6 + value7);
            int value9 = (value8 / 2);
            int value10 = ((android.view.View) tabView).getTop();
            int value11 = ((android.view.View) tabView).getBottom();
            int value12 = (value10 + value11);
            int value13 = (value12 / 2);
            int value14 = (value2 / 2);
            int value15 = (value9 - value14);
            int value16 = (value3 / 2);
            int value17 = (value13 - value16);
            int value18 = (value14 + value9);
            int value19 = (value9 / 2);
            int value20 = (value13 + value19);
            float value21 = (float) value15;
            float value22 = (float) value17;
            float value23 = (float) value18;
            float value24 = (float) value20;
            return new android.graphics.RectF(value21, value22, value23, value24);
        }
        int value25 = ((android.view.View) tabView).getLeft();
        int value26 = ((android.view.View) tabView).getRight();
        int value27 = (value25 + value26);
        int value28 = (value27 / 2);
        int value29 = ((android.view.View) tabView).getTop();
        int value30 = ((android.view.View) tabView).getBottom();
        int value31 = (value29 + value30);
        int value32 = (value31 / 2);
        int value33 = (value5 / 2);
        int value34 = (value28 - value33);
        int value35 = (value3 / 2);
        int value36 = (value32 - value35);
        int value37 = (value33 + value28);
        int value38 = (value28 / 2);
        int value39 = (value32 + value38);
        float value40 = (float) value34;
        float value41 = (float) value36;
        float value42 = (float) value37;
        float value43 = (float) value39;
        return new android.graphics.RectF(value40, value41, value42, value43);
    }

    public void setIndicatorBoundsForTab(com.google.android.material.tabs.TabLayout tabLayout, android.view.View view, android.graphics.drawable.Drawable drawable) {
        android.graphics.RectF rectF = com.google.android.material.tabs.TabIndicatorInterpolator.calculateIndicatorWidthForTab(tabLayout, view);
        float value = rectF.left;
        int value2 = (int) value;
        android.graphics.Rect rect = drawable.getBounds();
        int value3 = rect.top;
        float value4 = rectF.right;
        int value5 = (int) value4;
        android.graphics.Rect rect2 = drawable.getBounds();
        int value6 = rect2.bottom;
        drawable.setBounds(value2, value3, value5, value6);
    }

    public void updateIndicatorForOffset(com.google.android.material.tabs.TabLayout tabLayout, android.view.View view, android.view.View view2, float value, android.graphics.drawable.Drawable drawable) {
        android.graphics.RectF rectF = com.google.android.material.tabs.TabIndicatorInterpolator.calculateIndicatorWidthForTab(tabLayout, view);
        android.graphics.RectF rectF2 = com.google.android.material.tabs.TabIndicatorInterpolator.calculateIndicatorWidthForTab(tabLayout, view2);
        float value2 = rectF.left;
        int value3 = (int) value2;
        float value4 = rectF2.left;
        int value5 = (int) value4;
        int value6 = com.google.android.material.animation.AnimationUtils.lerp(value3, value5, value);
        android.graphics.Rect rect = drawable.getBounds();
        int value7 = rect.top;
        float value8 = rectF.right;
        int value9 = (int) value8;
        float value10 = rectF2.right;
        int value11 = (int) value10;
        int value12 = com.google.android.material.animation.AnimationUtils.lerp(value9, value11, value);
        android.graphics.Rect rect2 = drawable.getBounds();
        int value13 = rect2.bottom;
        drawable.setBounds(value6, value7, value12, value13);
    }
}
