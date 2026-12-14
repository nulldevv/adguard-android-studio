package ch.qos.logback.core.status;

public interface Status {
    public static final int ERROR = 2;
    public static final int INFO = 0;
    public static final int WARN = 1;

    void add(ch.qos.logback.core.status.Status status);

    Long getDate();

    int getEffectiveLevel();

    int getLevel();

    String getMessage();

    Object getOrigin();

    Throwable getThrowable();

    boolean hasChildren();

    java.util.Iterator iterator();

    boolean remove(ch.qos.logback.core.status.Status status);
}
