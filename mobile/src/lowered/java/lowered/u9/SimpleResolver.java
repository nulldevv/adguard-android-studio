package lowered.u9;

/** SimpleResolver.java (u9.L0) */
public final class SimpleResolver {
    public static String g;
    public static int h;
    /** Ljava/net/InetSocketAddress; */
    public Object a;
    /** Ljava/net/InetSocketAddress; */
    public Object b;
    public boolean c;
    public boolean d;
    /** Lu9/l0; */
    public Object e;
    public long f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.u9.SimpleResolver) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    l0 = 10000L;
                    ((api.u9.SimpleResolver) self).f = l0;
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    arg1 = api.u9.ResolverConfig.p();
                    arg1 = ((api.u9.ResolverConfig) arg1).u();
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.u9.SimpleResolver.g;
                case 3:
                    o0 = "0";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.java.net.InetAddress.getLocalHost();
                    block = 6; continue;
                case 5:
                    arg1 = api.java.net.InetAddress.getByName(arg1);
                case 6:
                    o0 = api.java.net.InetSocketAddress.$allocate();
                    i1 = 53;
                    ((api.java.net.InetSocketAddress) o0).$init$2(arg1, i1);
                    ((api.u9.SimpleResolver) self).a = o0;
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.u9.SimpleResolver) self).c(arg1, i0);
        return;
    }

    /** b(Lu9/X;Lu9/A0;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.java.lang.Integer.$allocate();
                        i1 = api.u9.SimpleResolver.h;
                        i2 = i1 + 1;
                        api.u9.SimpleResolver.h = i2;
                        ((api.java.lang.Integer) o0).$init(i1);
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    o1 = ((api.u9.Message) arg1).d();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.u9.Record) o1).n();
                    o1 = ((api.u9.Name) o1).$toString();
                    block = 5; continue;
                case 4:
                    o1 = "(none)";
                case 5:
                    o2 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o2).$init();
                    o3 = ((api.java.lang.Object) self).$getClass();
                    ((api.java.lang.StringBuffer) o2).append$2(o3);
                    o3 = ": ";
                    ((api.java.lang.StringBuffer) o2).append(o3);
                    ((api.java.lang.StringBuffer) o2).append(o1);
                    o1 = ((api.java.lang.StringBuffer) o2).$toString();
                    o2 = api.u9.ResolveThread.$allocate();
                    ((api.u9.ResolveThread) o2).$init(self, arg1, o0, arg2);
                    ((api.java.lang.Thread) o2).setName(o1);
                    iA1 = 1;
                    ((api.java.lang.Thread) o2).setDaemon(iA1);
                    ((api.java.lang.Thread) o2).start();
                    return o0;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(II)V */
    public static void c(Object self, int arg1, int arg2) throws Throwable {
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        l0 = (long) arg1;
        l2 = 1000L;
        l0 = l0 * l2;
        lA1 = (long) arg2;
        l0 = l0 + lA1;
        ((api.u9.SimpleResolver) self).f = l0;
        return;
    }

    /** d(Lu9/X;)Lu9/X; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "verbose";
                    i1 = api.u9.Options.a(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.System.err;
                    o2 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o2).$init();
                    o3 = "Sending to ";
                    ((api.java.lang.StringBuffer) o2).append(o3);
                    o3 = ((api.u9.SimpleResolver) self).a;
                    o3 = ((api.java.net.InetSocketAddress) o3).getAddress();
                    o3 = ((api.java.net.InetAddress) o3).getHostAddress();
                    ((api.java.lang.StringBuffer) o2).append(o3);
                    o3 = ":";
                    ((api.java.lang.StringBuffer) o2).append(o3);
                    o3 = ((api.u9.SimpleResolver) self).a;
                    i3 = ((api.java.net.InetSocketAddress) o3).getPort();
                    ((api.java.lang.StringBuffer) o2).append$2(i3);
                    o2 = ((api.java.lang.StringBuffer) o2).$toString();
                    ((api.java.io.PrintStream) o1).println(o2);
                case 2:
                    o1 = ((api.u9.Message) arg1).b();
                    i1 = ((api.u9.Header) o1).f();
                    if (i1 != 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.u9.Message) arg1).d();
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i1 = ((api.u9.Record) o1).r();
                    i2 = 252;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    arg1 = ((api.u9.SimpleResolver) self).i(arg1);
                    return arg1;
                case 6:
                    arg1 = ((api.u9.Message) arg1).$clone();
                    arg1 = bridge.Runtime.cast(arg1, api.u9.Message.class);
                    ((api.u9.SimpleResolver) self).e(arg1);
                    i1 = 65535;
                    o1 = ((api.u9.Message) arg1).q(i1);
                    i8 = ((api.u9.SimpleResolver) self).g(arg1);
                    l2 = api.java.lang.System.currentTimeMillis();
                    l4 = ((api.u9.SimpleResolver) self).f;
                    l9 = l2 + l4;
                    i11 = 0;
                    o11 = null;
                    i2 = i11;
                case 7:
                    i3 = ((api.u9.SimpleResolver) self).c;
                    i12 = 1;
                    if (i3 != 0) { block = 11; continue; }
                case 8:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    if (i3 <= i8) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i13 = i2;
                    block = 12; continue;
                case 11:
                    i13 = i12;
                case 12:
                    if (i13 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.u9.SimpleResolver) self).b;
                    o3 = ((api.u9.SimpleResolver) self).a;
                    o2 = api.u9.TCPClient.i(o2, o3, o1, l9);
                    block = 15; continue;
                case 14:
                    o2 = ((api.u9.SimpleResolver) self).b;
                    o3 = ((api.u9.SimpleResolver) self).a;
                    o4 = o1;
                    i5 = i8;
                    l6 = l9;
                    o2 = api.u9.UDPClient$b1.k(o2, o3, o4, i5, l6);
                case 15:
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = 12;
                    if (i3 < i4) { block = 27; continue; }
                case 16:
                    i3 = ((byte[]) o2)[i11];
                    i3 = i3 & 255;
                    i3 = i3 << 8;
                    i4 = ((byte[]) o2)[i12];
                    i4 = i4 & 255;
                    i3 = i3 + i4;
                    o4 = ((api.u9.Message) arg1).b();
                    i4 = ((api.u9.Header) o4).e();
                    if (i3 == i4) { block = 22; continue; }
                case 17:
                    o2 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o2).$init();
                    o5 = "invalid message id: expected ";
                    ((api.java.lang.StringBuffer) o2).append(o5);
                    ((api.java.lang.StringBuffer) o2).append$2(i4);
                    o4 = "; got id ";
                    ((api.java.lang.StringBuffer) o2).append(o4);
                    ((api.java.lang.StringBuffer) o2).append$2(i3);
                    o2 = ((api.java.lang.StringBuffer) o2).$toString();
                    if (i13 != 0) { block = 21; continue; }
                case 18:
                    i3 = api.u9.Options.a(o0);
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    o3 = api.java.lang.System.err;
                    ((api.java.io.PrintStream) o3).println(o2);
                case 20:
                    i2 = i13;
                    block = 7; continue;
                case 21:
                    arg1 = api.u9.WireParseException.$allocate();
                    ((api.u9.WireParseException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 22:
                    o3 = ((api.u9.SimpleResolver) self).h(o2);
                    i4 = 0;
                    o4 = null;
                    ((api.u9.SimpleResolver) self).j(arg1, o3, o2, o4);
                    if (i13 != 0) { block = 26; continue; }
                case 23:
                    i2 = ((api.u9.SimpleResolver) self).d;
                    if (i2 != 0) { block = 26; continue; }
                case 24:
                    o2 = ((api.u9.Message) o3).b();
                    i4 = 6;
                    i2 = ((api.u9.Header) o2).c(i4);
                    if (i2 == 0) { block = 26; continue; }
                case 25:
                    i2 = i12;
                    block = 7; continue;
                case 26:
                    return o3;
                case 27:
                    arg1 = api.u9.WireParseException.$allocate();
                    o0 = "invalid DNS header - too short";
                    ((api.u9.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Lu9/X;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u9.SimpleResolver) self).e;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.u9.Message) arg1).c();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.u9.SimpleResolver) self).e;
                    i1 = 3;
                    ((api.u9.Message) arg1).a(o0, i1);
                case 4:
                    return;
            }
        }
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.u9.SimpleResolver) self).f;
        return l0;
    }

    /** g(Lu9/X;)I */
    public static int g(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.u9.Message) arg1).c();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 512;
                    return iA1;
                case 2:
                    iA1 = ((api.u9.OPTRecord) arg1).K();
                    return iA1;
            }
        }
    }

    /** h([B)Lu9/X; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.u9.Message.$allocate();
                        ((api.u9.Message) o0).$init(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    arg1 = caughtError;
                    o0 = "verbose";
                    i0 = api.u9.Options.a(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                case 4:
                    i0 = (arg1 instanceof api.u9.WireParseException ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.u9.WireParseException.$allocate();
                    o0 = "Error parsing message";
                    ((api.u9.WireParseException) arg1).$init(o0);
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.u9.WireParseException.class);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Lu9/X;)Lu9/X; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u9.Message) arg1).d();
                    o0 = ((api.u9.Record) o0).n();
                    o1 = ((api.u9.SimpleResolver) self).a;
                    i2 = 0;
                    o2 = null;
                    o0 = api.u9.ZoneTransferIn$j1.j(o0, o1, o2);
                    l1 = ((api.u9.SimpleResolver) self).f();
                    l3 = 1000L;
                    l1 = l1 / l3;
                    i1 = (int) l1;
                    ((api.u9.ZoneTransferIn$j1) o0).r(i1);
                    o1 = ((api.u9.SimpleResolver) self).b;
                    ((api.u9.ZoneTransferIn$j1) o0).q(o1);
                case 1:
                    try {
                        ((api.u9.ZoneTransferIn$j1) o0).n();
                    } catch (caught.u9.ZoneTransferException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    o0 = ((api.u9.ZoneTransferIn$j1) o0).f();
                    o1 = api.u9.Message.$allocate();
                    o2 = ((api.u9.Message) arg1).b();
                    i2 = ((api.u9.Header) o2).e();
                    ((api.u9.Message) o1).$init(i2);
                    o2 = ((api.u9.Message) o1).b();
                    i3 = 5;
                    ((api.u9.Header) o2).l(i3);
                    o2 = ((api.u9.Message) o1).b();
                    i3 = 0;
                    o3 = null;
                    ((api.u9.Header) o2).l(i3);
                    arg1 = ((api.u9.Message) arg1).d();
                    ((api.u9.Message) o1).a(arg1, i3);
                    arg1 = ((api.java.util.List) o0).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.u9.Record.class);
                    i2 = 1;
                    ((api.u9.Message) o1).a(o0, i2);
                    block = 3; continue;
                case 5:
                    return o1;
                case 6:
                    arg1 = caughtError;
                    o0 = api.u9.WireParseException.$allocate();
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.u9.WireParseException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** j(Lu9/X;Lu9/X;[BLu9/R0;)V */
    public static void j(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        return;
    }
}
