package androidx.core.provider;

/** SelfDestructiveThread.java */
class SelfDestructiveThread$2$1 implements Runnable {
    final androidx.core.provider.SelfDestructiveThread$2 this$1;
    final Object val$result;

    public SelfDestructiveThread$2$1(androidx.core.provider.SelfDestructiveThread$2 item, Object object) {
        this.this$1 = item;
        this.val$result = object;
    }

    public void run() {
        androidx.core.provider.SelfDestructiveThread$2 item = this.this$1;
        androidx.core.provider.SelfDestructiveThread$ReplyCallback replyCallback = item.val$reply;
        Object object = this.val$result;
        replyCallback.onReply(object);
    }
}
