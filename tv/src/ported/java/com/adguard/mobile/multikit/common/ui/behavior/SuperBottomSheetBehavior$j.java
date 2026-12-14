package com.adguard.mobile.multikit.common.ui.behavior;

/** View.kt */
public final class SuperBottomSheetBehavior$j implements android.view.View.OnLayoutChangeListener {
    public final com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior a;

    public SuperBottomSheetBehavior$j(com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior) {
        this.a = superBottomSheetBehavior;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior = this.a;
        ((com.google.android.material.bottomsheet.BottomSheetBehavior) superBottomSheetBehavior).setState(3);
    }
}
