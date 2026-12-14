package ch.qos.logback.core.net;

class SocketConnectorBase$FixedDelay implements ch.qos.logback.core.net.SocketConnectorBase$DelayStrategy {
    private int nextDelay;
    private final int retryDelay;

    public SocketConnectorBase$FixedDelay(int value, int value2) {
        this.nextDelay = value;
        this.retryDelay = value2;
    }

    public int nextDelay() {
        int value = this.nextDelay;
        int value2 = this.retryDelay;
        this.nextDelay = value2;
        return value;
    }
}
