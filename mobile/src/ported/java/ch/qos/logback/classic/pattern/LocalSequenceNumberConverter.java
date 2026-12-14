package ch.qos.logback.classic.pattern;

public class LocalSequenceNumberConverter extends ch.qos.logback.classic.pattern.ClassicConverter {
    java.util.concurrent.atomic.AtomicLong sequenceNumber;

    public LocalSequenceNumberConverter() {
        super();
        long value = System.currentTimeMillis();
        java.util.concurrent.atomic.AtomicLong atomicLong = new java.util.concurrent.atomic.AtomicLong(value);
        this.sequenceNumber = atomicLong;
    }

    public String convert(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        java.util.concurrent.atomic.AtomicLong atomicLong = this.sequenceNumber;
        long value = atomicLong.getAndIncrement();
        return Long.toString(value);
    }

    public String convert(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.convert(iLoggingEvent);
    }
}
