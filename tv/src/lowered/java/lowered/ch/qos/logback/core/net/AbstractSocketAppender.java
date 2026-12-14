package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.AbstractSocketAppender */
public abstract class AbstractSocketAppender {
    public static final int DEFAULT_ACCEPT_CONNECTION_DELAY = 5000;
    public static final int DEFAULT_EVENT_DELAY_TIMEOUT = 100;
    public static final int DEFAULT_PORT = 4560;
    public static final int DEFAULT_QUEUE_SIZE = 128;
    public static final int DEFAULT_RECONNECTION_DELAY = 30000;
    public int acceptConnectionTimeout;
    /** Ljava/net/InetAddress; */
    public Object address;
    /** Lch/qos/logback/core/net/SocketConnector; */
    public Object connector;
    /** Ljava/util/concurrent/BlockingDeque; */
    public Object deque;
    /** Lch/qos/logback/core/util/Duration; */
    public Object eventDelayLimit;
    /** Lch/qos/logback/core/net/ObjectWriterFactory; */
    public Object objectWriterFactory;
    public String peerId;
    public int port;
    /** Lch/qos/logback/core/net/QueueFactory; */
    public Object queueFactory;
    public int queueSize;
    /** Lch/qos/logback/core/util/Duration; */
    public Object reconnectionDelay;
    public String remoteHost;
    /** Ljava/net/Socket; */
    public volatile Object socket;
    /** Ljava/util/concurrent/Future; */
    public Object task;

    /** getPST()Lch/qos/logback/core/spi/PreSerializationTransformer; */
    public abstract Object getPST();

