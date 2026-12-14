package com.adguard.mobile.multikit.common.ui.view.collapsing;

/** View.kt */
public final class CollapsingView$e implements android.view.View.OnLayoutChangeListener {
    public CollapsingView$e() {}

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
        int value9 = view.getMeasuredHeight();
        view.setMinimumHeight(value9);
    }
}
