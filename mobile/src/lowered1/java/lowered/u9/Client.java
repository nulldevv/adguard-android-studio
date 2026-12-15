package lowered.u9;

/** Client.java (u9.k) */
public final class Client {
    public long a;
    /** Ljava/nio/channels/SelectionKey; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Ljava/nio/channels/SelectableChannel;J)V */
    public static void initialize(Object self, Object arg1, long arg2) throws Throwable {
        Object oA2 = null, oA3 = null;
        int iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.u9.Client) self).a = arg2;
                case 1:
                    try {
                        oA2 = api.java.nio.channels.Selector.open();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    iA3 = 0;
                    oA3 = null;
                case 3:
                    try {
                        ((api.java.nio.channels.SelectableChannel) arg1).configureBlocking(iA3);
                        iA3 = 1;
                        oA3 = ((api.java.nio.channels.SelectableChannel) arg1).register(oA2, iA3);
                        ((api.u9.Client) self).b = oA3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return;
                case 5:
                    oA3 = caughtError;
                    block = 7; continue;
                case 6:
                    oA3 = caughtError;
                    iA2 = 0;
                    oA2 = null;
                case 7:
                    if (oA2 == null) { block = 9; continue; }
                case 8:
                    ((api.java.nio.channels.Selector) oA2).close();
                case 9:
                    ((api.java.nio.channels.spi.AbstractInterruptibleChannel) arg1).close();
                    throw (Throwable) oA3;
            }
        }
    }

    /** a(Ljava/nio/channels/SelectionKey;J)V */
    public static void a(Object arg1, long arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    arg2 = arg2 - l0;
                    l0 = 0L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.nio.channels.SelectionKey) arg1).selector();
                    iA0 = ((api.java.nio.channels.Selector) arg1).select(arg2);
                    block = 4; continue;
                case 2:
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.java.nio.channels.SelectionKey) arg1).selector();
                    iA0 = ((api.java.nio.channels.Selector) arg1).selectNow();
                case 4:
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    arg1 = api.java.net.SocketTimeoutException.$allocate();
                    ((api.java.net.SocketTimeoutException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/net/SocketAddress;Ljava/net/SocketAddress;[B)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "verbosemsg";
                    iA1 = api.u9.Options.a(arg2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.System.err;
                    arg1 = api.w9.d.a(arg1, arg4);
                    ((api.java.io.PrintStream) arg2).println(arg1);
                case 2:
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u9.Client) self).b;
        o0 = ((api.java.nio.channels.SelectionKey) o0).selector();
        ((api.java.nio.channels.Selector) o0).close();
        o0 = ((api.u9.Client) self).b;
        o0 = ((api.java.nio.channels.SelectionKey) o0).channel();
        ((api.java.nio.channels.spi.AbstractInterruptibleChannel) o0).close();
        return;
    }
}
