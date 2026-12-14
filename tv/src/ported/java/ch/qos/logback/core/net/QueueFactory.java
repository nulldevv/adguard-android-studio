package ch.qos.logback.core.net;

public class QueueFactory {
    public QueueFactory() {}

    public java.util.concurrent.LinkedBlockingDeque newLinkedBlockingDeque(int value) {
        if (value >= 1) {
            return new java.util.concurrent.LinkedBlockingDeque(value);
        }
        return new java.util.concurrent.LinkedBlockingDeque(1);
    }
}
