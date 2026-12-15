package lowered.com.google.crypto.tink.shaded.protobuf;

/** UnsafeUtil.java (com.google.crypto.tink.shaded.protobuf.s0) */
public final class UnsafeUtil {
    /** Lsun/misc/Unsafe; */
    public static Object a;
    /** Ljava/lang/Class; */
    public static Object b;
    public static boolean c;
    public static boolean d;
    /** Lcom/google/crypto/tink/shaded/protobuf/s0$e; */
    public static Object e;
    public static boolean f;
    public static boolean g;
    public static long h;
    public static long i;
    public static long j;
    public static long k;
    public static long l;
    public static long m;
    public static long n;
    public static long o;
    public static long p;
    public static long q;
    public static long r;
    public static long s;
    public static long t;
    public static long u;
    public static int v;
    public static boolean w;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.D();
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.a = o0;
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Android.b();
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.b = o0;
                    o0 = api.java.lang.Long.TYPE;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.o(o0);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.c = i0;
                    o0 = api.java.lang.Integer.TYPE;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.o(o0);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.d = i0;
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.B();
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e = o0;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.T();
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.f = i0;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.S();
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.g = i0;
                    o0 = byte[].class;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.l(o0);
                    l0 = (long) i0;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.h = l0;
                    o2 = boolean[].class;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.l(o2);
                    l3 = (long) i3;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.i = l3;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m(o2);
                    l2 = (long) i2;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.j = l2;
                    o2 = int[].class;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.l(o2);
                    l3 = (long) i3;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.k = l3;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m(o2);
                    l2 = (long) i2;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.l = l2;
                    o2 = long[].class;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.l(o2);
                    l3 = (long) i3;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m = l3;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m(o2);
                    l2 = (long) i2;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.n = l2;
                    o2 = float[].class;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.l(o2);
                    l3 = (long) i3;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.o = l3;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m(o2);
                    l2 = (long) i2;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.p = l2;
                    o2 = double[].class;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.l(o2);
                    l3 = (long) i3;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.q = l3;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m(o2);
                    l2 = (long) i2;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.r = l2;
                    o2 = api.java.lang.Object[].class;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.l(o2);
                    l3 = (long) i3;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.s = l3;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m(o2);
                    l2 = (long) i2;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.t = l2;
                    o2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.n();
                    l2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.q(o2);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u = l2;
                    l2 = 7L;
                    l0 = l0 & l2;
                    i0 = (int) l0;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.v = i0;
                    o0 = api.java.nio.ByteOrder.nativeOrder();
                    o1 = api.java.nio.ByteOrder.BIG_ENDIAN;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.w = i0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** A(Ljava/lang/Object;J)J */
    public static long A(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        long lA0 = 0L;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        lA0 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).h(arg1, arg2);
        return lA0;
    }

    /** B()Lcom/google/crypto/tink/shaded/protobuf/s0$e; */
    public static Object B() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.a;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.Android.c();
                    if (i2 == 0) { block = 8; continue; }
                case 3:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.c;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$c.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$c) o1).$init(o0);
                    return o1;
                case 5:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.d;
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$b.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$b) o1).$init(o0);
                case 7:
                    return o1;
                case 8:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$d.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$d) o1).$init(o0);
                    return o1;
            }
        }
    }

    /** C(Ljava/lang/Object;J)Ljava/lang/Object; */
    public static Object C(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).i(arg1, arg2);
        return arg1;
    }

    /** D()Lsun/misc/Unsafe; */
    public static Object D() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$a.$allocate();
                        ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$a) o0).$init();
                        o0 = api.java.security.AccessController.doPrivileged$2(o0);
                        o0 = bridge.Runtime.cast(o0, api.sun.misc.Unsafe.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** E()Z */
    public static int E() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.g;
        return i0;
    }

    /** F()Z */
    public static int F() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.f;
        return i0;
    }

    /** G(Ljava/lang/Throwable;)V */
    public static void G(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.class;
        o0 = ((api.java.lang.Class) o0).getName();
        o0 = api.java.util.logging.Logger.getLogger(o0);
        o1 = api.java.util.logging.Level.WARNING;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "platform method missing - proto runtime falling back to safer methods: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.java.util.logging.Logger) o0).log(o1, arg1);
        return;
    }

    /** H(Ljava/lang/Object;JZ)V */
    public static void H(Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).k(arg1, arg2, arg3);
        return;
    }

    /** I(Ljava/lang/Object;JZ)V */
    public static void I(Object arg1, long arg2, int arg3) throws Throwable {
        arg3 = (byte) arg3;
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.L(arg1, arg2, arg3);
        return;
    }

    /** J(Ljava/lang/Object;JZ)V */
    public static void J(Object arg1, long arg2, int arg3) throws Throwable {
        arg3 = (byte) arg3;
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.M(arg1, arg2, arg3);
        return;
    }

    /** K([BJB)V */
    public static void K(Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        l1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.h;
        l1 = l1 + arg2;
        ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).l(arg1, l1, arg3);
        return;
    }

    /** L(Ljava/lang/Object;JB)V */
    public static void L(Object arg1, long arg2, int arg3) throws Throwable {
        int i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L;
        l0 = -4L;
        l0 = l0 & arg2;
        i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
        iA1 = (int) arg2;
        iA1 = ~iA1;
        iA1 = iA1 & 3;
        iA1 = iA1 << 3;
        iA2 = 255;
        i3 = iA2 << iA1;
        i3 = ~i3;
        i2 = i2 & i3;
        iA2 = iA2 & arg3;
        iA1 = iA2 << iA1;
        iA1 = iA1 | i2;
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(arg1, l0, iA1);
        return;
    }

    /** M(Ljava/lang/Object;JB)V */
    public static void M(Object arg1, long arg2, int arg3) throws Throwable {
        int i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L;
        l0 = -4L;
        l0 = l0 & arg2;
        i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
        iA1 = (int) arg2;
        iA1 = iA1 & 3;
        iA1 = iA1 << 3;
        iA2 = 255;
        i3 = iA2 << iA1;
        i3 = ~i3;
        i2 = i2 & i3;
        iA2 = iA2 & arg3;
        iA1 = iA2 << iA1;
        iA1 = iA1 | i2;
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(arg1, l0, iA1);
        return;
    }

    /** N(Ljava/lang/Object;JD)V */
    public static void N(Object arg1, long arg2, double arg3) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o0 = null, o1 = null;
        long l2 = 0L, l4 = 0L;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        o1 = arg1;
        l2 = arg2;
        l4 = bits2;
        ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).m(o1, l2, Double.longBitsToDouble(l4));
        return;
    }

    /** O(Ljava/lang/Object;JF)V */
    public static void O(Object arg1, long arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).n(arg1, arg2, Float.intBitsToFloat(bits2));
        return;
    }

    /** P(Ljava/lang/Object;JI)V */
    public static void P(Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).o(arg1, arg2, arg3);
        return;
    }

    /** Q(Ljava/lang/Object;JJ)V */
    public static void Q(Object arg1, long arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L, l4 = 0L;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        o1 = arg1;
        l2 = arg2;
        l4 = arg3;
        ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).p(o1, l2, l4);
        return;
    }

    /** R(Ljava/lang/Object;JLjava/lang/Object;)V */
    public static void R(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).q(arg1, arg2, arg3);
        return;
    }

    /** S()Z */
    public static int S() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).r();
                    return i0;
            }
        }
    }

    /** T()Z */
    public static int T() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).s();
                    return i0;
            }
        }
    }

    /** a(Ljava/lang/Throwable;)V */
    public static void a(Object arg1) throws Throwable {
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.G(arg1);
        return;
    }

    /** b()Ljava/lang/reflect/Field; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.n();
        return o0;
    }

    /** c(Ljava/lang/Object;J)B */
    public static int c(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.v(arg1, arg2);
        return iA0;
    }

    /** d(Ljava/lang/Object;J)B */
    public static int d(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.w(arg1, arg2);
        return iA0;
    }

    /** e(Ljava/lang/Object;JB)V */
    public static void e(Object arg1, long arg2, int arg3) throws Throwable {
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.L(arg1, arg2, arg3);
        return;
    }

    /** f(Ljava/lang/Object;JB)V */
    public static void f(Object arg1, long arg2, int arg3) throws Throwable {
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.M(arg1, arg2, arg3);
        return;
    }

    /** g(Ljava/lang/Object;J)Z */
    public static int g(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.s(arg1, arg2);
        return iA0;
    }

    /** h(Ljava/lang/Object;J)Z */
    public static int h(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.t(arg1, arg2);
        return iA0;
    }

    /** i(Ljava/lang/Object;JZ)V */
    public static void i(Object arg1, long arg2, int arg3) throws Throwable {
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.I(arg1, arg2, arg3);
        return;
    }

    /** j(Ljava/lang/Object;JZ)V */
    public static void j(Object arg1, long arg2, int arg3) throws Throwable {
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.J(arg1, arg2, arg3);
        return;
    }

    /** k(Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.a;
                        arg1 = ((api.sun.misc.Unsafe) o0).allocateInstance(arg1);
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** l(Ljava/lang/Class;)I */
    public static int l(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.g;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
                    iA0 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).a(arg1);
                    block = 3; continue;
                case 2:
                    iA0 = -1;
                case 3:
                    return iA0;
            }
        }
    }

    /** m(Ljava/lang/Class;)I */
    public static int m(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.g;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
                    iA0 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).b(arg1);
                    block = 3; continue;
                case 2:
                    iA0 = -1;
                case 3:
                    return iA0;
            }
        }
    }

    /** n()Ljava/lang/reflect/Field; */
    public static Object n() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Android.c();
                    o1 = api.java.nio.Buffer.class;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = "effectiveDirectAddress";
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.p(o1, o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = "address";
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.p(o1, o0);
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.lang.reflect.Field) o0).getType();
                    o2 = api.java.lang.Long.TYPE;
                    if (o1 != o2) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return o0;
            }
        }
    }

    /** o(Ljava/lang/Class;)Z */
    public static int o(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = byte[].class;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.Android.c();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    try {
                        o1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.b;
                        o3 = "peekLong";
                        o4 = api.java.lang.Boolean.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) arg1, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o1).getMethod(o3, o5);
                        o3 = "pokeLong";
                        o5 = api.java.lang.Long.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) arg1, (api.java.lang.Class) o5, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o1).getMethod(o3, o5);
                        o3 = "pokeInt";
                        o5 = api.java.lang.Integer.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) arg1, (api.java.lang.Class) o5, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o1).getMethod(o3, o6);
                        o3 = "peekInt";
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) arg1, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o1).getMethod(o3, o4);
                        o3 = "pokeByte";
                        o4 = api.java.lang.Byte.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) arg1, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o1).getMethod(o3, o4);
                        o3 = "peekByte";
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) arg1};
                        ((api.java.lang.Class) o1).getMethod(o3, o4);
                        o3 = "pokeByteArray";
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) arg1, (api.java.lang.Class) o0, (api.java.lang.Class) o5, (api.java.lang.Class) o5};
                        ((api.java.lang.Class) o1).getMethod(o3, o4);
                        o3 = "peekByteArray";
                        arg1 = new api.java.lang.Class[] {(api.java.lang.Class) arg1, (api.java.lang.Class) o0, (api.java.lang.Class) o5, (api.java.lang.Class) o5};
                        ((api.java.lang.Class) o1).getMethod(o3, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    return i2;
            }
        }
    }

    /** p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field; */
    public static Object p(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredField(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** q(Ljava/lang/reflect/Field;)J */
    public static long q(Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).j(arg1);
                    block = 5; continue;
                case 4:
                    l0 = -1L;
                case 5:
                    return l0;
            }
        }
    }

    /** r(Ljava/lang/Object;J)Z */
    public static int r(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).c(arg1, arg2);
        return iA0;
    }

    /** s(Ljava/lang/Object;J)Z */
    public static int s(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.v(arg1, arg2);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** t(Ljava/lang/Object;J)Z */
    public static int t(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.w(arg1, arg2);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** u([BJ)B */
    public static int u(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long l1 = 0L;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        l1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.h;
        l1 = l1 + arg2;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).d(arg1, l1);
        return iA0;
    }

    /** v(Ljava/lang/Object;J)B */
    public static int v(Object arg1, long arg2) throws Throwable {
        int i0 = 0, iA0 = 0, iA1 = 0;
        long l0 = 0L;
        l0 = -4L;
        l0 = l0 & arg2;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
        arg2 = ~arg2;
        l0 = 3L;
        arg2 = arg2 & l0;
        i0 = 3;
        arg2 = arg2 << i0;
        iA1 = (int) arg2;
        iA0 = iA0 >>> iA1;
        iA0 = iA0 & 255;
        iA0 = (byte) iA0;
        return iA0;
    }

    /** w(Ljava/lang/Object;J)B */
    public static int w(Object arg1, long arg2) throws Throwable {
        int i0 = 0, iA0 = 0, iA1 = 0;
        long l0 = 0L;
        l0 = -4L;
        l0 = l0 & arg2;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
        l0 = 3L;
        arg2 = arg2 & l0;
        i0 = 3;
        arg2 = arg2 << i0;
        iA1 = (int) arg2;
        iA0 = iA0 >>> iA1;
        iA0 = iA0 & 255;
        iA0 = (byte) iA0;
        return iA0;
    }

    /** x(Ljava/lang/Object;J)D */
    public static double x(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        long lA0 = 0L;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        lA0 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).e(arg1, arg2));
        return Double.longBitsToDouble(lA0);
    }

    /** y(Ljava/lang/Object;J)F */
    public static float y(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        iA0 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).f(arg1, arg2));
        return Float.intBitsToFloat(iA0);
    }

    /** z(Ljava/lang/Object;J)I */
    public static int z(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$e) o0).g(arg1, arg2);
        return iA0;
    }
}
