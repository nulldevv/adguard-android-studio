package ch.qos.logback.core.net.server;

class ConcurrentServerRunner$ClientWrapper implements Client {
    private final Client delegate;
    final ConcurrentServerRunner this$0;

    public ConcurrentServerRunner$ClientWrapper(ConcurrentServerRunner this$0, Client delegate) {
        this.this$0 = this$0;
        this.delegate = delegate;
    }

    public void close() {
        this.delegate.close();
    }

    public void run() {
        ConcurrentServerRunner.access$000(this.this$0, this.delegate);

        try {
            this.delegate.run();
        } finally {
            ConcurrentServerRunner.access$100(this.this$0, this.delegate);
        }
    }
}
