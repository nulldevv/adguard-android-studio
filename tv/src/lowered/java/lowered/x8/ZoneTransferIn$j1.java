package lowered.x8;

/** ZoneTransferIn.java (x8.j1) */
public final class ZoneTransferIn$j1 {
    /** Lx8/j0; */
    public Object a;
    public int b;
    public int c;
    public long d;
    public boolean e;
    /** Lx8/j1$c; */
    public Object f;
    /** Ljava/net/SocketAddress; */
    public Object g;
    /** Ljava/net/SocketAddress; */
    public Object h;
    /** Lx8/O0; */
    public Object i;
    /** Lx8/R0$a; */
    public Object j;
    public long k;
    public int l;
    public long m;
    public long n;
    /** Lx8/v0; */
    public Object o;
    public int p;

    /** <init>(Lx8/j0;IJZLjava/net/SocketAddress;Lx8/R0;)V */
    public static void initialize(Object self, Object arg1, int arg2, long arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object oA2 = null;
        int iA1 = 0, iA6 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    l0 = 900000L;
                    ((api.x8.ZoneTransferIn$j1) self).k = l0;
                    ((api.x8.ZoneTransferIn$j1) self).h = arg5;
                    iA6 = ((api.x8.Name) arg1).q();
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    ((api.x8.ZoneTransferIn$j1) self).a = arg1;
                    block = 3; continue;
                case 2:
                    try {
                        arg5 = api.x8.Name.m;
                        arg1 = api.x8.Name.i(arg1, arg5);
                        ((api.x8.ZoneTransferIn$j1) self).a = arg1;
                    } catch (caught.x8.NameTooLongException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.x8.ZoneTransferIn$j1) self).b = arg2;
                    iA1 = 1;
                    ((api.x8.ZoneTransferIn$j1) self).c = iA1;
                    ((api.x8.ZoneTransferIn$j1) self).d = arg3;
                    ((api.x8.ZoneTransferIn$j1) self).e = arg4;
                    iA1 = 0;
                    arg1 = null;
                    ((api.x8.ZoneTransferIn$j1) self).l = iA1;
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "ZoneTransferIn: name too long";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Lx8/v0;)J */
    public static long a(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = api.x8.ZoneTransferIn$j1.h(arg1);
        return l0;
    }

    /** h(Lx8/v0;)J */
    public static long h(Object arg1) throws Throwable {
        long l0 = 0L;
        arg1 = bridge.Runtime.cast(arg1, api.x8.SOARecord.class);
        l0 = ((api.x8.SOARecord) arg1).J();
        return l0;
    }

    /** j(Lx8/j0;Ljava/net/SocketAddress;Lx8/R0;)Lx8/j1; */
    public static Object j(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i5 = 0;
        long l3 = 0L;
        o8 = api.x8.ZoneTransferIn$j1.$allocate();
        l3 = 0L;
        i5 = 0;
        o5 = null;
        i2 = 252;
        o0 = o8;
        o1 = arg1;
        o6 = arg2;
        o7 = arg3;
        ((api.x8.ZoneTransferIn$j1) o0).$init(o1, i2, l3, i5, o6, o7);
        return o8;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.x8.ZoneTransferIn$j1) self).i;
                        if (o0 == null) { block = 2; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        ((api.x8.Client) o0).b();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.x8.ZoneTransferIn$j1) self).p();
                case 1:
                    i0 = ((api.x8.ZoneTransferIn$j1) self).l;
                    i1 = 7;
                    if (i0 == i1) { block = 18; continue; }
                case 2:
                    o0 = ((api.x8.ZoneTransferIn$j1) self).i;
                    o0 = ((api.x8.TCPClient) o0).g();
                    o0 = ((api.x8.ZoneTransferIn$j1) self).l(o0);
                    o2 = ((api.x8.Message) o0).b();
                    i2 = ((api.x8.Header) o2).g();
                    i2 = 1;
                    o2 = ((api.x8.Message) o0).f(i2);
                    i3 = ((api.x8.ZoneTransferIn$j1) self).l;
                    if (i3 != 0) { block = 14; continue; }
                case 3:
                    i3 = ((api.x8.Message) o0).e();
                    i4 = 251;
                    if (i3 == 0) { block = 8; continue; }
                case 4:
                    i5 = ((api.x8.ZoneTransferIn$j1) self).b;
                    if (i5 != i4) { block = 7; continue; }
                case 5:
                    i5 = 4;
                    if (i3 != i5) { block = 7; continue; }
                case 6:
                    ((api.x8.ZoneTransferIn$j1) self).e();
                    ((api.x8.ZoneTransferIn$j1) self).c();
                    return;
                case 7:
                    o3 = api.x8.Rcode.b(i3);
                    ((api.x8.ZoneTransferIn$j1) self).d(o3);
                case 8:
                    o0 = ((api.x8.Message) o0).d();
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    i0 = ((api.x8.Record) o0).s();
                    i3 = ((api.x8.ZoneTransferIn$j1) self).b;
                    if (i0 == i3) { block = 11; continue; }
                case 10:
                    o0 = "invalid question section";
                    ((api.x8.ZoneTransferIn$j1) self).d(o0);
                case 11:
                    i0 = java.lang.reflect.Array.getLength(o2);
                    if (i0 != 0) { block = 14; continue; }
                case 12:
                    i0 = ((api.x8.ZoneTransferIn$j1) self).b;
                    if (i0 != i4) { block = 14; continue; }
                case 13:
                    ((api.x8.ZoneTransferIn$j1) self).e();
                    ((api.x8.ZoneTransferIn$j1) self).c();
                    return;
                case 14:
                    i0 = 0;
                    o0 = null;
                case 15:
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i0 >= i3) { block = 17; continue; }
                case 16:
                    o3 = ((Object[]) o2)[i0];
                    ((api.x8.ZoneTransferIn$j1) self).m(o3);
                    i0 = i0 + 1;
                    block = 15; continue;
                case 17:
                    i0 = ((api.x8.ZoneTransferIn$j1) self).l;
                    block = 1; continue;
                case 18:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.x8.ZoneTransferException.$allocate();
        ((api.x8.ZoneTransferException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.ZoneTransferIn$j1) self).e;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "server doesn\'t support IXFR";
                    ((api.x8.ZoneTransferIn$j1) self).d(o0);
                case 2:
                    o0 = "falling back to AXFR";
                    ((api.x8.ZoneTransferIn$j1) self).i(o0);
                    i0 = 252;
                    ((api.x8.ZoneTransferIn$j1) self).b = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.x8.ZoneTransferIn$j1) self).l = i0;
                    return;
            }
        }
    }

    /** f()Ljava/util/List; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.x8.ZoneTransferIn$j1) self).g();
        o0 = api.x8.ZoneTransferIn$a.f(o0);
        return o0;
    }

    /** g()Lx8/j1$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.ZoneTransferIn$j1) self).f;
                    i1 = (o0 instanceof api.x8.ZoneTransferIn$a ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.x8.ZoneTransferIn$a.class);
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "ZoneTransferIn used callback interface";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "verbose";
                    i0 = api.x8.Options.a(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.System.out;
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = ((api.x8.ZoneTransferIn$j1) self).a;
                    ((api.java.lang.StringBuffer) o1).append$2(o2);
                    o2 = ": ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(arg1);
                case 2:
                    return;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    l2 = ((api.x8.ZoneTransferIn$j1) self).k;
                    l0 = l0 + l2;
                    o2 = api.x8.TCPClient.$allocate();
                    ((api.x8.TCPClient) o2).$init(l0);
                    ((api.x8.ZoneTransferIn$j1) self).i = o2;
                    o0 = ((api.x8.ZoneTransferIn$j1) self).g;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.x8.TCPClient) o2).e(o0);
                case 2:
                    o0 = ((api.x8.ZoneTransferIn$j1) self).i;
                    o1 = ((api.x8.ZoneTransferIn$j1) self).h;
                    ((api.x8.TCPClient) o0).f(o1);
                    return;
            }
        }
    }

    /** l([B)Lx8/X; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.x8.Message.$allocate();
                        ((api.x8.Message) o0).$init(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    arg1 = caughtError;
                    i0 = (arg1 instanceof api.x8.WireParseException ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.x8.WireParseException.class);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "Error parsing message";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m(Lx8/v0;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L, l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Record) arg1).s();
                    i1 = ((api.x8.ZoneTransferIn$j1) self).l;
                    i2 = 2;
                    i3 = 1;
                    i4 = 251;
                    i5 = 7;
                    i6 = 6;
                    switch (i1) {
                        case 0: block = 26; continue;
                        case 1: block = 20; continue;
                        case 2: block = 19; continue;
                        case 3: block = 16; continue;
                        case 4: block = 15; continue;
                        case 5: block = 8; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    arg1 = "invalid state";
                    ((api.x8.ZoneTransferIn$j1) self).d(arg1);
                    block = 32; continue;
                case 2:
                    arg1 = "extra data";
                    ((api.x8.ZoneTransferIn$j1) self).d(arg1);
                    block = 32; continue;
                case 3:
                    if (i0 != i3) { block = 6; continue; }
                case 4:
                    i1 = ((api.x8.Record) arg1).l();
                    i2 = ((api.x8.ZoneTransferIn$j1) self).c;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    block = 32; continue;
                case 6:
                    o1 = ((api.x8.ZoneTransferIn$j1) self).f;
                    ((api.x8.ZoneTransferIn$c) o1).e(arg1);
                    if (i0 != i6) { block = 32; continue; }
                case 7:
                    ((api.x8.ZoneTransferIn$j1) self).l = i5;
                    block = 32; continue;
                case 8:
                    if (i0 != i6) { block = 14; continue; }
                case 9:
                    l0 = api.x8.ZoneTransferIn$j1.h(arg1);
                    l3 = ((api.x8.ZoneTransferIn$j1) self).m;
                    i3 = Long.compare(l0, l3);
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    ((api.x8.ZoneTransferIn$j1) self).l = i5;
                    block = 32; continue;
                case 11:
                    l3 = ((api.x8.ZoneTransferIn$j1) self).n;
                    i3 = Long.compare(l0, l3);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o2 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o2).$init();
                    o3 = "IXFR out of sync: expected serial ";
                    ((api.java.lang.StringBuffer) o2).append(o3);
                    l3 = ((api.x8.ZoneTransferIn$j1) self).n;
                    ((api.java.lang.StringBuffer) o2).append(l3);
                    o3 = " , got ";
                    ((api.java.lang.StringBuffer) o2).append(o3);
                    ((api.java.lang.StringBuffer) o2).append(l0);
                    o0 = ((api.java.lang.StringBuffer) o2).$toString();
                    ((api.x8.ZoneTransferIn$j1) self).d(o0);
                    block = 14; continue;
                case 13:
                    ((api.x8.ZoneTransferIn$j1) self).l = i2;
                    ((api.x8.ZoneTransferIn$j1) self).m(arg1);
                    return;
                case 14:
                    o0 = ((api.x8.ZoneTransferIn$j1) self).f;
                    ((api.x8.ZoneTransferIn$c) o0).e(arg1);
                    block = 32; continue;
                case 15:
                    o0 = ((api.x8.ZoneTransferIn$j1) self).f;
                    ((api.x8.ZoneTransferIn$c) o0).a(arg1);
                    iA1 = 5;
                    ((api.x8.ZoneTransferIn$j1) self).l = iA1;
                    block = 32; continue;
                case 16:
                    if (i0 != i6) { block = 18; continue; }
                case 17:
                    l0 = api.x8.ZoneTransferIn$j1.h(arg1);
                    ((api.x8.ZoneTransferIn$j1) self).n = l0;
                    i0 = 4;
                    ((api.x8.ZoneTransferIn$j1) self).l = i0;
                    ((api.x8.ZoneTransferIn$j1) self).m(arg1);
                    return;
                case 18:
                    o0 = ((api.x8.ZoneTransferIn$j1) self).f;
                    ((api.x8.ZoneTransferIn$c) o0).e(arg1);
                    block = 32; continue;
                case 19:
                    o0 = ((api.x8.ZoneTransferIn$j1) self).f;
                    ((api.x8.ZoneTransferIn$c) o0).d(arg1);
                    iA1 = 3;
                    ((api.x8.ZoneTransferIn$j1) self).l = iA1;
                    block = 32; continue;
                case 20:
                    i1 = ((api.x8.ZoneTransferIn$j1) self).b;
                    if (i1 != i4) { block = 24; continue; }
                case 21:
                    if (i0 != i6) { block = 24; continue; }
                case 22:
                    l0 = api.x8.ZoneTransferIn$j1.h(arg1);
                    l7 = ((api.x8.ZoneTransferIn$j1) self).d;
                    i0 = Long.compare(l0, l7);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    ((api.x8.ZoneTransferIn$j1) self).p = i4;
                    o0 = ((api.x8.ZoneTransferIn$j1) self).f;
                    ((api.x8.ZoneTransferIn$c) o0).c();
                    o0 = "got incremental response";
                    ((api.x8.ZoneTransferIn$j1) self).i(o0);
                    ((api.x8.ZoneTransferIn$j1) self).l = i2;
                    block = 25; continue;
                case 24:
                    i0 = 252;
                    ((api.x8.ZoneTransferIn$j1) self).p = i0;
                    o0 = ((api.x8.ZoneTransferIn$j1) self).f;
                    ((api.x8.ZoneTransferIn$c) o0).b();
                    o0 = ((api.x8.ZoneTransferIn$j1) self).f;
                    o1 = ((api.x8.ZoneTransferIn$j1) self).o;
                    ((api.x8.ZoneTransferIn$c) o0).e(o1);
                    o0 = "got nonincremental response";
                    ((api.x8.ZoneTransferIn$j1) self).i(o0);
                    ((api.x8.ZoneTransferIn$j1) self).l = i6;
                case 25:
                    ((api.x8.ZoneTransferIn$j1) self).m(arg1);
                    return;
                case 26:
                    if (i0 == i6) { block = 28; continue; }
                case 27:
                    o0 = "missing initial SOA";
                    ((api.x8.ZoneTransferIn$j1) self).d(o0);
                case 28:
                    ((api.x8.ZoneTransferIn$j1) self).o = arg1;
                    l0 = api.x8.ZoneTransferIn$j1.h(arg1);
                    ((api.x8.ZoneTransferIn$j1) self).m = l0;
                    iA1 = ((api.x8.ZoneTransferIn$j1) self).b;
                    if (iA1 != i4) { block = 31; continue; }
                case 29:
                    l6 = ((api.x8.ZoneTransferIn$j1) self).d;
                    iA1 = api.x8.Serial.a(l0, l6);
                    if (iA1 > 0) { block = 31; continue; }
                case 30:
                    arg1 = "up to date";
                    ((api.x8.ZoneTransferIn$j1) self).i(arg1);
                    ((api.x8.ZoneTransferIn$j1) self).l = i5;
                    block = 32; continue;
                case 31:
                    ((api.x8.ZoneTransferIn$j1) self).l = i3;
                case 32:
                    return;
            }
        }
    }

    /** n()Ljava/util/List; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.ZoneTransferIn$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.x8.ZoneTransferIn$a) o0).$init(o1);
                    ((api.x8.ZoneTransferIn$j1) self).o(o0);
                    o1 = api.x8.ZoneTransferIn$a.f(o0);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.x8.ZoneTransferIn$a.f(o0);
                    return o0;
                case 2:
                    o0 = api.x8.ZoneTransferIn$a.g(o0);
                    return o0;
            }
        }
    }

    /** o(Lx8/j1$c;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.x8.ZoneTransferIn$j1) self).f = arg1;
                case 1:
                    try {
                        ((api.x8.ZoneTransferIn$j1) self).k();
                        ((api.x8.ZoneTransferIn$j1) self).c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.x8.ZoneTransferIn$j1) self).b();
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.x8.ZoneTransferIn$j1) self).b();
                    throw (Throwable) arg1;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l7 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.x8.ZoneTransferIn$j1) o0).a;
                    i2 = ((api.x8.ZoneTransferIn$j1) o0).b;
                    i3 = ((api.x8.ZoneTransferIn$j1) o0).c;
                    o1 = api.x8.Record.t(o1, i2, i3);
                    o2 = api.x8.Message.$allocate();
                    ((api.x8.Message) o2).$init();
                    o3 = ((api.x8.Message) o2).b();
                    i4 = 0;
                    o4 = null;
                    ((api.x8.Header) o3).n(i4);
                    ((api.x8.Message) o2).a(o1, i4);
                    i1 = ((api.x8.ZoneTransferIn$j1) o0).b;
                    i3 = 251;
                    if (i1 != i3) { block = 2; continue; }
                case 1:
                    o1 = api.x8.SOARecord.$allocate();
                    o4 = o1;
                    o5 = ((api.x8.ZoneTransferIn$j1) o0).a;
                    i6 = ((api.x8.ZoneTransferIn$j1) o0).c;
                    o10 = api.x8.Name.m;
                    o9 = o10;
                    l11 = ((api.x8.ZoneTransferIn$j1) o0).d;
                    l17 = 0L;
                    l19 = 0L;
                    l7 = 0L;
                    l13 = 0L;
                    l15 = 0L;
                    ((api.x8.SOARecord) o4).$init(o5, i6, l7, o9, o10, l11, l13, l15, l17, l19);
                    i3 = 2;
                    ((api.x8.Message) o2).a(o1, i3);
                case 2:
                    i1 = 65535;
                    o1 = ((api.x8.Message) o2).q(i1);
                    o2 = ((api.x8.ZoneTransferIn$j1) o0).i;
                    ((api.x8.TCPClient) o2).h(o1);
                    return;
            }
        }
    }

    /** q(Ljava/net/SocketAddress;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.x8.ZoneTransferIn$j1) self).g = arg1;
        return;
    }

    /** r(I)V */
    public static void r(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    l0 = 1000L;
                    l2 = (long) arg1;
                    l2 = l2 * l0;
                    ((api.x8.ZoneTransferIn$j1) self).k = l2;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "timeout cannot be negative";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }
}
