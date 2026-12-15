package lowered.u9;

/** TCPClient.java (u9.O0) */
public final class TCPClient {

    /** <init>(J)V */
    public static void initialize(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.nio.channels.SocketChannel.open();
        ((api.u9.Client) self).$init(o0, arg1);
        return;
    }

    /** i(Ljava/net/SocketAddress;Ljava/net/SocketAddress;[BJ)[B */
    public static Object i(Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u9.TCPClient.$allocate();
                    ((api.u9.TCPClient) o0).$init(arg4);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    try {
                        ((api.u9.TCPClient) o0).e(arg1);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        ((api.u9.TCPClient) o0).f(arg2);
                        ((api.u9.TCPClient) o0).h(arg3);
                        arg1 = ((api.u9.TCPClient) o0).g();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    ((api.u9.Client) o0).b();
                    return arg1;
                case 5:
                    ((api.u9.Client) o0).b();
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(I)[B */
    public static Object d(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA1 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        long l5 = 0L, l6 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u9.Client) self).b;
                    o0 = ((api.java.nio.channels.SelectionKey) o0).channel();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.channels.SocketChannel.class);
                    o1 = new byte[arg1];
                    o2 = api.java.nio.ByteBuffer.wrap(o1);
                    o3 = ((api.u9.Client) self).b;
                    i4 = 1;
                    ((api.java.nio.channels.SelectionKey) o3).interestOps(i4);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= arg1) { block = 15; continue; }
                case 2:
                    try {
                        o5 = ((api.u9.Client) self).b;
                        i5 = ((api.java.nio.channels.SelectionKey) o5).isReadable();
                        if (i5 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i5 = ((api.java.nio.channels.SocketChannel) o0).read(o2);
                        l5 = (long) i5;
                        l7 = 0L;
                        i7 = Long.compare(l5, l7);
                        if (i7 < 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i5 = (int) l5;
                        i4 = i4 + i5;
                        if (i4 >= arg1) { block = 1; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        l5 = api.java.lang.System.currentTimeMillis();
                        l7 = ((api.u9.Client) self).a;
                        i5 = Long.compare(l5, l7);
                        if (i5 > 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        oA1 = api.java.net.SocketTimeoutException.$allocate();
                        ((api.java.net.SocketTimeoutException) oA1).$init();
                        throw (Throwable) oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        oA1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        oA1 = api.java.io.EOFException.$allocate();
                        ((api.java.io.EOFException) oA1).$init();
                        throw (Throwable) oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o5 = ((api.u9.Client) self).b;
                        l6 = ((api.u9.Client) self).a;
                        api.u9.Client.a(o5, l6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    block = 1; continue;
                case 12:
                    o0 = ((api.u9.Client) self).b;
                    i0 = ((api.java.nio.channels.SelectionKey) o0).isValid();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.u9.Client) self).b;
                    ((api.java.nio.channels.SelectionKey) o0).interestOps(i3);
                case 14:
                    throw (Throwable) oA1;
                case 15:
                    oA1 = ((api.u9.Client) self).b;
                    arg1 = ((api.java.nio.channels.SelectionKey) oA1).isValid();
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    oA1 = ((api.u9.Client) self).b;
                    ((api.java.nio.channels.SelectionKey) oA1).interestOps(i3);
                case 17:
                    return o1;
            }
        }
    }

    /** e(Ljava/net/SocketAddress;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.u9.Client) self).b;
        o0 = ((api.java.nio.channels.SelectionKey) o0).channel();
        o0 = bridge.Runtime.cast(o0, api.java.nio.channels.SocketChannel.class);
        o0 = ((api.java.nio.channels.SocketChannel) o0).socket();
        ((api.java.net.Socket) o0).bind(arg1);
        return;
    }

    /** f(Ljava/net/SocketAddress;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u9.Client) self).b;
                    o0 = ((api.java.nio.channels.SelectionKey) o0).channel();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.channels.SocketChannel.class);
                    iA1 = ((api.java.nio.channels.SocketChannel) o0).connect(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.u9.Client) self).b;
                    i1 = 8;
                    ((api.java.nio.channels.SelectionKey) arg1).interestOps(i1);
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    try {
                        i1 = ((api.java.nio.channels.SocketChannel) o0).finishConnect();
                        if (i1 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.u9.Client) self).b;
                        i1 = ((api.java.nio.channels.SelectionKey) o1).isConnectable();
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.u9.Client) self).b;
                        l2 = ((api.u9.Client) self).a;
                        api.u9.Client.a(o1, l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 3; continue;
                case 8:
                    o0 = caughtError;
                    block = 12; continue;
                case 9:
                    o0 = ((api.u9.Client) self).b;
                    i0 = ((api.java.nio.channels.SelectionKey) o0).isValid();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.u9.Client) self).b;
                    ((api.java.nio.channels.SelectionKey) o0).interestOps(iA1);
                case 11:
                    return;
                case 12:
                    o1 = ((api.u9.Client) self).b;
                    i1 = ((api.java.nio.channels.SelectionKey) o1).isValid();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.u9.Client) self).b;
                    ((api.java.nio.channels.SelectionKey) o1).interestOps(iA1);
                case 14:
                    throw (Throwable) o0;
            }
        }
    }

    /** g()[B */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 2;
        o0 = ((api.u9.TCPClient) self).d(i0);
        i1 = 0;
        o1 = null;
        i1 = ((byte[]) o0)[i1];
        i1 = i1 & 255;
        i1 = i1 << 8;
        i2 = 1;
        i0 = ((byte[]) o0)[i2];
        i0 = i0 & 255;
        i1 = i1 + i0;
        o0 = ((api.u9.TCPClient) self).d(i1);
        o1 = ((api.u9.Client) self).b;
        o1 = ((api.java.nio.channels.SelectionKey) o1).channel();
        o1 = bridge.Runtime.cast(o1, api.java.nio.channels.SocketChannel.class);
        o2 = ((api.java.nio.channels.SocketChannel) o1).socket();
        o2 = ((api.java.net.Socket) o2).getLocalSocketAddress();
        o1 = ((api.java.nio.channels.SocketChannel) o1).socket();
        o1 = ((api.java.net.Socket) o1).getRemoteSocketAddress();
        o3 = "TCP read";
        api.u9.Client.c(o3, o2, o1, o0);
        return o0;
    }

