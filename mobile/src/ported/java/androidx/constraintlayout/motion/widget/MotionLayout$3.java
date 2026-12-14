package androidx.constraintlayout.motion.widget;

/** MotionLayout.java */
class MotionLayout$3 implements Runnable {
    final androidx.constraintlayout.motion.widget.MotionLayout this$0;
    final android.view.View val$target;

    public MotionLayout$3(androidx.constraintlayout.motion.widget.MotionLayout motionLayout, android.view.View view) {
        this.this$0 = motionLayout;
        this.val$target = view;
    }

    public void run() {
        android.view.View view = this.val$target;
        view.setNestedScrollingEnabled(true);
    }
}
