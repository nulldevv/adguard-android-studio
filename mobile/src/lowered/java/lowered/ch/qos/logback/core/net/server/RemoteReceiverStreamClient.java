package lowered.ch.qos.logback.core.net.server;

/** ch.qos.logback.core.net.server.RemoteReceiverStreamClient */
public final class RemoteReceiverStreamClient {
    public String clientId;
    /** Ljava/io/OutputStream; */
    public Object outputStream;
    /** Ljava/util/concurrent/BlockingQueue; */
    public Object queue;
    /** Ljava/net/Socket; */
    public Object socket;

    /** <init>(Ljava/lang/String;Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "client ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).clientId = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).socket = arg1;
        ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).outputStream = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/Socket;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "client ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).clientId = arg1;
        ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).socket = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).outputStream = arg1;
        return;
    }

    /** createObjectOutputStream()Ljava/io/ObjectOutputStream; */
    public static Object createObjectOutputStream(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).socket;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.io.ObjectOutputStream.$allocate();
                    o1 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).outputStream;
                    ((api.java.io.ObjectOutputStream) o0).$init(o1);
                    return o0;
                case 2:
                    o0 = api.java.io.ObjectOutputStream.$allocate();
                    o1 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).socket;
                    o1 = ((api.java.net.Socket) o1).getOutputStream();
                    ((api.java.io.ObjectOutputStream) o0).$init(o1);
                    return o0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).socket;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(o0);
                    return;
            }
        }
    }

    /** offer(Ljava/io/Serializable;)Z */
    public static int offer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).queue;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.util.concurrent.BlockingQueue) o0).offer(arg1);
                    return iA1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "client has no event queue";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "connection closed";
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).clientId;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "connected";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).createObjectOutputStream();
                        i2 = 0;
                        o2 = null;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i3 = i2;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o4 = api.java.lang.Thread.currentThread();
                        i4 = ((api.java.lang.Thread) o4).isInterrupted();
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    if (i4 != 0) { block = 16; continue; }
                case 5:
                    try {
                        o4 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).queue;
                        o4 = ((api.java.util.concurrent.BlockingQueue) o4).take();
                        o4 = bridge.Runtime.cast(o4, api.java.io.Serializable.class);
                        ((api.java.io.ObjectOutputStream) o1).writeObject(o4);
                        ((api.java.io.ObjectOutputStream) o1).flush();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    i3 = i3 + 1;
                    i4 = 70;
                    if (i3 < i4) { block = 3; continue; }
                case 7:
                    try {
                        ((api.java.io.ObjectOutputStream) o1).reset();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 2; continue;
                case 9:
                    o2 = caughtError;
                    block = 33; continue;
                case 10:
                    o2 = caughtError;
                    block = 20; continue;
                case 11:
                    o2 = caughtError;
                    block = 24; continue;
                case 12:
                    o2 = caughtError;
                    block = 28; continue;
                case 13:
                    i3 = i2;
                case 14:
                    try {
                        o4 = api.java.lang.Thread.currentThread();
                        ((api.java.lang.Thread) o4).interrupt();
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    block = 3; continue;
                case 16:
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o1);
                case 18:
                    ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).close();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                case 19:
                    o2 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).clientId;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    block = 32; continue;
                case 20:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).clientId;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 21:
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o1);
                case 23:
                    ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).close();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    block = 19; continue;
                case 24:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).clientId;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 25:
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o1);
                case 27:
                    ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).close();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    block = 19; continue;
                case 28:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).clientId;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 29:
                    if (o1 == null) { block = 31; continue; }
                case 30:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o1);
                case 31:
                    ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).close();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    block = 19; continue;
                case 32:
                    return;
                case 33:
                    if (o1 == null) { block = 35; continue; }
                case 34:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o1);
                case 35:
                    ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).close();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).clientId;
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    throw (Throwable) o2;
            }
        }
    }

    /** setQueue(Ljava/util/concurrent/BlockingQueue;)V */
    public static void setQueue(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.server.RemoteReceiverStreamClient) self).queue = arg1;
        return;
    }
}
