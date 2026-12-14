package androidx.appcompat.widget;

/** ForwardingListener.java */
class ForwardingListener$DisallowIntercept implements Runnable {
    final androidx.appcompat.widget.ForwardingListener this$0;

    public ForwardingListener$DisallowIntercept(androidx.appcompat.widget.ForwardingListener forwardingListener) {
        this.this$0 = forwardingListener;
    }

    public void run() {
        androidx.appcompat.widget.ForwardingListener forwardingListener = this.this$0;
        android.view.View view = forwardingListener.mSrc;
        android.view.ViewParent viewParent = view.getParent();
        if (viewParent == null) {
            return;
        }
        viewParent.requestDisallowInterceptTouchEvent(true);
    }
}
