package ch.qos.logback.core.util;

public interface InvocationGate {
    public static final long TIME_UNAVAILABLE = -1L;

    boolean isTooSoon(long value);
}
