package r8;

/** Logger.java */
public interface c {
    void debug(String text);

    void debug(String text, Object object);

    void error(String text);

    void error(String text, Throwable throwable);

    String getName();

    void info(String text);

    void trace(String text);

    void warn(String text);
}
