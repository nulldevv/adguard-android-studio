package androidx.constraintlayout.motion.widget;

/** MotionLayout.java */
class MotionLayout$4 implements Runnable {
    final androidx.constraintlayout.motion.widget.MotionLayout this$0;

    public MotionLayout$4(androidx.constraintlayout.motion.widget.MotionLayout motionLayout) {
        this.this$0 = motionLayout;
    }

    public void run() {
        androidx.constraintlayout.motion.widget.MotionLayout motionLayout = this.this$0;
        androidx.constraintlayout.motion.widget.MotionLayout$StateCache stateCache = androidx.constraintlayout.motion.widget.MotionLayout.access$000(motionLayout);
        stateCache.apply();
    }
}
