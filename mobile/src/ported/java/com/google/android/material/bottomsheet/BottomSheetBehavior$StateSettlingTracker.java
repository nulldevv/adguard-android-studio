package com.google.android.material.bottomsheet;

/** BottomSheetBehavior.java */
class BottomSheetBehavior$StateSettlingTracker {
    private final Runnable continueSettlingRunnable;
    private boolean isContinueSettlingRunnablePosted;
    private int targetState;
    final com.google.android.material.bottomsheet.BottomSheetBehavior this$0;

    private BottomSheetBehavior$StateSettlingTracker(com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior) {
        this.this$0 = bottomSheetBehavior;
        com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker$1 item = new com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker$1(this);
        this.continueSettlingRunnable = item;
    }

    public BottomSheetBehavior$StateSettlingTracker(com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior, com.google.android.material.bottomsheet.BottomSheetBehavior$1 item) {
        this(bottomSheetBehavior);
    }

    public static boolean access$1702(com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker stateSettlingTracker, boolean flag) {
        stateSettlingTracker.isContinueSettlingRunnablePosted = flag;
        return flag;
    }

    public static int access$1800(com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker stateSettlingTracker) {
        return stateSettlingTracker.targetState;
    }

    public void continueSettlingToState(int value) {
        com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior = this.this$0;
        java.lang.ref.WeakReference weakReference = bottomSheetBehavior.viewRef;
        if (weakReference == null) {
            return;
        }
        Object object = ((java.lang.ref.Reference) weakReference).get();
        if (object != null) {
            this.targetState = value;
            boolean flag = this.isContinueSettlingRunnablePosted;
            if (flag) {
                return;
            }
            com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior2 = this.this$0;
            java.lang.ref.WeakReference weakReference2 = bottomSheetBehavior2.viewRef;
            Object object2 = ((java.lang.ref.Reference) weakReference2).get();
            android.view.View view = (android.view.View) object2;
            Runnable runnable = this.continueSettlingRunnable;
            androidx.core.view.ViewCompat.postOnAnimation(view, runnable);
            this.isContinueSettlingRunnablePosted = true;
            return;
        }
    }
}
