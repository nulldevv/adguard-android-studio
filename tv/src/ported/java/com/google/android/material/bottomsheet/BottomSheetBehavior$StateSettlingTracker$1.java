package com.google.android.material.bottomsheet;

/** BottomSheetBehavior.java */
class BottomSheetBehavior$StateSettlingTracker$1 implements Runnable {
    final com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker this$1;

    public BottomSheetBehavior$StateSettlingTracker$1(com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker stateSettlingTracker) {
        this.this$1 = stateSettlingTracker;
    }

    public void run() {
        com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker stateSettlingTracker = this.this$1;
        com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker.access$1702(stateSettlingTracker, false);
        com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker stateSettlingTracker2 = this.this$1;
        com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior = stateSettlingTracker2.this$0;
        androidx.customview.widget.ViewDragHelper viewDragHelper = bottomSheetBehavior.viewDragHelper;
        if (viewDragHelper == null) {
            com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker stateSettlingTracker3 = this.this$1;
            com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior2 = stateSettlingTracker3.this$0;
            int value = bottomSheetBehavior2.state;
            if (value != 2) {
                return;
            }
            int value2 = com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker.access$1800(stateSettlingTracker3);
            bottomSheetBehavior2.setStateInternal(value2);
            return;
        }
        boolean flag = viewDragHelper.continueSettling(true);
        if (!flag) {
            com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker stateSettlingTracker4 = this.this$1;
            com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior3 = stateSettlingTracker4.this$0;
            int value3 = bottomSheetBehavior3.state;
            if (value3 != 2) {
                return;
            }
            int value4 = com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker.access$1800(stateSettlingTracker4);
            bottomSheetBehavior3.setStateInternal(value4);
            return;
        }
        com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker stateSettlingTracker5 = this.this$1;
        int value5 = com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker.access$1800(stateSettlingTracker5);
        stateSettlingTracker5.continueSettlingToState(value5);
    }
}
