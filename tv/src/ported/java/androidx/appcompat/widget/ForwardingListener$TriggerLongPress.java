package androidx.appcompat.widget;

/** ForwardingListener.java */
class ForwardingListener$TriggerLongPress implements Runnable {
    final androidx.appcompat.widget.ForwardingListener this$0;

    public ForwardingListener$TriggerLongPress(androidx.appcompat.widget.ForwardingListener forwardingListener) {
        this.this$0 = forwardingListener;
    }

    public void run() {
        androidx.appcompat.widget.ForwardingListener forwardingListener = this.this$0;
        forwardingListener.onLongPress();
    }
}
