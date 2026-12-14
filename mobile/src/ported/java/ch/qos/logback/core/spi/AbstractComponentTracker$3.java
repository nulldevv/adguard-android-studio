package ch.qos.logback.core.spi;

class AbstractComponentTracker$3 implements ch.qos.logback.core.spi.AbstractComponentTracker$RemovalPredicator {
    final ch.qos.logback.core.spi.AbstractComponentTracker this$0;

    public AbstractComponentTracker$3(ch.qos.logback.core.spi.AbstractComponentTracker abstractComponentTracker) {
        this.this$0 = abstractComponentTracker;
    }

    public boolean isSlatedForRemoval(ch.qos.logback.core.spi.AbstractComponentTracker$Entry entry, long value) {
        ch.qos.logback.core.spi.AbstractComponentTracker abstractComponentTracker = this.this$0;
        return ch.qos.logback.core.spi.AbstractComponentTracker.access$100(abstractComponentTracker, entry, value);
    }
}
