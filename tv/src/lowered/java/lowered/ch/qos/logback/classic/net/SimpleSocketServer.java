package lowered.ch.qos.logback.classic.net;

/** ch.qos.logback.classic.net.SimpleSocketServer */
public final class SimpleSocketServer {
    public boolean closed;
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object latch;
    /** Lch/qos/logback/classic/LoggerContext; */
    public Object lc;
    /** Lr8/c; */
    public Object logger;
    public int port;
    /** Ljava/net/ServerSocket; */
    public Object serverSocket;
    /** Ljava/util/List; */
    public Object socketNodeList;

    /** <init>(Lch/qos/logback/classic/LoggerContext;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Thread) self).$init();
        o0 = api.ch.qos.logback.classic.net.SimpleSocketServer.class;
        o0 = api.r8.LoggerFactory.i(o0);
        ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).closed = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).socketNodeList = o0;
        ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).lc = arg1;
        ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).port = arg2;
        return;
    }

    /** configureLC(Lch/qos/logback/classic/LoggerContext;Ljava/lang/String;)V */
    public static void configureLC(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.joran.JoranConfigurator.$allocate();
        ((api.ch.qos.logback.classic.joran.JoranConfigurator) o0).$init();
        ((api.ch.qos.logback.classic.LoggerContext) arg1).reset();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(arg1);
        ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).doConfigure$3(arg2);
        return;
    }

    /** doMain(Ljava/lang/Class;[Ljava/lang/String;)V */
    public static void doMain(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 2;
                    if (iA0 != i0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = ((Object[]) arg2)[iA0];
                    iA0 = api.ch.qos.logback.classic.net.SimpleSocketServer.parsePortNumber(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = "Wrong number of arguments.";
                    api.ch.qos.logback.classic.net.SimpleSocketServer.usage(arg1);
                    iA0 = -1;
                case 3:
                    i0 = 1;
                    arg2 = ((Object[]) arg2)[i0];
                    o0 = api.r8.LoggerFactory.h();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.classic.LoggerContext.class);
                    api.ch.qos.logback.classic.net.SimpleSocketServer.configureLC(o0, arg2);
                    arg2 = api.ch.qos.logback.classic.net.SimpleSocketServer.$allocate();
                    ((api.ch.qos.logback.classic.net.SimpleSocketServer) arg2).$init(o0, iA0);
                    ((api.java.lang.Thread) arg2).start();
                    return;
            }
        }
    }

    /** main([Ljava/lang/String;)V */
    public static void main(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.net.SimpleSocketServer.class;
        api.ch.qos.logback.classic.net.SimpleSocketServer.doMain(o0, arg1);
        return;
    }

    /** parsePortNumber(Ljava/lang/String;)I */
    public static int parsePortNumber(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA0 = api.java.lang.Integer.parseInt(arg1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA0;
                case 2:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) o0).printStackTrace();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Could not interpret port number [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "].";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.ch.qos.logback.classic.net.SimpleSocketServer.usage(arg1);
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** usage(Ljava/lang/String;)V */
    public static void usage(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = api.java.lang.System.err;
        ((api.java.io.PrintStream) o0).println(arg1);
        arg1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg1).$init();
        o1 = "Usage: java ";
        ((api.java.lang.StringBuilder) arg1).append(o1);
        o1 = api.ch.qos.logback.classic.net.SimpleSocketServer.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) arg1).append(o1);
        o1 = " port configFile";
        ((api.java.lang.StringBuilder) arg1).append(o1);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        ((api.java.io.PrintStream) o0).println(arg1);
        iA0 = 1;
        api.java.lang.System.exit(iA0);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).closed = i0;
                    o0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).serverSocket;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    try {
                        ((api.java.net.ServerSocket) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).serverSocket = o1;
                    block = 9; continue;
                case 4:
                    o0 = caughtError;
                    block = 8; continue;
                case 5:
                    o0 = caughtError;
                case 6:
                    try {
                        o2 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger;
                        o3 = "Failed to close serverSocket";
                        ((api.r8.Logger) o2).error(o3, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    block = 3; continue;
                case 8:
                    ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).serverSocket = o1;
                    throw (Throwable) o0;
                case 9:
                    o0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger;
                    o1 = "closing this server";
                    ((api.r8.Logger) o0).info(o1);
                    o0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).socketNodeList;
                    bridge.Runtime.lock(o0);
                case 10:
                    try {
                        o1 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).socketNodeList;
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.classic.net.SocketNode.class);
                        ((api.ch.qos.logback.classic.net.SocketNode) o2).close();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o1 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    o0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).socketNodeList;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger;
                    o1 = "Was expecting a 0-sized socketNodeList after server shutdown";
                    ((api.r8.Logger) o0).warn(o1);
                case 17:
                    return;
                case 18:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 19:
                    throw (Throwable) o1;
            }
        }
    }

    /** getClientThreadName(Ljava/net/Socket;)Ljava/lang/String; */
    public static Object getClientThreadName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.Locale.US;
        arg1 = ((api.java.net.Socket) arg1).getRemoteSocketAddress();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        o1 = "Logback SocketNode (client: %s)";
        arg1 = api.java.lang.String.format(o0, o1, arg1);
        return arg1;
    }

    /** getLatch()Ljava/util/concurrent/CountDownLatch; */
    public static Object getLatch(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).latch;
        return o0;
    }

    /** getServerSocketFactory()Ljavax/net/ServerSocketFactory; */
    public static Object getServerSocketFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.javax.net.ServerSocketFactory.getDefault();
        return o0;
    }

    /** getServerThreadName()Ljava/lang/String; */
    public static Object getServerThreadName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.java.util.Locale.US;
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        i2 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).port;
        o2 = api.java.lang.Integer.valueOf(i2);
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
        o2 = "Logback %s (port %d)";
        o0 = api.java.lang.String.format(o0, o2, o1);
        return o0;
    }

    /** isClosed()Z */
    public static int isClosed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).closed;
        return i0;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    o0 = ((api.java.lang.Thread) o0).getName();
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).getServerThreadName();
                        o2 = api.java.lang.Thread.currentThread();
                        ((api.java.lang.Thread) o2).setName(o1);
                        o1 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Listening on port ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        i3 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).port;
                        ((api.java.lang.StringBuilder) o2).append(i3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.r8.Logger) o1).info(o2);
                        o1 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).getServerSocketFactory();
                        i2 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).port;
                        o1 = ((api.javax.net.ServerSocketFactory) o1).createServerSocket(i2);
                        ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).serverSocket = o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).closed;
                        if (i1 != 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger;
                        o2 = "Waiting to accept a new client.";
                        ((api.r8.Logger) o1).info(o2);
                        ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).signalAlmostReadiness();
                        o1 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).serverSocket;
                        o1 = ((api.java.net.ServerSocket) o1).accept();
                        o2 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Connected to client at ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.java.net.Socket) o1).getInetAddress();
                        ((api.java.lang.StringBuilder) o3).append$2(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.r8.Logger) o2).info(o3);
                        o2 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger;
                        o3 = "Starting new socket node.";
                        ((api.r8.Logger) o2).info(o3);
                        o2 = api.ch.qos.logback.classic.net.SocketNode.$allocate();
                        o3 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).lc;
                        ((api.ch.qos.logback.classic.net.SocketNode) o2).$init(self, o1, o3);
                        o3 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).socketNodeList;
                        bridge.Runtime.lock(o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).socketNodeList;
                        ((api.java.util.List) o4).add(o2);
                        bridge.Runtime.unlock(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).getClientThreadName(o1);
                        o3 = api.java.lang.Thread.$allocate();
                        ((api.java.lang.Thread) o3).$init$2(o2, o1);
                        ((api.java.lang.Thread) o3).start();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 2; continue;
                case 7:
                    o1 = caughtError;
                    block = 18; continue;
                case 8:
                    o1 = caughtError;
                    block = 13; continue;
                case 9:
                    o1 = caughtError;
                case 10:
                    try {
                        bridge.Runtime.unlock(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        throw (Throwable) o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    o1 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o1).setName(o0);
                    block = 17; continue;
                case 13:
                    try {
                        i2 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).closed;
                        if (i2 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        o1 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger;
                        o2 = "Exception in run method for a closed server. This is normal.";
                        ((api.r8.Logger) o1).info(o2);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        o2 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger;
                        o3 = "Unexpected failure in run method";
                        ((api.r8.Logger) o2).error(o3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    block = 12; continue;
                case 17:
                    return;
                case 18:
                    o2 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o2).setName(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** setLatch(Ljava/util/concurrent/CountDownLatch;)V */
    public static void setLatch(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).latch = arg1;
        return;
    }

    /** signalAlmostReadiness()V */
    public static void signalAlmostReadiness(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).latch;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    l0 = ((api.java.util.concurrent.CountDownLatch) o0).getCount();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).latch;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                case 3:
                    return;
            }
        }
    }

    /** socketNodeClosing(Lch/qos/logback/classic/net/SocketNode;)V */
    public static void socketNodeClosing(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).logger;
                    o1 = "Removing {}";
                    ((api.r8.Logger) o0).debug(o1, arg1);
                    o0 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).socketNodeList;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).socketNodeList;
                        ((api.java.util.List) o1).remove(arg1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }
}
