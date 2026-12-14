package androidx.constraintlayout.helper.widget;

/** Carousel.java */
class Carousel$1$1 implements Runnable {
    final androidx.constraintlayout.helper.widget.Carousel$1 this$1;
    final float val$v;

    public Carousel$1$1(androidx.constraintlayout.helper.widget.Carousel$1 item, float value) {
        this.this$1 = item;
        this.val$v = value;
    }

    public void run() {
        androidx.constraintlayout.helper.widget.Carousel$1 item = this.this$1;
        androidx.constraintlayout.helper.widget.Carousel carousel = item.this$0;
        androidx.constraintlayout.motion.widget.MotionLayout motionLayout = androidx.constraintlayout.helper.widget.Carousel.access$000(carousel);
        float value = this.val$v;
        motionLayout.touchAnimateTo(5, 1.0f, value);
    }
}
