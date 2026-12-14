package com.google.android.material.appbar;

/** AppBarLayout.java */
public class AppBarLayout$CompressChildScrollEffect extends com.google.android.material.appbar.AppBarLayout$ChildScrollEffect {
    private static final float COMPRESS_DISTANCE_FACTOR = 0.3f;
    private final android.graphics.Rect ghostRect;
    private final android.graphics.Rect relativeRect;

    public AppBarLayout$CompressChildScrollEffect() {
        super();
        android.graphics.Rect rect = new android.graphics.Rect();
        this.relativeRect = rect;
        android.graphics.Rect rect2 = new android.graphics.Rect();
        this.ghostRect = rect2;
    }

    private static void updateRelativeRect(android.graphics.Rect rect, com.google.android.material.appbar.AppBarLayout appBarLayout, android.view.View view) {
        view.getDrawingRect(rect);
        ((android.view.ViewGroup) appBarLayout).offsetDescendantRectToMyCoords(view, rect);
        int value = appBarLayout.getTopInset();
        int value2 = -value;
        rect.offset(0, value2);
    }

    public void onOffsetChanged(com.google.android.material.appbar.AppBarLayout appBarLayout, android.view.View view, float value) {
        android.graphics.Rect rect = this.relativeRect;
        com.google.android.material.appbar.AppBarLayout$CompressChildScrollEffect.updateRelativeRect(rect, appBarLayout, view);
        android.graphics.Rect rect2 = this.relativeRect;
        int value2 = rect2.top;
        float value3 = (float) value2;
        float value4 = Math.abs(value);
        float value5 = (value3 - value4);
        int value6 = (value5 == 0.0f ? 0 : value5 < 0.0f ? -1 : 1);
        if (value6 > 0) {
            androidx.core.view.ViewCompat.setClipBounds(view, (android.graphics.Rect) null);
            view.setTranslationY(0.0f);
            return;
        }
        android.graphics.Rect rect3 = this.relativeRect;
        int value7 = rect3.height();
        float value8 = (float) value7;
        float value9 = (value5 / value8);
        float value10 = Math.abs(value9);
        float value11 = androidx.core.math.MathUtils.clamp(value10, 0.0f, 1.0f);
        float value12 = -value5;
        float value13 = (1.0f - value11);
        float value14 = (value13 * value13);
        float value15 = (1.0f - value14);
        android.graphics.Rect rect4 = this.relativeRect;
        int value16 = rect4.height();
        float value17 = (float) value16;
        float value18 = (value17 * 0.30000001192092896f);
        float value19 = (value18 * value15);
        float value20 = (value12 - value19);
        view.setTranslationY(value20);
        android.graphics.Rect rect5 = this.ghostRect;
        view.getDrawingRect(rect5);
        android.graphics.Rect rect6 = this.ghostRect;
        float value21 = -value20;
        int value22 = (int) value21;
        rect6.offset(0, value22);
        android.graphics.Rect rect7 = this.ghostRect;
        androidx.core.view.ViewCompat.setClipBounds(view, rect7);
    }
}
