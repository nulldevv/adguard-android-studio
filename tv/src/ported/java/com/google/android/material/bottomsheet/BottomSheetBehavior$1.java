package com.google.android.material.bottomsheet;

/** BottomSheetBehavior.java */
class BottomSheetBehavior$1 implements Runnable {
    final com.google.android.material.bottomsheet.BottomSheetBehavior this$0;
    final android.view.View val$child;
    final int val$finalState;

    public BottomSheetBehavior$1(com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior, android.view.View view, int value) {
        this.this$0 = bottomSheetBehavior;
        this.val$child = view;
        this.val$finalState = value;
    }

    public void run() {
        com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior = this.this$0;
        android.view.View view = this.val$child;
        int value = this.val$finalState;
        com.google.android.material.bottomsheet.BottomSheetBehavior.access$100(bottomSheetBehavior, view, value, false);
    }
}
