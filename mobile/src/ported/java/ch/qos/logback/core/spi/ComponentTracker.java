package ch.qos.logback.core.spi;

public interface ComponentTracker {
    public static final int DEFAULT_MAX_COMPONENTS = 0x7fffffff;
    public static final long DEFAULT_TIMEOUT = 1800000L;

    java.util.Collection allComponents();

    java.util.Set allKeys();

    void endOfLife(String text);

    Object find(String text);

    int getComponentCount();

    Object getOrCreate(String text, long value);

    void removeStaleComponents(long value);
}
