package lowered.x8;

/** UDPClient.java (x8.b1) */
public final class UDPClient$b1 {
    /** Ljava/security/SecureRandom; */
    public static Object d;
    public static volatile boolean e;
    public boolean c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.java.security.SecureRandom.$allocate();
        ((api.java.security.SecureRandom) o0).$init();
        api.x8.UDPClient$b1.d = o0;
        i0 = 1;
        api.x8.UDPClient$b1.e = i0;
        o0 = api.java.lang.Thread.$allocate();
        o1 = api.x8.UDPClient$a1.$allocate();
        ((api.x8.UDPClient$a1) o1).$init();
        ((api.java.lang.Thread) o0).$init$2(o1);
        ((api.java.lang.Thread) o0).start();
        return;
    }

    /** <init>(J)V */
    public static void initialize(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA1 = 0;
        o0 = api.java.nio.channels.DatagramChannel.open();
        ((api.x8.Client) self).$init(o0, arg1);
        iA1 = 0;
        oA1 = null;
        ((api.x8.UDPClient$b1) self).c = iA1;
        return;
    }

    /** d()Ljava/security/SecureRandom; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.x8.UDPClient$b1.d;
        return o0;
    }

    /** e(Z)Z */
    public static int e(int arg1) throws Throwable {
        api.x8.UDPClient$b1.e = arg1;
        return arg1;
    }

    /** k(Ljava/net/SocketAddress;Ljava/net/SocketAddress;[BIJ)[B */
    public static Object k(Object arg1, Object arg2, Object arg3, int arg4, long arg5) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.UDPClient$b1.$allocate();
                    ((api.x8.UDPClient$b1) o0).$init(arg5);
                case 1:
                    try {
                        ((api.x8.UDPClient$b1) o0).f(arg1);
                        ((api.x8.UDPClient$b1) o0).h(arg2);
                        ((api.x8.UDPClient$b1) o0).j(arg3);
                        arg1 = ((api.x8.UDPClient$b1) o0).i(arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.x8.Client) o0).b();
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    ((api.x8.Client) o0).b();
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Ljava/net/SocketAddress;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.net.InetSocketAddress ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.net.InetSocketAddress.class);
                    i0 = ((api.java.net.InetSocketAddress) o0).getPort();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.net.InetSocketAddress.class);
                    ((api.x8.UDPClient$b1) self).g(o0);
                    i0 = ((api.x8.UDPClient$b1) self).c;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.x8.Client) self).b;
                    o0 = ((api.java.nio.channels.SelectionKey) o0).channel();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.channels.DatagramChannel.class);
                    o0 = ((api.java.nio.channels.DatagramChannel) o0).socket();
                    ((api.java.net.DatagramSocket) o0).bind(arg1);
                    iA1 = 1;
                    ((api.x8.UDPClient$b1) self).c = iA1;
                case 7:
                    return;
            }
        }
    }

    /** g(Ljava/net/InetSocketAddress;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.x8.UDPClient$b1.e;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    l0 = 2L;
                case 2:
                    try {
                        api.java.lang.Thread.sleep(l0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    i0 = api.x8.UDPClient$b1.e;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = ((api.x8.Client) self).b;
                    o0 = ((api.java.nio.channels.SelectionKey) o0).channel();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.channels.DatagramChannel.class);
                    i1 = 0;
                    o1 = null;
                case 6:
                    i2 = 1024;
                    if (i1 >= i2) { block = 13; continue; }
                case 7:
                    try {
                        o3 = api.x8.UDPClient$b1.d;
                        i4 = 64511;
                        i3 = ((api.java.util.Random) o3).nextInt(i4);
                        i3 = i3 + i2;
                        if (arg1 == null) { block = 9; continue; }
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        o2 = api.java.net.InetSocketAddress.$allocate();
                        o4 = ((api.java.net.InetSocketAddress) arg1).getAddress();
                        ((api.java.net.InetSocketAddress) o2).$init$2(o4, i3);
                        block = 10; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        o2 = api.java.net.InetSocketAddress.$allocate();
                        ((api.java.net.InetSocketAddress) o2).$init(i3);
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        o3 = ((api.java.nio.channels.DatagramChannel) o0).socket();
                        ((api.java.net.DatagramSocket) o3).bind(o2);
                        i2 = 1;
                        ((api.x8.UDPClient$b1) self).c = i2;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    return;
                case 12:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 13:
                    return;
            }
        }
    }

    /** h(Ljava/net/SocketAddress;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.UDPClient$b1) self).c;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.x8.UDPClient$b1) self).f(o0);
                case 2:
                    o0 = ((api.x8.Client) self).b;
                    o0 = ((api.java.nio.channels.SelectionKey) o0).channel();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.channels.DatagramChannel.class);
                    ((api.java.nio.channels.DatagramChannel) o0).connect(arg1);
                    return;
            }
        }
    }

    /** i(I)[B */
    public static Object i(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Client) self).b;
                    o0 = ((api.java.nio.channels.SelectionKey) o0).channel();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.channels.DatagramChannel.class);
                    oA1 = new byte[arg1];
                    o1 = ((api.x8.Client) self).b;
                    i2 = 1;
                    ((api.java.nio.channels.SelectionKey) o1).interestOps(i2);
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    try {
                        o2 = ((api.x8.Client) self).b;
                        i2 = ((api.java.nio.channels.SelectionKey) o2).isReadable();
                        if (i2 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.x8.Client) self).b;
                        l3 = ((api.x8.Client) self).a;
                        api.x8.Client.a(o2, l3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    oA1 = caughtError;
                    block = 11; continue;
                case 6:
                    o2 = ((api.x8.Client) self).b;
                    i2 = ((api.java.nio.channels.SelectionKey) o2).isValid();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.x8.Client) self).b;
                    ((api.java.nio.channels.SelectionKey) o2).interestOps(i1);
                case 8:
                    o2 = api.java.nio.ByteBuffer.wrap(oA1);
                    i2 = ((api.java.nio.channels.DatagramChannel) o0).read(o2);
                    l2 = (long) i2;
                    l4 = 0L;
                    i4 = Long.compare(l2, l4);
                    if (i4 <= 0) { block = 10; continue; }
                case 9:
                    i2 = (int) l2;
                    o3 = new byte[i2];
                    api.java.lang.System.arraycopy(oA1, i1, o3, i1, i2);
                    oA1 = ((api.java.nio.channels.DatagramChannel) o0).socket();
                    oA1 = ((api.java.net.DatagramSocket) oA1).getLocalSocketAddress();
                    o0 = ((api.java.nio.channels.DatagramChannel) o0).socket();
                    o0 = ((api.java.net.DatagramSocket) o0).getRemoteSocketAddress();
                    o1 = "UDP read";
                    api.x8.Client.c(o1, oA1, o0, o3);
                    return o3;
                case 10:
                    oA1 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) oA1).$init();
                    throw (Throwable) oA1;
                case 11:
                    o0 = ((api.x8.Client) self).b;
                    i0 = ((api.java.nio.channels.SelectionKey) o0).isValid();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.x8.Client) self).b;
                    ((api.java.nio.channels.SelectionKey) o0).interestOps(i1);
                case 13:
                    throw (Throwable) oA1;
            }
        }
    }

    /** j([B)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.x8.Client) self).b;
        o0 = ((api.java.nio.channels.SelectionKey) o0).channel();
        o0 = bridge.Runtime.cast(o0, api.java.nio.channels.DatagramChannel.class);
        o1 = ((api.java.nio.channels.DatagramChannel) o0).socket();
        o1 = ((api.java.net.DatagramSocket) o1).getLocalSocketAddress();
        o2 = ((api.java.nio.channels.DatagramChannel) o0).socket();
        o2 = ((api.java.net.DatagramSocket) o2).getRemoteSocketAddress();
        o3 = "UDP write";
        api.x8.Client.c(o3, o1, o2, arg1);
        arg1 = api.java.nio.ByteBuffer.wrap(arg1);
        ((api.java.nio.channels.DatagramChannel) o0).write(arg1);
        return;
    }
}
