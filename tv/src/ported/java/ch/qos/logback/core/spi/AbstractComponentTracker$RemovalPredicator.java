package ch.qos.logback.core.spi;

interface AbstractComponentTracker$RemovalPredicator {
    boolean isSlatedForRemoval(ch.qos.logback.core.spi.AbstractComponentTracker$Entry entry, long value);
}
