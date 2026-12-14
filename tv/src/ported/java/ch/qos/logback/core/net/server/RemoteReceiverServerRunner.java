package ch.qos.logback.core.net.server;

class RemoteReceiverServerRunner extends ch.qos.logback.core.net.server.ConcurrentServerRunner {
    private final int clientQueueSize;

    public RemoteReceiverServerRunner(ch.qos.logback.core.net.server.ServerListener serverListener, java.util.concurrent.Executor executor, int value) {
        super(serverListener, executor);
        this.clientQueueSize = value;
    }

    public boolean configureClient(ch.qos.logback.core.net.server.Client client) {
        ch.qos.logback.core.net.server.RemoteReceiverClient remoteReceiverClient = (ch.qos.logback.core.net.server.RemoteReceiverClient) client;
        return this.configureClient(remoteReceiverClient);
    }

    public boolean configureClient(ch.qos.logback.core.net.server.RemoteReceiverClient remoteReceiverClient) {
        ch.qos.logback.core.Context context = this.getContext();
        ((ch.qos.logback.core.spi.ContextAware) remoteReceiverClient).setContext(context);
        int value = this.clientQueueSize;
        java.util.concurrent.ArrayBlockingQueue arrayBlockingQueue = new java.util.concurrent.ArrayBlockingQueue(value);
        remoteReceiverClient.setQueue((java.util.concurrent.BlockingQueue) arrayBlockingQueue);
        return true;
    }
}
