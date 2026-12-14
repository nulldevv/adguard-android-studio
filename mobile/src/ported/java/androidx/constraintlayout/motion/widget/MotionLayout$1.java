package androidx.constraintlayout.motion.widget;

/** MotionLayout.java */
class MotionLayout$1 implements Runnable {
    final androidx.constraintlayout.motion.widget.MotionLayout this$0;

    public MotionLayout$1(androidx.constraintlayout.motion.widget.MotionLayout motionLayout) {
        this.this$0 = motionLayout;
    }

    public void run() {
        androidx.constraintlayout.motion.widget.MotionLayout motionLayout = this.this$0;
        androidx.constraintlayout.motion.widget.MotionLayout$StateCache stateCache = androidx.constraintlayout.motion.widget.MotionLayout.access$000(motionLayout);
        stateCache.apply();
    }
}
