package androidx.appcompat.widget;

/** AbsActionBarView.java */
class AbsActionBarView$1 implements Runnable {
    final androidx.appcompat.widget.AbsActionBarView this$0;

    public AbsActionBarView$1(androidx.appcompat.widget.AbsActionBarView absActionBarView) {
        this.this$0 = absActionBarView;
    }

    public void run() {
        androidx.appcompat.widget.AbsActionBarView absActionBarView = this.this$0;
        absActionBarView.showOverflowMenu();
    }
}
