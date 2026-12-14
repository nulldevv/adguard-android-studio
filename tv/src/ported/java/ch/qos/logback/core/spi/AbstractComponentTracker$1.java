package ch.qos.logback.core.spi;

class AbstractComponentTracker$1 implements ch.qos.logback.core.spi.AbstractComponentTracker$RemovalPredicator {
    final ch.qos.logback.core.spi.AbstractComponentTracker this$0;

    public AbstractComponentTracker$1(ch.qos.logback.core.spi.AbstractComponentTracker abstractComponentTracker) {
        this.this$0 = abstractComponentTracker;
    }

    public boolean isSlatedForRemoval(ch.qos.logback.core.spi.AbstractComponentTracker$Entry entry, long value) {
        ch.qos.logback.core.spi.AbstractComponentTracker abstractComponentTracker = this.this$0;
        java.util.LinkedHashMap linkedHashMap = abstractComponentTracker.liveMap;
        int value2 = ((java.util.AbstractMap) linkedHashMap).size();
        ch.qos.logback.core.spi.AbstractComponentTracker abstractComponentTracker2 = this.this$0;
        int value3 = abstractComponentTracker2.maxComponents;
        if (value2 <= value3) {
            return false;
        }
        return true;
    }
}
