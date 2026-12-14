package ch.qos.logback.core.util;

public class FixedDelay implements ch.qos.logback.core.util.DelayStrategy {
    private long nextDelay;
    private final long subsequentDelay;

    public FixedDelay(int value) {
        this((long) value, (long) value);
    }

    public FixedDelay(long value, long value2) {
        this.nextDelay = value;
        this.subsequentDelay = value2;
    }

    public long nextDelay() {
        long value = this.nextDelay;
        long value2 = this.subsequentDelay;
        this.nextDelay = value2;
        return value;
    }
}