    /** postProcessEvent(Ljava/lang/Object;)V */
    public abstract void postProcessEvent(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.ch.qos.logback.core.net.QueueFactory.$allocate();
        ((api.ch.qos.logback.core.net.QueueFactory) o0).$init();
        o1 = api.ch.qos.logback.core.net.ObjectWriterFactory.$allocate();
        ((api.ch.qos.logback.core.net.ObjectWriterFactory) o1).$init();
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).$init(o0, o1);
        return;
    }

    /** <init>(Lch/qos/logback/core/net/QueueFactory;Lch/qos/logback/core/net/ObjectWriterFactory;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        ((api.ch.qos.logback.core.AppenderBase) self).$init();
        i0 = 4560;
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).port = i0;
        o0 = api.ch.qos.logback.core.util.Duration.$allocate();
        l1 = 30000L;
        ((api.ch.qos.logback.core.util.Duration) o0).$init(l1);
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).reconnectionDelay = o0;
        i0 = 128;
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).queueSize = i0;
        i0 = 5000;
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).acceptConnectionTimeout = i0;
        o0 = api.ch.qos.logback.core.util.Duration.$allocate();
        l1 = 100L;
        ((api.ch.qos.logback.core.util.Duration) o0).$init(l1);
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).eventDelayLimit = o0;
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).objectWriterFactory = arg2;
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).queueFactory = arg1;
        return;
    }

    /** access$000(Lch/qos/logback/core/net/AbstractSocketAppender;)V */
    public static void access$000(Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) arg1).connectSocketAndDispatchEvents();
        return;
    }

    /** connectSocketAndDispatchEvents()V */
    public static void connectSocketAndDispatchEvents(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "connection closed";
                case 1:
                    try {
                        i1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socketConnectionCouldBeEstablished();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 2:
                    if (i1 == 0) { block = 13; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    try {
                        o2 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).createObjectWriterForSocket();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).peerId;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = "connection established";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o3);
                        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).dispatchEvents(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket;
                        api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(o2);
                        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket = o1;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).peerId;
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(o0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 7:
                    block = 1; continue;
                case 8:
                    o2 = caughtError;
                    block = 12; continue;
                case 9:
                    o2 = caughtError;
                case 10:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).peerId;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = "connection failed: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o2 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket;
                        api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(o2);
                        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket = o1;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).peerId;
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        block = 6; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        o3 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket;
                        api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(o3);
                        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket = o1;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o3 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).peerId;
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                        throw (Throwable) o2;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    o0 = "shutting down";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    return;
            }
        }
    }

    /** createConnector(Ljava/net/InetAddress;IIJ)Lch/qos/logback/core/net/SocketConnector; */
    public static Object createConnector(Object self, Object arg1, int arg2, int arg3, long arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i2 = 0;
        long l3 = 0L, l5 = 0L;
        l3 = (long) arg3;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        l5 = arg4;
        arg1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) o0).newConnector(o1, i2, l3, l5);
        ((api.ch.qos.logback.core.net.SocketConnector) arg1).setExceptionHandler(self);
        oA2 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).getSocketFactory();
        ((api.ch.qos.logback.core.net.SocketConnector) arg1).setSocketFactory(oA2);
        return arg1;
    }

    /** createObjectWriterForSocket()Lch/qos/logback/core/net/ObjectWriter; */
    public static Object createObjectWriterForSocket(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket;
        i1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).acceptConnectionTimeout;
        ((api.java.net.Socket) o0).setSoTimeout(i1);
        o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).objectWriterFactory;
        o1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket;
        o1 = ((api.java.net.Socket) o1).getOutputStream();
        o0 = ((api.ch.qos.logback.core.net.ObjectWriterFactory) o0).newAutoFlushingObjectWriter(o1);
        o1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket;
        i2 = 0;
        o2 = null;
        ((api.java.net.Socket) o1).setSoTimeout(i2);
        return o0;
    }

    /** dispatchEvents(Lch/qos/logback/core/net/ObjectWriter;)V */
    public static void dispatchEvents(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).deque;
                    o0 = ((api.java.util.concurrent.BlockingDeque) o0).takeFirst();
                    ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).postProcessEvent(o0);
                    o1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).getPST();
                    o1 = ((api.ch.qos.logback.core.spi.PreSerializationTransformer) o1).transform(o0);
                case 1:
                    try {
                        ((api.ch.qos.logback.core.net.ObjectWriter) arg1).write(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 0; continue;
                case 3:
                    arg1 = caughtError;
                    ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).tryReAddingEventToFrontOfQueue(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** socketConnectionCouldBeEstablished()Z */
    public static int socketConnectionCouldBeEstablished(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).connector;
                    o0 = ((api.ch.qos.logback.core.net.SocketConnector) o0).call();
                    ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket = o0;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** tryReAddingEventToFrontOfQueue(Ljava/lang/Object;)V */
    public static void tryReAddingEventToFrontOfQueue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).deque;
                    iA1 = ((api.java.util.concurrent.BlockingDeque) o0).offerFirst(arg1);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = "Dropping event due to socket connection error and maxed out deque capacity";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                case 2:
                    return;
            }
        }
    }

    /** append(Ljava/lang/Object;)V */
    public static void append(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.core.AppenderBase) self).isStarted();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).deque;
                        o1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).eventDelayLimit;
                        l1 = ((api.ch.qos.logback.core.util.Duration) o1).getMilliseconds();
                        o3 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        iA1 = ((api.java.util.concurrent.BlockingDeque) o0).offer(arg1, l1, o3);
                        if (iA1 != 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        o0 = "Dropping event due to timeout limit of [";
                        ((api.java.lang.StringBuilder) arg1).append(o0);
                        o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).eventDelayLimit;
                        ((api.java.lang.StringBuilder) arg1).append$2(o0);
                        o0 = "] being exceeded";
                        ((api.java.lang.StringBuilder) arg1).append(o0);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    o0 = "Interrupted while appending event to SocketAppender";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0, arg1);
                case 7:
                    return;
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
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    block = 7; continue;
                case 3:
                    iA1 = (arg2 instanceof api.java.net.ConnectException ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).peerId;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = "connection refused";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 5:
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 2; continue;
                case 6:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).peerId;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** getEventDelayLimit()Lch/qos/logback/core/util/Duration; */
    public static Object getEventDelayLimit(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).eventDelayLimit;
        return o0;
    }

    /** getPort()I */
    public static int getPort(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).port;
        return i0;
    }

    /** getQueueSize()I */
    public static int getQueueSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).queueSize;
        return i0;
    }

    /** getReconnectionDelay()Lch/qos/logback/core/util/Duration; */
    public static Object getReconnectionDelay(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).reconnectionDelay;
        return o0;
    }

    /** getRemoteHost()Ljava/lang/String; */
    public static Object getRemoteHost(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).remoteHost;
        return o0;
    }

    /** getSocketFactory()Ljavax/net/SocketFactory; */
    public static Object getSocketFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.javax.net.SocketFactory.getDefault();
        return o0;
    }

    /** newConnector(Ljava/net/InetAddress;IJJ)Lch/qos/logback/core/net/SocketConnector; */
    public static Object newConnector(Object self, Object arg1, int arg2, long arg3, long arg4) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i2 = 0;
        long l3 = 0L, l5 = 0L;
        o7 = api.ch.qos.logback.core.net.DefaultSocketConnector.$allocate();
        o0 = o7;
        o1 = arg1;
        i2 = arg2;
        l3 = arg3;
        l5 = arg4;
        ((api.ch.qos.logback.core.net.DefaultSocketConnector) o0).$init(o1, i2, l3, l5);
        return o7;
    }

    /** setAcceptConnectionTimeout(I)V */
    public static void setAcceptConnectionTimeout(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).acceptConnectionTimeout = arg1;
        return;
    }

    /** setEventDelayLimit(Lch/qos/logback/core/util/Duration;)V */
    public static void setEventDelayLimit(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).eventDelayLimit = arg1;
        return;
    }

    /** setPort(I)V */
    public static void setPort(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).port = arg1;
        return;
    }

    /** setQueueSize(I)V */
    public static void setQueueSize(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).queueSize = arg1;
        return;
    }

    /** setReconnectionDelay(Lch/qos/logback/core/util/Duration;)V */
    public static void setReconnectionDelay(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).reconnectionDelay = arg1;
        return;
    }

    /** setRemoteHost(Ljava/lang/String;)V */
    public static void setRemoteHost(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).remoteHost = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        long l5 = 0L;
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
                    i0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).port;
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No port was configured for appender";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.AppenderBase) self).name;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " For more information, please visit http://logback.qos.ch/codes.html#socket_no_port";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).remoteHost;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    i0 = i0 + 1;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No remote host was configured for appender";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.AppenderBase) self).name;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " For more information, please visit http://logback.qos.ch/codes.html#socket_no_host";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1);
                case 7:
                    i1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).queueSize;
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    o1 = "Queue size of zero is deprecated, use a size of one to indicate synchronous processing";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o1);
                case 9:
                    i1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).queueSize;
                    if (i1 >= 0) { block = 11; continue; }
                case 10:
                    i0 = i0 + 1;
                    o1 = "Queue size must be greater than zero";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1);
                case 11:
                    if (i0 != 0) { block = 15; continue; }
                case 12:
                    try {
                        o1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).remoteHost;
                        o1 = api.java.net.InetAddress.getByName(o1);
                        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).address = o1;
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "unknown host: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).remoteHost;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1);
                    i0 = i0 + 1;
                case 15:
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).queueFactory;
                    i1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).queueSize;
                    o0 = ((api.ch.qos.logback.core.net.QueueFactory) o0).newLinkedBlockingDeque(i1);
                    ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).deque = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "remote peer ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).remoteHost;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ":";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).port;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).peerId = o0;
                    o2 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).address;
                    i3 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).port;
                    o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).reconnectionDelay;
                    l5 = ((api.ch.qos.logback.core.util.Duration) o0).getMilliseconds();
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) o1).createConnector(o2, i3, i4, l5);
                    ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).connector = o0;
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                    o0 = ((api.ch.qos.logback.core.Context) o0).getScheduledExecutorService();
                    o1 = api.ch.qos.logback.core.net.AbstractSocketAppender$1.$allocate();
                    ((api.ch.qos.logback.core.net.AbstractSocketAppender$1) o1).$init(self);
                    o0 = ((api.java.util.concurrent.ExecutorService) o0).submit$2(o1);
                    ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).task = o0;
                    ((api.ch.qos.logback.core.AppenderBase) self).$parent$start();
                case 17:
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.AppenderBase) self).isStarted();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).socket;
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(o0);
                    o0 = ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).task;
                    i1 = 1;
                    ((api.java.util.concurrent.Future) o0).cancel(i1);
                    ((api.ch.qos.logback.core.AppenderBase) self).$parent$stop();
                    return;
            }
        }
    }
}
