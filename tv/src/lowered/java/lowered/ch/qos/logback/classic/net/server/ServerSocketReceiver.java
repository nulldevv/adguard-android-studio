package lowered.ch.qos.logback.classic.net.server;

/** ch.qos.logback.classic.net.server.ServerSocketReceiver */
public final class ServerSocketReceiver {
    public static final int DEFAULT_BACKLOG = 50;
    public String address;
    public int backlog;
    public int port;
    /** Lch/qos/logback/core/net/server/ServerRunner; */
    public Object runner;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.ch.qos.logback.classic.net.ReceiverBase) self).$init();
        i0 = 4560;
        ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).port = i0;
        i0 = 50;
        ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).backlog = i0;
        return;
    }

    /** createServerListener(Ljava/net/ServerSocket;)Lch/qos/logback/core/net/server/ServerListener; */
    public static Object createServerListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.net.server.RemoteAppenderServerListener.$allocate();
        ((api.ch.qos.logback.classic.net.server.RemoteAppenderServerListener) o0).$init(arg1);
        return o0;
    }

    /** createServerRunner(Lch/qos/logback/core/net/server/ServerListener;Ljava/util/concurrent/Executor;)Lch/qos/logback/core/net/server/ServerRunner; */
    public static Object createServerRunner(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.net.server.RemoteAppenderServerRunner.$allocate();
        ((api.ch.qos.logback.classic.net.server.RemoteAppenderServerRunner) o0).$init(arg1, arg2);
        return o0;
    }

    /** getAddress()Ljava/lang/String; */
    public static Object getAddress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).address;
        return o0;
    }

    /** getBacklog()I */
    public static int getBacklog(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).backlog;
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
                    o0 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).getAddress();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).getAddress();
                    o0 = api.java.net.InetAddress.getByName(o0);
                    return o0;
            }
        }
    }

    /** getPort()I */
    public static int getPort(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).port;
        return i0;
    }

    /** getRunnableTask()Ljava/lang/Runnable; */
    public static Object getRunnableTask(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).runner;
        return o0;
    }

    /** getServerSocketFactory()Ljavax/net/ServerSocketFactory; */
    public static Object getServerSocketFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.javax.net.ServerSocketFactory.getDefault();
        return o0;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).runner;
                        if (o0 != null) { block = 2; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        return;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.ch.qos.logback.core.net.server.ServerRunner) o0).stop();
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

    /** setAddress(Ljava/lang/String;)V */
    public static void setAddress(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).address = arg1;
        return;
    }

    /** setBacklog(I)V */
    public static void setBacklog(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).backlog = arg1;
        return;
    }

    /** setPort(I)V */
    public static void setPort(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).port = arg1;
        return;
    }

    /** shouldStart()Z */
    public static int shouldStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).getServerSocketFactory();
                        i2 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).getPort();
                        i3 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).getBacklog();
                        o4 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).getInetAddress();
                        o0 = ((api.javax.net.ServerSocketFactory) o1).createServerSocket(i2, i3, o4);
                        o1 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).createServerListener(o0);
                        o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        o2 = ((api.ch.qos.logback.core.Context) o2).getScheduledExecutorService();
                        o1 = ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).createServerRunner(o1, o2);
                        ((api.ch.qos.logback.classic.net.server.ServerSocketReceiver) self).runner = o1;
                        o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        ((api.ch.qos.logback.core.spi.ContextAware) o1).setContext(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i0 = 1;
                    return i0;
                case 3:
                    o1 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "server startup error: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o2, o1);
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly$3(o0);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }
}
