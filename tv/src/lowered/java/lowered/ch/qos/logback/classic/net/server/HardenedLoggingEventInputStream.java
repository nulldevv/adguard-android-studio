package lowered.ch.qos.logback.classic.net.server;

/** ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream */
public final class HardenedLoggingEventInputStream {
    public static final String ARRAY_PREFIX = "[L";

    /** <init>(Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream.getWhilelist();
        ((api.ch.qos.logback.core.net.HardenedObjectInputStream) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/io/InputStream;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream) self).$init(arg1);
        ((api.ch.qos.logback.core.net.HardenedObjectInputStream) self).$parent$addToWhitelist(arg2);
        return;
    }

    /** getWhilelist()Ljava/util/List; */
    public static Object getWhilelist() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o1 = api.ch.qos.logback.classic.spi.LoggingEventVO.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.spi.LoggerContextVO.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.spi.LoggerRemoteView.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.spi.ThrowableProxyVO.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.t8.BasicMarker.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.Level.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.Logger.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.java.lang.StackTraceElement.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.java.lang.StackTraceElement[].class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.spi.ThrowableProxy.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.spi.ThrowableProxy[].class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.spi.IThrowableProxy.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.spi.IThrowableProxy[].class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.spi.StackTraceElementProxy.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.spi.StackTraceElementProxy[].class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        o1 = api.ch.qos.logback.classic.spi.ClassPackagingData.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.util.List) o0).add(o1);
        return o0;
    }
}
