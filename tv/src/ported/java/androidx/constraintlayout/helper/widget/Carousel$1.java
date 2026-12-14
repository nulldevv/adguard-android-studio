package androidx.constraintlayout.helper.widget;

/** Carousel.java */
class Carousel$1 implements Runnable {
    final androidx.constraintlayout.helper.widget.Carousel this$0;

    public Carousel$1(androidx.constraintlayout.helper.widget.Carousel carousel) {
        this.this$0 = carousel;
    }

    public void run() {
        androidx.constraintlayout.helper.widget.Carousel carousel = this.this$0;
        androidx.constraintlayout.motion.widget.MotionLayout motionLayout = androidx.constraintlayout.helper.widget.Carousel.access$000(carousel);
        motionLayout.setProgress(0.0f);
        androidx.constraintlayout.helper.widget.Carousel carousel2 = this.this$0;
        androidx.constraintlayout.helper.widget.Carousel.access$100(carousel2);
        androidx.constraintlayout.helper.widget.Carousel carousel3 = this.this$0;
        androidx.constraintlayout.helper.widget.Carousel$Adapter adapter = androidx.constraintlayout.helper.widget.Carousel.access$300(carousel3);
        androidx.constraintlayout.helper.widget.Carousel carousel4 = this.this$0;
        int value = androidx.constraintlayout.helper.widget.Carousel.access$200(carousel4);
        adapter.onNewItem(value);
        androidx.constraintlayout.helper.widget.Carousel carousel5 = this.this$0;
        androidx.constraintlayout.motion.widget.MotionLayout motionLayout2 = androidx.constraintlayout.helper.widget.Carousel.access$000(carousel5);
        float value2 = motionLayout2.getVelocity();
        androidx.constraintlayout.helper.widget.Carousel carousel6 = this.this$0;
        int value3 = androidx.constraintlayout.helper.widget.Carousel.access$400(carousel6);
        if (value3 != 2) {
            return;
        }
        androidx.constraintlayout.helper.widget.Carousel carousel7 = this.this$0;
        float value4 = androidx.constraintlayout.helper.widget.Carousel.access$500(carousel7);
        int value5 = (value2 == value4 ? 0 : value2 > value4 ? 1 : -1);
        if (value5 <= 0) {
            return;
        }
        androidx.constraintlayout.helper.widget.Carousel carousel8 = this.this$0;
        int value6 = androidx.constraintlayout.helper.widget.Carousel.access$200(carousel8);
        androidx.constraintlayout.helper.widget.Carousel carousel9 = this.this$0;
        androidx.constraintlayout.helper.widget.Carousel$Adapter adapter2 = androidx.constraintlayout.helper.widget.Carousel.access$300(carousel9);
        int value7 = adapter2.count();
        int value8 = (value7 + -1);
        if (value6 >= value8) {
            return;
        }
        androidx.constraintlayout.helper.widget.Carousel carousel10 = this.this$0;
        float value9 = androidx.constraintlayout.helper.widget.Carousel.access$600(carousel10);
        float value10 = (value2 * value9);
        androidx.constraintlayout.helper.widget.Carousel carousel11 = this.this$0;
        int value11 = androidx.constraintlayout.helper.widget.Carousel.access$200(carousel11);
        if (value11 != 0) {
            androidx.constraintlayout.helper.widget.Carousel carousel12 = this.this$0;
            int value12 = androidx.constraintlayout.helper.widget.Carousel.access$200(carousel12);
            androidx.constraintlayout.helper.widget.Carousel carousel13 = this.this$0;
            androidx.constraintlayout.helper.widget.Carousel$Adapter adapter3 = androidx.constraintlayout.helper.widget.Carousel.access$300(carousel13);
            int value13 = adapter3.count();
            int value14 = (value13 + -1);
            if (value12 != value14) {
                androidx.constraintlayout.helper.widget.Carousel carousel14 = this.this$0;
                androidx.constraintlayout.motion.widget.MotionLayout motionLayout3 = androidx.constraintlayout.helper.widget.Carousel.access$000(carousel14);
                androidx.constraintlayout.helper.widget.Carousel$1$1 item = new androidx.constraintlayout.helper.widget.Carousel$1$1(this, value10);
                ((android.view.View) motionLayout3).post((Runnable) item);
                return;
            }
            androidx.constraintlayout.helper.widget.Carousel carousel15 = this.this$0;
            int value15 = androidx.constraintlayout.helper.widget.Carousel.access$700(carousel15);
            androidx.constraintlayout.helper.widget.Carousel carousel16 = this.this$0;
            int value16 = androidx.constraintlayout.helper.widget.Carousel.access$200(carousel16);
            if (value15 >= value16) {
                androidx.constraintlayout.helper.widget.Carousel carousel17 = this.this$0;
                androidx.constraintlayout.motion.widget.MotionLayout motionLayout4 = androidx.constraintlayout.helper.widget.Carousel.access$000(carousel17);
                androidx.constraintlayout.helper.widget.Carousel$1$1 item2 = new androidx.constraintlayout.helper.widget.Carousel$1$1(this, value10);
                ((android.view.View) motionLayout4).post((Runnable) item2);
                return;
            }
            return;
        }
        androidx.constraintlayout.helper.widget.Carousel carousel18 = this.this$0;
        int value17 = androidx.constraintlayout.helper.widget.Carousel.access$700(carousel18);
        androidx.constraintlayout.helper.widget.Carousel carousel19 = this.this$0;
        int value18 = androidx.constraintlayout.helper.widget.Carousel.access$200(carousel19);
        if (value17 <= value18) {
            androidx.constraintlayout.helper.widget.Carousel carousel20 = this.this$0;
            int value19 = androidx.constraintlayout.helper.widget.Carousel.access$200(carousel20);
            androidx.constraintlayout.helper.widget.Carousel carousel21 = this.this$0;
            androidx.constraintlayout.helper.widget.Carousel$Adapter adapter4 = androidx.constraintlayout.helper.widget.Carousel.access$300(carousel21);
            int value20 = adapter4.count();
            int value21 = (value20 + -1);
            if (value19 != value21) {
                androidx.constraintlayout.helper.widget.Carousel carousel22 = this.this$0;
                androidx.constraintlayout.motion.widget.MotionLayout motionLayout5 = androidx.constraintlayout.helper.widget.Carousel.access$000(carousel22);
                androidx.constraintlayout.helper.widget.Carousel$1$1 item3 = new androidx.constraintlayout.helper.widget.Carousel$1$1(this, value10);
                ((android.view.View) motionLayout5).post((Runnable) item3);
                return;
            }
            androidx.constraintlayout.helper.widget.Carousel carousel23 = this.this$0;
            int value22 = androidx.constraintlayout.helper.widget.Carousel.access$700(carousel23);
            androidx.constraintlayout.helper.widget.Carousel carousel24 = this.this$0;
            int value23 = androidx.constraintlayout.helper.widget.Carousel.access$200(carousel24);
            if (value22 >= value23) {
                androidx.constraintlayout.helper.widget.Carousel carousel25 = this.this$0;
                androidx.constraintlayout.motion.widget.MotionLayout motionLayout6 = androidx.constraintlayout.helper.widget.Carousel.access$000(carousel25);
                androidx.constraintlayout.helper.widget.Carousel$1$1 item4 = new androidx.constraintlayout.helper.widget.Carousel$1$1(this, value10);
                ((android.view.View) motionLayout6).post((Runnable) item4);
                return;
            }
            return;
        }
    }
}
