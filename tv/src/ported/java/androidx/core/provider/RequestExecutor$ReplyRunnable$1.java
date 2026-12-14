package androidx.core.provider;

/** RequestExecutor.java */
class RequestExecutor$ReplyRunnable$1 implements Runnable {
    final androidx.core.provider.RequestExecutor$ReplyRunnable this$0;
    final androidx.core.util.Consumer val$consumer;
    final Object val$result;

    public RequestExecutor$ReplyRunnable$1(androidx.core.provider.RequestExecutor$ReplyRunnable replyRunnable, androidx.core.util.Consumer consumer, Object object) {
        this.this$0 = replyRunnable;
        this.val$consumer = consumer;
        this.val$result = object;
    }

    public void run() {
        androidx.core.util.Consumer consumer = this.val$consumer;
        Object object = this.val$result;
        consumer.accept(object);
    }
}
