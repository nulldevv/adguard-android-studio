package lowered.ch.qos.logback.classic.net;

/** ch.qos.logback.classic.net.SocketReceiver */
public final class SocketReceiver {
    public static final int DEFAULT_ACCEPT_CONNECTION_DELAY = 5000;
    public int acceptConnectionTimeout;
    /** Ljava/net/InetAddress; */
    public Object address;
    /** Ljava/util/concurrent/Future; */
    public Object connectorTask;
    public int port;
    public String receiverId;
    public int reconnectionDelay;
    public String remoteHost;
    /** Ljava/net/Socket; */
    public volatile Object socket;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.ch.qos.logback.classic.net.ReceiverBase) self).$init();
        i0 = 5000;
        ((api.ch.qos.logback.classic.net.SocketReceiver) self).acceptConnectionTimeout = i0;
        return;
    }

    /** activateConnector(Lch/qos/logback/core/net/SocketConnector;)Ljava/util/concurrent/Future; */
    public static Object activateConnector(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        o0 = ((api.ch.qos.logback.core.Context) o0).getScheduledExecutorService();
                        arg1 = ((api.java.util.concurrent.ExecutorService) o0).submit(arg1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** createConnector(Ljava/net/InetAddress;III)Lch/qos/logback/core/net/SocketConnector; */
    public static Object createConnector(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA2 = null;
        arg1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).newConnector(arg1, arg2, arg3, arg4);
        ((api.ch.qos.logback.core.net.SocketConnector) arg1).setExceptionHandler(self);
        oA2 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).getSocketFactory();
        ((api.ch.qos.logback.core.net.SocketConnector) arg1).setSocketFactory(oA2);
        return arg1;
    }

    /** dispatchEvents(Lch/qos/logback/classic/LoggerContext;)V */
    public static void dispatchEvents(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "connection closed";
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket;
                        i3 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).acceptConnectionTimeout;
                        ((api.java.net.Socket) o2).setSoTimeout(i3);
                        o2 = api.ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream.$allocate();
                        o3 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket;
                        o3 = ((api.java.net.Socket) o3).getInputStream();
                        ((api.ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream) o2).$init(o3);
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket;
                        i4 = 0;
                        o4 = null;
                        ((api.java.net.Socket) o3).setSoTimeout(i4);
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).receiverId;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = "connection established";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o3);
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.io.ObjectInputStream) o2).readObject();
                        o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
                        o4 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) o3).getLoggerName();
                        o4 = ((api.ch.qos.logback.classic.LoggerContext) arg1).getLogger(o4);
                        o5 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) o3).getLevel();
                        i5 = ((api.ch.qos.logback.classic.Logger) o4).isEnabledFor(o5);
                        if (i5 == 0) { block = 3; continue; }
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.ch.qos.logback.classic.Logger) o4).callAppenders(o3);
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 3; continue;
                case 6:
                    arg1 = caughtError;
                    block = 21; continue;
                case 7:
                    arg1 = caughtError;
                    block = 13; continue;
                case 8:
                    arg1 = caughtError;
                    block = 16; continue;
                case 9:
                    arg1 = caughtError;
                    o2 = o1;
                    block = 21; continue;
                case 10:
                    arg1 = caughtError;
                    o2 = o1;
                    block = 13; continue;
                case 11:
                    arg1 = caughtError;
                    o2 = o1;
                    block = 16; continue;
                case 12:
                    o2 = o1;
                    block = 18; continue;
                case 13:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).receiverId;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = "unknown event class: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o2);
                    arg1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket;
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(arg1);
                    ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket = o1;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                case 15:
                    o1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).receiverId;
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    block = 20; continue;
                case 16:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).receiverId;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = "connection failed: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o2);
                    arg1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket;
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(arg1);
                    ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket = o1;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    block = 15; continue;
                case 18:
                    try {
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        o3 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).receiverId;
                        ((api.java.lang.StringBuilder) arg1).append(o3);
                        o3 = "end-of-stream detected";
                        ((api.java.lang.StringBuilder) arg1).append(o3);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o2);
                    arg1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket;
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(arg1);
                    ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket = o1;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    block = 15; continue;
                case 20:
                    return;
                case 21:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o2);
                    o2 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket;
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(o2);
                    ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket = o1;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).receiverId;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** waitForConnectorToReturnASocket()Ljava/net/Socket; */
    public static Object waitForConnectorToReturnASocket(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).connectorTask;
                        o1 = ((api.java.util.concurrent.Future) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.java.net.Socket.class);
                        ((api.ch.qos.logback.classic.net.SocketReceiver) self).connectorTask = o0;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    return o0;
            }
        }
    }

    /** connectionFailed(Lch/qos/logback/core/net/SocketConnector;Ljava/lang/Exception;)V */
    public static void connectionFailed(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = (arg2 instanceof api.java.lang.InterruptedException ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = "connector interrupted";
                case 2:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1, arg2);
                    block = 7; continue;
                case 3:
                    iA1 = (arg2 instanceof api.java.net.ConnectException ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).receiverId;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = "connection refused";
                case 5:
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 2; continue;
                case 6:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).receiverId;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = "unspecified error";
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** getRunnableTask()Ljava/lang/Runnable; */
    public static Object getRunnableTask(Object self) throws Throwable {
        return self;
    }

    /** getSocketFactory()Ljavax/net/SocketFactory; */
    public static Object getSocketFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.javax.net.SocketFactory.getDefault();
        return o0;
    }

    /** newConnector(Ljava/net/InetAddress;III)Lch/qos/logback/core/net/SocketConnector; */
    public static Object newConnector(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i2 = 0;
        long l3 = 0L, l5 = 0L;
        o7 = api.ch.qos.logback.core.net.DefaultSocketConnector.$allocate();
        l3 = (long) arg3;
        l5 = (long) arg4;
        o0 = o7;
        o1 = arg1;
        i2 = arg2;
        ((api.ch.qos.logback.core.net.DefaultSocketConnector) o0).$init(o1, i2, l3, l5);
        return o7;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket;
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(o0);
                case 2:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.classic.LoggerContext.class);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 1:
                    try {
                        o1 = api.java.lang.Thread.currentThread();
                        i1 = ((api.java.lang.Thread) o1).isInterrupted();
                        if (i1 != 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).address;
                        i2 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).port;
                        i3 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).reconnectionDelay;
                        i4 = 0;
                        o4 = null;
                        o1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).createConnector(o1, i2, i4, i3);
                        o1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).activateConnector(o1);
                        ((api.ch.qos.logback.classic.net.SocketReceiver) self).connectorTask = o1;
                        if (o1 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        block = 8; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).waitForConnectorToReturnASocket();
                        ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket = o1;
                        o1 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).socket;
                        if (o1 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        block = 8; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        ((api.ch.qos.logback.classic.net.SocketReceiver) self).dispatchEvents(o0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 1; continue;
                case 8:
                    o0 = "shutting down";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    return;
            }
        }
    }

    /** setAcceptConnectionTimeout(I)V */
    public static void setAcceptConnectionTimeout(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.SocketReceiver) self).acceptConnectionTimeout = arg1;
        return;
    }

    /** setPort(I)V */
    public static void setPort(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.SocketReceiver) self).port = arg1;
        return;
    }

    /** setReconnectionDelay(I)V */
    public static void setReconnectionDelay(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.SocketReceiver) self).reconnectionDelay = arg1;
        return;
    }

    /** setRemoteHost(Ljava/lang/String;)V */
    public static void setRemoteHost(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.SocketReceiver) self).remoteHost = arg1;
        return;
    }

    /** shouldStart()Z */
    public static int shouldStart(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).port;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "No port was configured for receiver. For more information, please visit http://logback.qos.ch/codes.html#receiver_no_port";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = i2;
                case 3:
                    o3 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).remoteHost;
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    i0 = i0 + 1;
                    o3 = "No host name or address was configured for receiver. For more information, please visit http://logback.qos.ch/codes.html#receiver_no_host";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o3);
                case 5:
                    i3 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).reconnectionDelay;
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    i3 = 30000;
                    ((api.ch.qos.logback.classic.net.SocketReceiver) self).reconnectionDelay = i3;
                case 7:
                    if (i0 != 0) { block = 11; continue; }
                case 8:
                    try {
                        o3 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).remoteHost;
                        o3 = api.java.net.InetAddress.getByName(o3);
                        ((api.ch.qos.logback.classic.net.SocketReceiver) self).address = o3;
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "unknown host: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).remoteHost;
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o3);
                    i0 = i0 + 1;
                case 11:
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "receiver ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).remoteHost;
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ":";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i4 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).port;
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o4 = ": ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.classic.net.SocketReceiver) self).receiverId = o3;
                case 13:
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i1 = i2;
                case 16:
                    return i1;
            }
        }
    }
}
