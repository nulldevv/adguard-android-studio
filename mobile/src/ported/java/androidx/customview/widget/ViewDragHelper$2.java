package androidx.customview.widget;

/** ViewDragHelper.java */
class ViewDragHelper$2 implements Runnable {
    final androidx.customview.widget.ViewDragHelper this$0;

    public ViewDragHelper$2(androidx.customview.widget.ViewDragHelper viewDragHelper) {
        this.this$0 = viewDragHelper;
    }

    public void run() {
        androidx.customview.widget.ViewDragHelper viewDragHelper = this.this$0;
        viewDragHelper.setDragState(0);
    }
}
