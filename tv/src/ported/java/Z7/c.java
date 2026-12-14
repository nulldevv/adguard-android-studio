package Z7;

/** BufferedChannel.kt */
public final class c {
    public static final Z7.j a;
    public static final int b;
    public static final int c;
    public static final c8.F d;
    public static final c8.F e;
    public static final c8.F f;
    public static final c8.F g;
    public static final c8.F h;
    public static final c8.F i;
    public static final c8.F j;
    public static final c8.F k;
    public static final c8.F l;
    public static final c8.F m;
    public static final c8.F n;
    public static final c8.F o;
    public static final c8.F p;
    public static final c8.F q;
    public static final c8.F r;
    public static final c8.F s;

    private c() {}

    static {
        Z7.j item = new Z7.j(-1L, (Z7.j) null, (Z7.b) null, 0);
        a = item;
        int value = c8.G.g("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, (Object) null);
        b = value;
        int value2 = c8.G.g("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, (Object) null);
        c = value2;
        c8.F item2 = new c8.F("BUFFERED");
        d = item2;
        c8.F item3 = new c8.F("SHOULD_BUFFER");
        e = item3;
        c8.F item4 = new c8.F("S_RESUMING_BY_RCV");
        f = item4;
        c8.F item5 = new c8.F("RESUMING_BY_EB");
        g = item5;
        c8.F item6 = new c8.F("POISONED");
        h = item6;
        c8.F item7 = new c8.F("DONE_RCV");
        i = item7;
        c8.F item8 = new c8.F("INTERRUPTED_SEND");
        j = item8;
        c8.F item9 = new c8.F("INTERRUPTED_RCV");
        k = item9;
        c8.F item10 = new c8.F("CHANNEL_CLOSED");
        l = item10;
        c8.F item11 = new c8.F("SUSPEND");
        m = item11;
        c8.F item12 = new c8.F("SUSPEND_NO_WAITER");
        n = item12;
        c8.F item13 = new c8.F("FAILED");
        o = item13;
        c8.F item14 = new c8.F("NO_RECEIVE_RESULT");
        p = item14;
        c8.F item15 = new c8.F("CLOSE_HANDLER_CLOSED");
        q = item15;
        c8.F item16 = new c8.F("CLOSE_HANDLER_INVOKED");
        r = item16;
        c8.F item17 = new c8.F("NO_CLOSE_CAUSE");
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

    public static final boolean B(X7.l item, Object object, kotlin.jvm.functions.Function1 function1) {
        Object object2 = item.c(object, (Object) null, function1);
        if (object2 == null) {
            return false;
        }
        item.p(object2);
        return true;
    }

    public static boolean C(X7.l item, Object object, kotlin.jvm.functions.Function1 function1, int value, Object object2) {
        int value2 = (value & 2);
        if (value2 == 0) {
            return Z7.c.B(item, object, function1);
        }
        return Z7.c.B(item, object, (kotlin.jvm.functions.Function1) null);
    }

    public static final long a(long value, boolean flag) {
        return Z7.c.v(value, flag);
    }

    public static final long b(long value, int value2) {
        return Z7.c.w(value, value2);
    }

    public static final Z7.j c(long value, Z7.j item) {
        return Z7.c.x(value, item);
    }

    public static final c8.F d() {
        return Z7.c.q;
    }

    public static final c8.F e() {
        return Z7.c.r;
    }

    public static final c8.F f() {
        return Z7.c.i;
    }

    public static final int g() {
        return Z7.c.c;
    }

    public static final c8.F h() {
        return Z7.c.o;
    }

    public static final c8.F i() {
        return Z7.c.k;
    }

    public static final c8.F j() {
        return Z7.c.j;
    }

    public static final c8.F k() {
        return Z7.c.e;
    }

    public static final c8.F l() {
        return Z7.c.s;
    }

    public static final c8.F m() {
        return Z7.c.p;
    }

    public static final Z7.j n() {
        return Z7.c.a;
    }

    public static final c8.F o() {
        return Z7.c.h;
    }

    public static final c8.F p() {
        return Z7.c.g;
    }

    public static final c8.F q() {
        return Z7.c.f;
    }

    public static final c8.F r() {
        return Z7.c.m;
    }

    public static final c8.F s() {
        return Z7.c.n;
    }

    public static final long t(int value) {
        return Z7.c.A(value);
    }

    public static final boolean u(X7.l item, Object object, kotlin.jvm.functions.Function1 function1) {
        return Z7.c.B(item, object, function1);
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

    public static final Z7.j x(long value, Z7.j item) {
        Z7.b item2 = item.u();
        Z7.j item3 = new Z7.j(value, item, item2, 0);
        return item3;
    }

    public static final I6.f y() {
        Z7.c$a item = Z7.c$a.e;
        return item;
    }

    public static final c8.F z() {
        return Z7.c.l;
    }
}
