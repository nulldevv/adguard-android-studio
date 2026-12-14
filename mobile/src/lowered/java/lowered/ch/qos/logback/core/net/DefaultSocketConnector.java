package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.DefaultSocketConnector */
public final class DefaultSocketConnector {
    /** Ljava/net/InetAddress; */
    public Object address;
    /** Lch/qos/logback/core/util/DelayStrategy; */
    public Object delayStrategy;
    /** Lch/qos/logback/core/net/SocketConnector$ExceptionHandler; */
    public Object exceptionHandler;
    public int port;
    /** Ljavax/net/SocketFactory; */
    public Object socketFactory;

    /** <init>(Ljava/net/InetAddress;IJJ)V */
    public static void initialize(Object self, Object arg1, int arg2, long arg3, long arg4) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.util.FixedDelay.$allocate();
        ((api.ch.qos.logback.core.util.FixedDelay) o0).$init(arg3, arg4);
        ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/net/InetAddress;ILch/qos/logback/core/util/DelayStrategy;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).address = arg1;
        ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).port = arg2;
        ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).delayStrategy = arg3;
        return;
    }

    /** createSocket()Ljava/net/Socket; */
    public static Object createSocket(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).socketFactory;
                        o1 = ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).address;
                        i2 = ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).port;
                        o0 = ((api.javax.net.SocketFactory) o0).createSocket(o1, i2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).exceptionHandler;
                    ((api.ch.qos.logback.core.net.SocketConnector$ExceptionHandler) o1).connectionFailed(self, o0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** useDefaultsForMissingFields()V */
    public static void useDefaultsForMissingFields(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).exceptionHandler;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.net.DefaultSocketConnector$ConsoleExceptionHandler.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.ch.qos.logback.core.net.DefaultSocketConnector$ConsoleExceptionHandler) o0).$init(o1);
                    ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).exceptionHandler = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).socketFactory;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.javax.net.SocketFactory.getDefault();
                    ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).socketFactory = o0;
                case 4:
                    return;
            }
        }
    }

    /** call()Ljava/lang/Object; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).call();
        return o0;
    }

    /** call()Ljava/net/Socket; */
    public static Object call$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).useDefaultsForMissingFields();
                case 1:
                    o0 = ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).createSocket();
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o1 = api.java.lang.Thread.currentThread();
                    i1 = ((api.java.lang.Thread) o1).isInterrupted();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).delayStrategy;
                    l0 = ((api.ch.qos.logback.core.util.DelayStrategy) o0).nextDelay();
                    api.java.lang.Thread.sleep(l0);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** setExceptionHandler(Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;)V */
    public static void setExceptionHandler(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).exceptionHandler = arg1;
        return;
    }

    /** setSocketFactory(Ljavax/net/SocketFactory;)V */
    public static void setSocketFactory(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.DefaultSocketConnector) self).socketFactory = arg1;
        return;
    }
}
