package com.google.android.material.sidesheet;

/** SideSheetBehavior.java */
class SideSheetBehavior$StateSettlingTracker {
    private final Runnable continueSettlingRunnable;
    private boolean isContinueSettlingRunnablePosted;
    private int targetState;
    final com.google.android.material.sidesheet.SideSheetBehavior this$0;

    public SideSheetBehavior$StateSettlingTracker(com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior) {
        this.this$0 = sideSheetBehavior;
        com.google.android.material.sidesheet.d item = new com.google.android.material.sidesheet.d(this);
        this.continueSettlingRunnable = item;
    }

    public static void a(com.google.android.material.sidesheet.SideSheetBehavior$StateSettlingTracker stateSettlingTracker) {
        stateSettlingTracker.lambda$new$0();
    }

    private void lambda$new$0() {
        this.isContinueSettlingRunnablePosted = false;
        com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior = this.this$0;
        androidx.customview.widget.ViewDragHelper viewDragHelper = com.google.android.material.sidesheet.SideSheetBehavior.access$700(sideSheetBehavior);
        if (viewDragHelper == null) {
            com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior2 = this.this$0;
            int value = com.google.android.material.sidesheet.SideSheetBehavior.access$000(sideSheetBehavior2);
            if (value != 2) {
                return;
            }
            com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior3 = this.this$0;
            int value2 = this.targetState;
            sideSheetBehavior3.setStateInternal(value2);
            return;
        }
        com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior4 = this.this$0;
        androidx.customview.widget.ViewDragHelper viewDragHelper2 = com.google.android.material.sidesheet.SideSheetBehavior.access$700(sideSheetBehavior4);
        boolean flag = viewDragHelper2.continueSettling(true);
        if (!flag) {
            com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior5 = this.this$0;
            int value3 = com.google.android.material.sidesheet.SideSheetBehavior.access$000(sideSheetBehavior5);
            if (value3 != 2) {
                return;
            }
            com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior6 = this.this$0;
            int value4 = this.targetState;
            sideSheetBehavior6.setStateInternal(value4);
            return;
        }
        int value5 = this.targetState;
        this.continueSettlingToState(value5);
    }

    public void continueSettlingToState(int value) {
        com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior = this.this$0;
        java.lang.ref.WeakReference weakReference = com.google.android.material.sidesheet.SideSheetBehavior.access$100(sideSheetBehavior);
        if (weakReference == null) {
            return;
        }
        com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior2 = this.this$0;
        java.lang.ref.WeakReference weakReference2 = com.google.android.material.sidesheet.SideSheetBehavior.access$100(sideSheetBehavior2);
        Object object = ((java.lang.ref.Reference) weakReference2).get();
        if (object != null) {
            this.targetState = value;
            boolean flag = this.isContinueSettlingRunnablePosted;
            if (flag) {
                return;
            }
            com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior3 = this.this$0;
            java.lang.ref.WeakReference weakReference3 = com.google.android.material.sidesheet.SideSheetBehavior.access$100(sideSheetBehavior3);
            Object object2 = ((java.lang.ref.Reference) weakReference3).get();
            android.view.View view = (android.view.View) object2;
            Runnable runnable = this.continueSettlingRunnable;
            androidx.core.view.ViewCompat.postOnAnimation(view, runnable);
            this.isContinueSettlingRunnablePosted = true;
            return;
        }
    }
}
