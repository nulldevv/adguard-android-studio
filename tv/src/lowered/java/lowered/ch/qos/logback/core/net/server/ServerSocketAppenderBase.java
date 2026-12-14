package lowered.ch.qos.logback.core.net.server;

/** ch.qos.logback.core.net.server.ServerSocketAppenderBase */
public abstract class ServerSocketAppenderBase {
    public static final int DEFAULT_BACKLOG = 50;
    public static final int DEFAULT_CLIENT_QUEUE_SIZE = 100;
    public String address;
    public int backlog;
    public int clientQueueSize;
    public int port;
    /** Lch/qos/logback/core/net/server/ServerRunner; */
    public Object runner;

    /** getPST()Lch/qos/logback/core/spi/PreSerializationTransformer; */
    public abstract Object getPST();

    /** postProcessEvent(Ljava/lang/Object;)V */
    public abstract void postProcessEvent(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.ch.qos.logback.core.AppenderBase) self).$init();
        i0 = 4560;
        ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).port = i0;
        i0 = 50;
        ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).backlog = i0;
        i0 = 100;
        ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).clientQueueSize = i0;
        return;
    }

    /** append(Ljava/lang/Object;)V */
    public static void append(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).postProcessEvent(arg1);
                    o0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).getPST();
                    arg1 = ((api.ch.qos.logback.core.spi.PreSerializationTransformer) o0).transform(arg1);
                    o0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).runner;
                    o1 = api.ch.qos.logback.core.net.server.ServerSocketAppenderBase$1.$allocate();
                    ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase$1) o1).$init(self, arg1);
                    ((api.ch.qos.logback.core.net.server.ServerRunner) o0).accept(o1);
                    return;
            }
        }
    }

    /** createServerListener(Ljava/net/ServerSocket;)Lch/qos/logback/core/net/server/ServerListener; */
    public static Object createServerListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.net.server.RemoteReceiverServerListener.$allocate();
        ((api.ch.qos.logback.core.net.server.RemoteReceiverServerListener) o0).$init(arg1);
        return o0;
    }

    /** createServerRunner(Lch/qos/logback/core/net/server/ServerListener;Ljava/util/concurrent/Executor;)Lch/qos/logback/core/net/server/ServerRunner; */
    public static Object createServerRunner(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.ch.qos.logback.core.net.server.RemoteReceiverServerRunner.$allocate();
        i1 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).getClientQueueSize();
        ((api.ch.qos.logback.core.net.server.RemoteReceiverServerRunner) o0).$init(arg1, arg2, i1);
        return o0;
    }

    /** getAddress()Ljava/lang/String; */
    public static Object getAddress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).address;
        return o0;
    }

    /** getBacklog()Ljava/lang/Integer; */
    public static Object getBacklog(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).backlog;
        o0 = api.java.lang.Integer.valueOf(i0);
        return o0;
    }

    /** getClientQueueSize()I */
    public static int getClientQueueSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).clientQueueSize;
        return i0;
    }

    /** getInetAddress()Ljava/net/InetAddress; */
    public static Object getInetAddress(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).getAddress();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).getAddress();
                    o0 = api.java.net.InetAddress.getByName(o0);
                    return o0;
            }
        }
    }

    /** getPort()I */
    public static int getPort(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).port;
        return i0;
    }

    /** getServerSocketFactory()Ljavax/net/ServerSocketFactory; */
    public static Object getServerSocketFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.javax.net.ServerSocketFactory.getDefault();
        return o0;
    }

    /** setAddress(Ljava/lang/String;)V */
    public static void setAddress(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).address = arg1;
        return;
    }

    /** setBacklog(Ljava/lang/Integer;)V */
    public static void setBacklog(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.lang.Integer) arg1).intValue();
        ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).backlog = iA1;
        return;
    }

    /** setClientQueueSize(I)V */
    public static void setClientQueueSize(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).clientQueueSize = arg1;
        return;
    }

    /** setPort(I)V */
    public static void setPort(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).port = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.AppenderBase) self).isStarted();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).getServerSocketFactory();
                        i1 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).getPort();
                        o2 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).getBacklog();
                        i2 = ((api.java.lang.Integer) o2).intValue();
                        o3 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).getInetAddress();
                        o0 = ((api.javax.net.ServerSocketFactory) o0).createServerSocket(i1, i2, o3);
                        o0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).createServerListener(o0);
                        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        o1 = ((api.ch.qos.logback.core.Context) o1).getScheduledExecutorService();
                        o0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).createServerRunner(o0, o1);
                        ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).runner = o0;
                        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        ((api.ch.qos.logback.core.spi.ContextAware) o0).setContext(o1);
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        o0 = ((api.ch.qos.logback.core.Context) o0).getScheduledExecutorService();
                        o1 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).runner;
                        ((api.java.util.concurrent.Executor) o0).execute(o1);
                        ((api.ch.qos.logback.core.AppenderBase) self).$parent$start();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "server startup error: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                case 5:
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.AppenderBase) self).isStarted();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.server.ServerSocketAppenderBase) self).runner;
                        ((api.ch.qos.logback.core.net.server.ServerRunner) o0).stop();
                        ((api.ch.qos.logback.core.AppenderBase) self).$parent$stop();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "server shutdown error: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                case 5:
                    return;
            }
        }
    }
}
