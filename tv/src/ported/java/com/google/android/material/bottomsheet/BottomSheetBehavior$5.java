package com.google.android.material.bottomsheet;

/** BottomSheetBehavior.java */
class BottomSheetBehavior$5 implements androidx.core.view.accessibility.AccessibilityViewCommand {
    final com.google.android.material.bottomsheet.BottomSheetBehavior this$0;
    final int val$state;

    public BottomSheetBehavior$5(com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior, int value) {
        this.this$0 = bottomSheetBehavior;
        this.val$state = value;
    }

    public boolean perform(android.view.View view, androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments commandArguments) {
        com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior = this.this$0;
        int value = this.val$state;
        bottomSheetBehavior.setState(value);
        return true;
    }
}
