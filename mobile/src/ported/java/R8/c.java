package R8;

/** BufferedChannel.kt */
public final class c {
    public static final R8.j a;
    public static final int b;
    public static final int c;
    public static final U8.F d;
    public static final U8.F e;
    public static final U8.F f;
    public static final U8.F g;
    public static final U8.F h;
    public static final U8.F i;
    public static final U8.F j;
    public static final U8.F k;
    public static final U8.F l;
    public static final U8.F m;
    public static final U8.F n;
    public static final U8.F o;
    public static final U8.F p;
    public static final U8.F q;
    public static final U8.F r;
    public static final U8.F s;

    private c() {}

    static {
        R8.j item = new R8.j(-1L, (R8.j) null, (R8.b) null, 0);
        a = item;
        int value = U8.G.g("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, (Object) null);
        b = value;
        int value2 = U8.G.g("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, (Object) null);
        c = value2;
        U8.F item2 = new U8.F("BUFFERED");
        d = item2;
        U8.F item3 = new U8.F("SHOULD_BUFFER");
        e = item3;
        U8.F item4 = new U8.F("S_RESUMING_BY_RCV");
        f = item4;
        U8.F item5 = new U8.F("RESUMING_BY_EB");
        g = item5;
        U8.F item6 = new U8.F("POISONED");
        h = item6;
        U8.F item7 = new U8.F("DONE_RCV");
        i = item7;
        U8.F item8 = new U8.F("INTERRUPTED_SEND");
        j = item8;
        U8.F item9 = new U8.F("INTERRUPTED_RCV");
        k = item9;
        U8.F item10 = new U8.F("CHANNEL_CLOSED");
        l = item10;
        U8.F item11 = new U8.F("SUSPEND");
        m = item11;
        U8.F item12 = new U8.F("SUSPEND_NO_WAITER");
        n = item12;
        U8.F item13 = new U8.F("FAILED");
        o = item13;
        U8.F item14 = new U8.F("NO_RECEIVE_RESULT");
        p = item14;
        U8.F item15 = new U8.F("CLOSE_HANDLER_CLOSED");
        q = item15;
        U8.F item16 = new U8.F("CLOSE_HANDLER_INVOKED");
        r = item16;
        U8.F item17 = new U8.F("NO_CLOSE_CAUSE");
        s = item17;
    }

    public static final long A(int value) {
        if (value == 0) {
            return 0L;
        }
        if (value == 0x7fffffff) {
            return 9223372036854775807L;
        }
        long value2 = (long) value;
        return value2;
    }

    public static final boolean B(P8.l item, Object object, kotlin.jvm.functions.Function1 function1) {
        Object object2 = item.e(object, (Object) null, function1);
        if (object2 == null) {
            return false;
        }
        item.o(object2);
        return true;
    }

    public static boolean C(P8.l item, Object object, kotlin.jvm.functions.Function1 function1, int value, Object object2) {
        int value2 = (value & 2);
        if (value2 == 0) {
            return R8.c.B(item, object, function1);
        }
        return R8.c.B(item, object, (kotlin.jvm.functions.Function1) null);
    }

    public static final long a(long value, boolean flag) {
        return R8.c.v(value, flag);
    }

    public static final long b(long value, int value2) {
        return R8.c.w(value, value2);
    }

    public static final R8.j c(long value, R8.j item) {
        return R8.c.x(value, item);
    }

    public static final U8.F d() {
        return R8.c.q;
    }

    public static final U8.F e() {
        return R8.c.r;
    }

    public static final U8.F f() {
        return R8.c.i;
    }

    public static final int g() {
        return R8.c.c;
    }

    public static final U8.F h() {
        return R8.c.o;
    }

    public static final U8.F i() {
        return R8.c.k;
    }

    public static final U8.F j() {
        return R8.c.j;
    }

    public static final U8.F k() {
        return R8.c.e;
    }

    public static final U8.F l() {
        return R8.c.s;
    }

    public static final U8.F m() {
        return R8.c.p;
    }

    public static final R8.j n() {
        return R8.c.a;
    }

    public static final U8.F o() {
        return R8.c.h;
    }

    public static final U8.F p() {
        return R8.c.g;
    }

    public static final U8.F q() {
        return R8.c.f;
    }

    public static final U8.F r() {
        return R8.c.m;
    }

    public static final U8.F s() {
        return R8.c.n;
    }

    public static final long t(int value) {
        return R8.c.A(value);
    }

    public static final boolean u(P8.l item, Object object, kotlin.jvm.functions.Function1 function1) {
        return R8.c.B(item, object, function1);
    }

    public static final long v(long value, boolean flag) {
        if (!flag) {
            return (0L + value);
        }
        return (4611686018427387904L + value);
    }

    public static final long w(long value, int value2) {
        long value3 = (long) value2;
        long value4 = (value3 << 60);
        return (value4 + value);
    }

    public static final R8.j x(long value, R8.j item) {
        R8.b item2 = item.u();
        R8.j item3 = new R8.j(value, item, item2, 0);
        return item3;
    }

    public static final A7.f y() {
        R8.c$a item = R8.c$a.e;
        return item;
    }

    public static final U8.F z() {
        return R8.c.l;
    }
}
