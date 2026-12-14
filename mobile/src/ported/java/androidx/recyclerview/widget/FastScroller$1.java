package androidx.recyclerview.widget;

/** FastScroller.java */
class FastScroller$1 implements Runnable {
    final androidx.recyclerview.widget.FastScroller this$0;

    public FastScroller$1(androidx.recyclerview.widget.FastScroller fastScroller) {
        this.this$0 = fastScroller;
    }

    public void run() {
        androidx.recyclerview.widget.FastScroller fastScroller = this.this$0;
        fastScroller.hide(500);
    }
}
