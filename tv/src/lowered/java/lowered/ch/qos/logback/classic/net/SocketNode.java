package lowered.ch.qos.logback.classic.net;

/** ch.qos.logback.classic.net.SocketNode */
public final class SocketNode {
    public boolean closed;
    /** Lch/qos/logback/classic/LoggerContext; */
    public Object context;
    /** Lch/qos/logback/classic/net/server/HardenedLoggingEventInputStream; */
    public Object hardenedLoggingEventInputStream;
    /** Lch/qos/logback/classic/Logger; */
    public Object logger;
    /** Ljava/net/SocketAddress; */
    public Object remoteSocketAddress;
    /** Ljava/net/Socket; */
    public Object socket;
    /** Lch/qos/logback/classic/net/SimpleSocketServer; */
    public Object socketServer;

    /** <init>(Lch/qos/logback/classic/net/SimpleSocketServer;Ljava/net/Socket;Lch/qos/logback/classic/LoggerContext;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.net.SocketNode) self).closed = i0;
        ((api.ch.qos.logback.classic.net.SocketNode) self).socketServer = arg1;
        ((api.ch.qos.logback.classic.net.SocketNode) self).socket = arg2;
        arg1 = ((api.java.net.Socket) arg2).getRemoteSocketAddress();
        ((api.ch.qos.logback.classic.net.SocketNode) self).remoteSocketAddress = arg1;
        ((api.ch.qos.logback.classic.net.SocketNode) self).context = arg3;
        arg1 = api.ch.qos.logback.classic.net.SocketNode.class;
        arg1 = ((api.ch.qos.logback.classic.LoggerContext) arg3).getLogger$2(arg1);
        ((api.ch.qos.logback.classic.net.SocketNode) self).logger = arg1;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.net.SocketNode) self).closed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.ch.qos.logback.classic.net.SocketNode) self).closed = i0;
                    o0 = ((api.ch.qos.logback.classic.net.SocketNode) self).hardenedLoggingEventInputStream;
                    if (o0 == null) { block = 11; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    try {
                        ((api.java.io.InputStream) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    ((api.ch.qos.logback.classic.net.SocketNode) self).hardenedLoggingEventInputStream = o1;
                    block = 11; continue;
                case 6:
                    o0 = caughtError;
                    block = 10; continue;
                case 7:
                    o0 = caughtError;
                case 8:
                    try {
                        o2 = ((api.ch.qos.logback.classic.net.SocketNode) self).logger;
                        o3 = "Could not close connection.";
                        ((api.ch.qos.logback.classic.Logger) o2).warn(o3, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    block = 5; continue;
                case 10:
                    ((api.ch.qos.logback.classic.net.SocketNode) self).hardenedLoggingEventInputStream = o1;
                    throw (Throwable) o0;
                case 11:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream.$allocate();
                        o1 = api.java.io.BufferedInputStream.$allocate();
                        o2 = ((api.ch.qos.logback.classic.net.SocketNode) self).socket;
                        o2 = ((api.java.net.Socket) o2).getInputStream();
                        ((api.java.io.BufferedInputStream) o1).$init(o2);
                        ((api.ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream) o0).$init(o1);
                        ((api.ch.qos.logback.classic.net.SocketNode) self).hardenedLoggingEventInputStream = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.ch.qos.logback.classic.net.SocketNode) self).logger;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Could not open ObjectInputStream to ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.ch.qos.logback.classic.net.SocketNode) self).socket;
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.classic.Logger) o1).error(o2, o0);
                    i0 = 1;
                    ((api.ch.qos.logback.classic.net.SocketNode) self).closed = i0;
                case 3:
                    try {
                        i0 = ((api.ch.qos.logback.classic.net.SocketNode) self).closed;
                        if (i0 != 0) { block = 14; continue; }
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.ch.qos.logback.classic.net.SocketNode) self).hardenedLoggingEventInputStream;
                        o0 = ((api.java.io.ObjectInputStream) o0).readObject();
                        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
                        o1 = ((api.ch.qos.logback.classic.net.SocketNode) self).context;
                        o2 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) o0).getLoggerName();
                        o1 = ((api.ch.qos.logback.classic.LoggerContext) o1).getLogger(o2);
                        o2 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) o0).getLevel();
                        i2 = ((api.ch.qos.logback.classic.Logger) o1).isEnabledFor(o2);
                        if (i2 == 0) { block = 3; continue; }
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.ch.qos.logback.classic.Logger) o1).callAppenders(o0);
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 3; continue;
                case 7:
                    o0 = caughtError;
                    block = 9; continue;
                case 8:
                    o0 = caughtError;
                    block = 10; continue;
                case 9:
                    o1 = ((api.ch.qos.logback.classic.net.SocketNode) self).logger;
                    o2 = "Unexpected exception. Closing connection.";
                    ((api.ch.qos.logback.classic.Logger) o1).error(o2, o0);
                    block = 14; continue;
                case 10:
                    o1 = ((api.ch.qos.logback.classic.net.SocketNode) self).logger;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Caught java.io.IOException: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.classic.Logger) o1).info(o0);
                    o0 = ((api.ch.qos.logback.classic.net.SocketNode) self).logger;
                    o1 = "Closing connection.";
                case 11:
                    ((api.ch.qos.logback.classic.Logger) o0).info(o1);
                    block = 14; continue;
                case 12:
                    o0 = ((api.ch.qos.logback.classic.net.SocketNode) self).logger;
                    o1 = "Caught java.net.SocketException closing connection.";
                    block = 11; continue;
                case 13:
                    o0 = ((api.ch.qos.logback.classic.net.SocketNode) self).logger;
                    o1 = "Caught java.io.EOFException closing connection.";
                    block = 11; continue;
                case 14:
                    o0 = ((api.ch.qos.logback.classic.net.SocketNode) self).socketServer;
                    ((api.ch.qos.logback.classic.net.SimpleSocketServer) o0).socketNodeClosing(self);
                    ((api.ch.qos.logback.classic.net.SocketNode) self).close();
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.classic.net.SocketNode) self).remoteSocketAddress;
        o1 = ((api.java.lang.Object) o1).$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
