package ch.qos.logback.core.status;

public interface StatusManager {
    void add(ch.qos.logback.core.status.Status status);

    boolean add(ch.qos.logback.core.status.StatusListener statusListener);

    boolean addUniquely(ch.qos.logback.core.status.StatusListener statusListener, Object object);

    void clear();

    java.util.List getCopyOfStatusList();

    java.util.List getCopyOfStatusListenerList();

    int getCount();

    void remove(ch.qos.logback.core.status.StatusListener statusListener);
}