    /** h([B)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l6 = 0L, l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u9.Client) self).b;
                    o0 = ((api.java.nio.channels.SelectionKey) o0).channel();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.channels.SocketChannel.class);
                    o1 = ((api.java.nio.channels.SocketChannel) o0).socket();
                    o1 = ((api.java.net.Socket) o1).getLocalSocketAddress();
                    o2 = ((api.java.nio.channels.SocketChannel) o0).socket();
                    o2 = ((api.java.net.Socket) o2).getRemoteSocketAddress();
                    o3 = "TCP write";
                    api.u9.Client.c(o3, o1, o2, arg1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 >>> 8;
                    i1 = (byte) i1;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i2 & 255;
                    i2 = (byte) i2;
                    i3 = 2;
                    o4 = new byte[i3];
                    i5 = 0;
                    o5 = null;
                    ((byte[]) o4)[i5] = (byte) i1;
                    i1 = 1;
                    ((byte[]) o4)[i1] = (byte) i2;
                    o1 = api.java.nio.ByteBuffer.wrap(o4);
                    o2 = api.java.nio.ByteBuffer.wrap(arg1);
                    o1 = new api.java.nio.ByteBuffer[] {(api.java.nio.ByteBuffer) o1, (api.java.nio.ByteBuffer) o2};
                    o2 = ((api.u9.Client) self).b;
                    i4 = 4;
                    ((api.java.nio.channels.SelectionKey) o2).interestOps(i4);
                    i2 = i5;
                case 1:
                    try {
                        i4 = java.lang.reflect.Array.getLength(arg1);
                        i4 = i4 + i3;
                        if (i2 >= i4) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        o4 = ((api.u9.Client) self).b;
                        i4 = ((api.java.nio.channels.SelectionKey) o4).isWritable();
                        if (i4 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        l6 = ((api.java.nio.channels.SocketChannel) o0).write(o1);
                        l8 = 0L;
                        i4 = Long.compare(l6, l8);
                        if (i4 < 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i4 = (int) l6;
                        i2 = i2 + i4;
                        i4 = java.lang.reflect.Array.getLength(arg1);
                        i4 = i4 + i3;
                        if (i2 >= i4) { block = 1; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        l6 = api.java.lang.System.currentTimeMillis();
                        l8 = ((api.u9.Client) self).a;
                        i4 = Long.compare(l6, l8);
                        if (i4 > 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.java.net.SocketTimeoutException.$allocate();
                        ((api.java.net.SocketTimeoutException) arg1).$init();
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        arg1 = api.java.io.EOFException.$allocate();
                        ((api.java.io.EOFException) arg1).$init();
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o4 = ((api.u9.Client) self).b;
                        l6 = ((api.u9.Client) self).a;
                        api.u9.Client.a(o4, l6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    block = 1; continue;
                case 12:
                    arg1 = ((api.u9.Client) self).b;
                    iA1 = ((api.java.nio.channels.SelectionKey) arg1).isValid();
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = ((api.u9.Client) self).b;
                    ((api.java.nio.channels.SelectionKey) arg1).interestOps(i5);
                case 14:
                    return;
                case 15:
                    o0 = ((api.u9.Client) self).b;
                    i0 = ((api.java.nio.channels.SelectionKey) o0).isValid();
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.u9.Client) self).b;
                    ((api.java.nio.channels.SelectionKey) o0).interestOps(i5);
                case 17:
                    throw (Throwable) arg1;
            }
        }
    }
}
