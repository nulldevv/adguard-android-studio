package ch.qos.logback.classic.spi;

public interface IThrowableProxy {
    ch.qos.logback.classic.spi.IThrowableProxy getCause();

    String getClassName();

    int getCommonFrames();

    String getMessage();

    ch.qos.logback.classic.spi.StackTraceElementProxy[] getStackTraceElementProxyArray();

    ch.qos.logback.classic.spi.IThrowableProxy[] getSuppressed();
}
