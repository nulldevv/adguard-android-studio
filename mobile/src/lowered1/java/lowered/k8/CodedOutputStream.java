package lowered.k8;

/** CodedOutputStream.java (k8.f) */
public final class CodedOutputStream {
    /** [B */
    public byte[] a;
    public int b;
    public int c;
    public int d;
    /** Ljava/io/OutputStream; */
    public Object e;

    /** <init>(Ljava/io/OutputStream;[B)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.k8.CodedOutputStream) self).d = i0;
        ((api.k8.CodedOutputStream) self).e = arg1;
        ((api.k8.CodedOutputStream) self).a = arg2;
        ((api.k8.CodedOutputStream) self).c = i0;
        iA1 = java.lang.reflect.Array.getLength(arg2);
        ((api.k8.CodedOutputStream) self).b = iA1;
        return;
    }

    /** A(IJ)I */
    public static int A(int arg1, long arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.k8.CodedOutputStream.D(arg1);
        iA1 = api.k8.CodedOutputStream.B(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** B(J)I */
    public static int B(long arg1) throws Throwable {
        int iA0 = 0;
        arg1 = api.k8.CodedOutputStream.H(arg1);
        iA0 = api.k8.CodedOutputStream.w(arg1);
        return iA0;
    }

    /** C(Ljava/lang/String;)I */
    public static int C(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "UTF-8";
                        arg1 = ((api.java.lang.String) arg1).getBytes$2(o0);
                        i0 = java.lang.reflect.Array.getLength(arg1);
                        i0 = api.k8.CodedOutputStream.v(i0);
                        iA0 = java.lang.reflect.Array.getLength(arg1);
                    } catch (caught.api.java.io.UnsupportedEncodingException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    i0 = i0 + iA0;
                    return i0;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "UTF-8 not supported.";
                    ((api.java.lang.RuntimeException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** D(I)I */
    public static int D(int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.k8.WireFormat.c(arg1, i0);
        arg1 = api.k8.CodedOutputStream.v(arg1);
        return arg1;
    }

    /** E(I)I */
    public static int E(int arg1) throws Throwable {
        arg1 = api.k8.CodedOutputStream.v(arg1);
        return arg1;
    }

    /** F(J)I */
    public static int F(long arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.k8.CodedOutputStream.w(arg1);
        return iA0;
    }

    /** G(I)I */
    public static int G(int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 << 1;
        arg1 = arg1 >> 31;
        arg1 = arg1 ^ i0;
        return arg1;
    }

    /** H(J)J */
    public static long H(long arg1) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L;
        i0 = 1;
        l0 = arg1 << i0;
        i2 = 63;
        arg1 = arg1 >> i2;
        arg1 = arg1 ^ l0;
        return arg1;
    }

    /** J(Ljava/io/OutputStream;I)Lk8/f; */
    public static Object J(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.k8.CodedOutputStream.$allocate();
        oA1 = new byte[arg2];
        ((api.k8.CodedOutputStream) o0).$init(arg1, oA1);
        return o0;
    }

    /** a(IZ)I */
    public static int a(int arg1, int arg2) throws Throwable {
        arg1 = api.k8.CodedOutputStream.D(arg1);
        arg2 = api.k8.CodedOutputStream.b(arg2);
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** b(Z)I */
    public static int b(int arg1) throws Throwable {
        arg1 = 1;
        return arg1;
    }

    /** c([B)I */
    public static int c(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i0 = api.k8.CodedOutputStream.v(i0);
        iA0 = java.lang.reflect.Array.getLength(arg1);
        i0 = i0 + iA0;
        return i0;
    }

    /** d(ILk8/d;)I */
    public static int d(int arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.k8.CodedOutputStream.D(arg1);
        iA1 = api.k8.CodedOutputStream.e(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** e(Lk8/d;)I */
    public static int e(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = ((api.k8.ByteString) arg1).size();
        i0 = api.k8.CodedOutputStream.v(i0);
        iA0 = ((api.k8.ByteString) arg1).size();
        i0 = i0 + iA0;
        return i0;
    }

    /** f(ID)I */
    public static int f(int arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        int iA1 = 0;
        arg1 = api.k8.CodedOutputStream.D(arg1);
        iA1 = api.k8.CodedOutputStream.g(Double.longBitsToDouble(bits1));
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** g(D)I */
    public static int g(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int iA0 = 0;
        iA0 = 8;
        return iA0;
    }

    /** h(II)I */
    public static int h(int arg1, int arg2) throws Throwable {
        arg1 = api.k8.CodedOutputStream.D(arg1);
        arg2 = api.k8.CodedOutputStream.i(arg2);
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** i(I)I */
    public static int i(int arg1) throws Throwable {
        arg1 = api.k8.CodedOutputStream.p(arg1);
        return arg1;
    }

    /** j(I)I */
    public static int j(int arg1) throws Throwable {
        arg1 = 4;
        return arg1;
    }

    /** k(J)I */
    public static int k(long arg1) throws Throwable {
        int iA0 = 0;
        iA0 = 8;
        return iA0;
    }

    /** l(IF)I */
    public static int l(int arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        arg1 = api.k8.CodedOutputStream.D(arg1);
        bits1 = api.k8.CodedOutputStream.m(Float.intBitsToFloat(bits1));
        arg1 = arg1 + bits1;
        return arg1;
    }

    /** m(F)I */
    public static int m(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        bits0 = 4;
        return bits0;
    }

    /** n(Lk8/q;)I */
    public static int n(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k8.MessageLite) arg1).c();
        return iA0;
    }

    /** o(II)I */
    public static int o(int arg1, int arg2) throws Throwable {
        arg1 = api.k8.CodedOutputStream.D(arg1);
        arg2 = api.k8.CodedOutputStream.p(arg2);
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** p(I)I */
    public static int p(int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    arg1 = api.k8.CodedOutputStream.v(arg1);
                    return arg1;
                case 2:
                    arg1 = 10;
                    return arg1;
            }
        }
    }

    /** q(J)I */
    public static int q(long arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.k8.CodedOutputStream.w(arg1);
        return iA0;
    }

    /** r(Lk8/m;)I */
    public static int r(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        iA0 = ((api.k8.LazyFieldLite) arg1).b();
        i0 = api.k8.CodedOutputStream.v(iA0);
        i0 = i0 + iA0;
        return i0;
    }

    /** s(ILk8/q;)I */
    public static int s(int arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.k8.CodedOutputStream.D(arg1);
        iA1 = api.k8.CodedOutputStream.t(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** t(Lk8/q;)I */
    public static int t(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        iA0 = ((api.k8.MessageLite) arg1).c();
        i0 = api.k8.CodedOutputStream.v(iA0);
        i0 = i0 + iA0;
        return i0;
    }

    /** u(I)I */
    public static int u(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4096;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    return arg1;
            }
        }
    }

    /** v(I)I */
    public static int v(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & -128;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    i0 = arg1 & -16384;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = 2;
                    return arg1;
                case 4:
                    i0 = -2097152;
                    i0 = i0 & arg1;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    arg1 = 3;
                    return arg1;
                case 6:
                    i0 = -268435456;
                    arg1 = arg1 & i0;
                    if (arg1 != 0) { block = 8; continue; }
                case 7:
                    arg1 = 4;
                    return arg1;
                case 8:
                    arg1 = 5;
                    return arg1;
            }
        }
    }

    /** w(J)I */
    public static int w(long arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -128L;
                    l0 = l0 & arg1;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    return iA0;
                case 2:
                    l0 = -16384L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA0 = 2;
                    return iA0;
                case 4:
                    l0 = -2097152L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    iA0 = 3;
                    return iA0;
                case 6:
                    l0 = -268435456L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    iA0 = 4;
                    return iA0;
                case 8:
                    l0 = -34359738368L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    iA0 = 5;
                    return iA0;
                case 10:
                    l0 = -4398046511104L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    iA0 = 6;
                    return iA0;
                case 12:
                    l0 = -562949953421312L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    iA0 = 7;
                    return iA0;
                case 14:
                    l0 = -72057594037927936L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    iA0 = 8;
                    return iA0;
                case 16:
                    l0 = -9223372036854775808L;
                    arg1 = arg1 & l0;
                    iA0 = Long.compare(arg1, l2);
                    if (iA0 != 0) { block = 18; continue; }
                case 17:
                    iA0 = 9;
                    return iA0;
                case 18:
                    iA0 = 10;
                    return iA0;
            }
        }
    }

    /** x(I)I */
    public static int x(int arg1) throws Throwable {
        arg1 = 4;
        return arg1;
    }

    /** y(J)I */
    public static int y(long arg1) throws Throwable {
        int iA0 = 0;
        iA0 = 8;
        return iA0;
    }

    /** z(I)I */
    public static int z(int arg1) throws Throwable {
        arg1 = api.k8.CodedOutputStream.G(arg1);
        arg1 = api.k8.CodedOutputStream.v(arg1);
        return arg1;
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k8.CodedOutputStream) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.k8.CodedOutputStream) self).K();
                case 2:
                    return;
            }
        }
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k8.CodedOutputStream) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.k8.CodedOutputStream) self).a;
                    i2 = ((api.k8.CodedOutputStream) self).c;
                    i3 = 0;
                    o3 = null;
                    ((api.java.io.OutputStream) o0).write(o1, i3, i2);
                    ((api.k8.CodedOutputStream) self).c = i3;
                    return;
                case 2:
                    o0 = api.k8.CodedOutputStream$a.$allocate();
                    ((api.k8.CodedOutputStream$a) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** L(IZ)V */
    public static void L(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.k8.CodedOutputStream) self).w0(arg1, i0);
        ((api.k8.CodedOutputStream) self).M(arg2);
        return;
    }

    /** M(Z)V */
    public static void M(Object self, int arg1) throws Throwable {
        ((api.k8.CodedOutputStream) self).h0(arg1);
        return;
    }

    /** N([B)V */
    public static void N(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        ((api.k8.CodedOutputStream) self).o0(i0);
        ((api.k8.CodedOutputStream) self).k0(arg1);
        return;
    }

    /** O(ILk8/d;)V */
    public static void O(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.k8.CodedOutputStream) self).w0(arg1, i0);
        ((api.k8.CodedOutputStream) self).P(arg2);
        return;
    }

    /** P(Lk8/d;)V */
    public static void P(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.k8.ByteString) arg1).size();
        ((api.k8.CodedOutputStream) self).o0(i0);
        ((api.k8.CodedOutputStream) self).i0(arg1);
        return;
    }

    /** Q(ID)V */
    public static void Q(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        int i0 = 0;
        i0 = 1;
        ((api.k8.CodedOutputStream) self).w0(arg1, i0);
        ((api.k8.CodedOutputStream) self).R(Double.longBitsToDouble(bits2));
        return;
    }

    /** R(D)V */
    public static void R(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        bits1 = api.java.lang.Double.doubleToRawLongBits(Double.longBitsToDouble(bits1));
        ((api.k8.CodedOutputStream) self).n0(bits1);
        return;
    }

    /** S(II)V */
    public static void S(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.k8.CodedOutputStream) self).w0(arg1, i0);
        ((api.k8.CodedOutputStream) self).T(arg2);
        return;
    }

    /** T(I)V */
    public static void T(Object self, int arg1) throws Throwable {
        ((api.k8.CodedOutputStream) self).b0(arg1);
        return;
    }

    /** U(I)V */
    public static void U(Object self, int arg1) throws Throwable {
        ((api.k8.CodedOutputStream) self).m0(arg1);
        return;
    }

    /** V(J)V */
    public static void V(Object self, long arg1) throws Throwable {
        ((api.k8.CodedOutputStream) self).n0(arg1);
        return;
    }

    /** W(IF)V */
    public static void W(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        i0 = 5;
        ((api.k8.CodedOutputStream) self).w0(arg1, i0);
        ((api.k8.CodedOutputStream) self).X(Float.intBitsToFloat(bits2));
        return;
    }

    /** X(F)V */
    public static void X(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        bits1 = api.java.lang.Float.floatToRawIntBits(Float.intBitsToFloat(bits1));
        ((api.k8.CodedOutputStream) self).m0(bits1);
        return;
    }

    /** Y(ILk8/q;)V */
    public static void Y(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        i0 = 3;
        ((api.k8.CodedOutputStream) self).w0(arg1, i0);
        ((api.k8.CodedOutputStream) self).Z(arg2);
        iA2 = 4;
        ((api.k8.CodedOutputStream) self).w0(arg1, iA2);
        return;
    }

    /** Z(Lk8/q;)V */
    public static void Z(Object self, Object arg1) throws Throwable {
        ((api.k8.MessageLite) arg1).f(self);
        return;
    }

    /** a0(II)V */
    public static void a0(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.k8.CodedOutputStream) self).w0(arg1, i0);
        ((api.k8.CodedOutputStream) self).b0(arg2);
        return;
    }

    /** b0(I)V */
    public static void b0(Object self, int arg1) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    ((api.k8.CodedOutputStream) self).o0(arg1);
                    block = 3; continue;
                case 2:
                    l0 = (long) arg1;
                    ((api.k8.CodedOutputStream) self).p0(l0);
                case 3:
                    return;
            }
        }
    }

    /** c0(J)V */
    public static void c0(Object self, long arg1) throws Throwable {
        ((api.k8.CodedOutputStream) self).p0(arg1);
        return;
    }

    /** d0(ILk8/q;)V */
    public static void d0(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.k8.CodedOutputStream) self).w0(arg1, i0);
        ((api.k8.CodedOutputStream) self).e0(arg2);
        return;
    }

    /** e0(Lk8/q;)V */
    public static void e0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.k8.MessageLite) arg1).c();
        ((api.k8.CodedOutputStream) self).o0(i0);
        ((api.k8.MessageLite) arg1).f(self);
        return;
    }

    /** f0(ILk8/q;)V */
    public static void f0(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 1;
        i1 = 3;
        ((api.k8.CodedOutputStream) self).w0(i0, i1);
        i2 = 2;
        ((api.k8.CodedOutputStream) self).x0(i2, arg1);
        ((api.k8.CodedOutputStream) self).d0(i1, arg2);
        arg1 = 4;
        ((api.k8.CodedOutputStream) self).w0(i0, arg1);
        return;
    }

    /** g0(B)V */
    public static void g0(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.CodedOutputStream) self).c;
                    i1 = ((api.k8.CodedOutputStream) self).b;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.k8.CodedOutputStream) self).K();
                case 2:
                    o0 = ((api.k8.CodedOutputStream) self).a;
                    i1 = ((api.k8.CodedOutputStream) self).c;
                    i2 = i1 + 1;
                    ((api.k8.CodedOutputStream) self).c = i2;
                    ((byte[]) o0)[i1] = (byte) arg1;
                    arg1 = ((api.k8.CodedOutputStream) self).d;
                    arg1 = arg1 + 1;
                    ((api.k8.CodedOutputStream) self).d = arg1;
                    return;
            }
        }
    }

    /** h0(I)V */
    public static void h0(Object self, int arg1) throws Throwable {
        arg1 = (byte) arg1;
        ((api.k8.CodedOutputStream) self).g0(arg1);
        return;
    }

    /** i0(Lk8/d;)V */
    public static void i0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.k8.ByteString) arg1).size();
        i1 = 0;
        o1 = null;
        ((api.k8.CodedOutputStream) self).j0(arg1, i1, i0);
        return;
    }

    /** j0(Lk8/d;II)V */
    public static void j0(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.CodedOutputStream) self).b;
                    i1 = ((api.k8.CodedOutputStream) self).c;
                    i2 = i0 - i1;
                    if (i2 < arg3) { block = 2; continue; }
                case 1:
                    o0 = ((api.k8.CodedOutputStream) self).a;
                    ((api.k8.ByteString) arg1).h(o0, arg2, i1, arg3);
                    iA1 = ((api.k8.CodedOutputStream) self).c;
                    iA1 = iA1 + arg3;
                    ((api.k8.CodedOutputStream) self).c = iA1;
                    iA1 = ((api.k8.CodedOutputStream) self).d;
                    iA1 = iA1 + arg3;
                    ((api.k8.CodedOutputStream) self).d = iA1;
                    block = 6; continue;
                case 2:
                    i0 = i0 - i1;
                    o2 = ((api.k8.CodedOutputStream) self).a;
                    ((api.k8.ByteString) arg1).h(o2, arg2, i1, i0);
                    arg2 = arg2 + i0;
                    arg3 = arg3 - i0;
                    i1 = ((api.k8.CodedOutputStream) self).b;
                    ((api.k8.CodedOutputStream) self).c = i1;
                    i1 = ((api.k8.CodedOutputStream) self).d;
                    i1 = i1 + i0;
                    ((api.k8.CodedOutputStream) self).d = i1;
                    ((api.k8.CodedOutputStream) self).K();
                    i0 = ((api.k8.CodedOutputStream) self).b;
                    if (arg3 > i0) { block = 4; continue; }
                case 3:
                    o0 = ((api.k8.CodedOutputStream) self).a;
                    i1 = 0;
                    o1 = null;
                    ((api.k8.ByteString) arg1).h(o0, arg2, i1, arg3);
                    ((api.k8.CodedOutputStream) self).c = arg3;
                    block = 5; continue;
                case 4:
                    o0 = ((api.k8.CodedOutputStream) self).e;
                    ((api.k8.ByteString) arg1).z(o0, arg2, arg3);
                case 5:
                    iA1 = ((api.k8.CodedOutputStream) self).d;
                    iA1 = iA1 + arg3;
                    ((api.k8.CodedOutputStream) self).d = iA1;
                case 6:
                    return;
            }
        }
    }

    /** k0([B)V */
    public static void k0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        ((api.k8.CodedOutputStream) self).l0(arg1, i1, i0);
        return;
    }

    /** l0([BII)V */
    public static void l0(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.CodedOutputStream) self).b;
                    i1 = ((api.k8.CodedOutputStream) self).c;
                    i2 = i0 - i1;
                    if (i2 < arg3) { block = 2; continue; }
                case 1:
                    o0 = ((api.k8.CodedOutputStream) self).a;
                    api.java.lang.System.arraycopy(arg1, arg2, o0, i1, arg3);
                    iA1 = ((api.k8.CodedOutputStream) self).c;
                    iA1 = iA1 + arg3;
                    ((api.k8.CodedOutputStream) self).c = iA1;
                    iA1 = ((api.k8.CodedOutputStream) self).d;
                    iA1 = iA1 + arg3;
                    ((api.k8.CodedOutputStream) self).d = iA1;
                    block = 6; continue;
                case 2:
                    i0 = i0 - i1;
                    o2 = ((api.k8.CodedOutputStream) self).a;
                    api.java.lang.System.arraycopy(arg1, arg2, o2, i1, i0);
                    arg2 = arg2 + i0;
                    arg3 = arg3 - i0;
                    i1 = ((api.k8.CodedOutputStream) self).b;
                    ((api.k8.CodedOutputStream) self).c = i1;
                    i1 = ((api.k8.CodedOutputStream) self).d;
                    i1 = i1 + i0;
                    ((api.k8.CodedOutputStream) self).d = i1;
                    ((api.k8.CodedOutputStream) self).K();
                    i0 = ((api.k8.CodedOutputStream) self).b;
                    if (arg3 > i0) { block = 4; continue; }
                case 3:
                    o0 = ((api.k8.CodedOutputStream) self).a;
                    i1 = 0;
                    o1 = null;
                    api.java.lang.System.arraycopy(arg1, arg2, o0, i1, arg3);
                    ((api.k8.CodedOutputStream) self).c = arg3;
                    block = 5; continue;
                case 4:
                    o0 = ((api.k8.CodedOutputStream) self).e;
                    ((api.java.io.OutputStream) o0).write(arg1, arg2, arg3);
                case 5:
                    iA1 = ((api.k8.CodedOutputStream) self).d;
                    iA1 = iA1 + arg3;
                    ((api.k8.CodedOutputStream) self).d = iA1;
                case 6:
                    return;
            }
        }
    }

    /** m0(I)V */
    public static void m0(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 & 255;
        ((api.k8.CodedOutputStream) self).h0(i0);
        i0 = arg1 >> 8;
        i0 = i0 & 255;
        ((api.k8.CodedOutputStream) self).h0(i0);
        i0 = arg1 >> 16;
        i0 = i0 & 255;
        ((api.k8.CodedOutputStream) self).h0(i0);
        arg1 = arg1 >> 24;
        arg1 = arg1 & 255;
        ((api.k8.CodedOutputStream) self).h0(arg1);
        return;
    }

    /** n0(J)V */
    public static void n0(Object self, long arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        i0 = (int) arg1;
        i0 = i0 & 255;
        ((api.k8.CodedOutputStream) self).h0(i0);
        i0 = 8;
        l0 = arg1 >> i0;
        i0 = (int) l0;
        i0 = i0 & 255;
        ((api.k8.CodedOutputStream) self).h0(i0);
        i0 = 16;
        l0 = arg1 >> i0;
        i0 = (int) l0;
        i0 = i0 & 255;
        ((api.k8.CodedOutputStream) self).h0(i0);
        i0 = 24;
        l0 = arg1 >> i0;
        i0 = (int) l0;
        i0 = i0 & 255;
        ((api.k8.CodedOutputStream) self).h0(i0);
        i0 = 32;
        l0 = arg1 >> i0;
        i0 = (int) l0;
        i0 = i0 & 255;
        ((api.k8.CodedOutputStream) self).h0(i0);
        i0 = 40;
        l0 = arg1 >> i0;
        i0 = (int) l0;
        i0 = i0 & 255;
        ((api.k8.CodedOutputStream) self).h0(i0);
        i0 = 48;
        l0 = arg1 >> i0;
        i0 = (int) l0;
        i0 = i0 & 255;
        ((api.k8.CodedOutputStream) self).h0(i0);
        i0 = 56;
        arg1 = arg1 >> i0;
        iA1 = (int) arg1;
        iA1 = iA1 & 255;
        ((api.k8.CodedOutputStream) self).h0(iA1);
        return;
    }

    /** o0(I)V */
    public static void o0(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & -128;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.k8.CodedOutputStream) self).h0(arg1);
                    return;
                case 2:
                    i0 = arg1 & 127;
                    i0 = i0 | 128;
                    ((api.k8.CodedOutputStream) self).h0(i0);
                    arg1 = arg1 >>> 7;
                    block = 0; continue;
            }
        }
    }

    /** p0(J)V */
    public static void p0(Object self, long arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -128L;
                    l0 = l0 & arg1;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = (int) arg1;
                    ((api.k8.CodedOutputStream) self).h0(iA1);
                    return;
                case 2:
                    i0 = (int) arg1;
                    i0 = i0 & 127;
                    i0 = i0 | 128;
                    ((api.k8.CodedOutputStream) self).h0(i0);
                    i0 = 7;
                    arg1 = arg1 >>> i0;
                    block = 0; continue;
            }
        }
    }

    /** q0(I)V */
    public static void q0(Object self, int arg1) throws Throwable {
        ((api.k8.CodedOutputStream) self).m0(arg1);
        return;
    }

    /** r0(J)V */
    public static void r0(Object self, long arg1) throws Throwable {
        ((api.k8.CodedOutputStream) self).n0(arg1);
        return;
    }

    /** s0(I)V */
    public static void s0(Object self, int arg1) throws Throwable {
        arg1 = api.k8.CodedOutputStream.G(arg1);
        ((api.k8.CodedOutputStream) self).o0(arg1);
        return;
    }

    /** t0(IJ)V */
    public static void t0(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.k8.CodedOutputStream) self).w0(arg1, i0);
        ((api.k8.CodedOutputStream) self).u0(arg2);
        return;
    }

    /** u0(J)V */
    public static void u0(Object self, long arg1) throws Throwable {
        arg1 = api.k8.CodedOutputStream.H(arg1);
        ((api.k8.CodedOutputStream) self).p0(arg1);
        return;
    }

    /** v0(Ljava/lang/String;)V */
    public static void v0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "UTF-8";
        arg1 = ((api.java.lang.String) arg1).getBytes$2(o0);
        i0 = java.lang.reflect.Array.getLength(arg1);
        ((api.k8.CodedOutputStream) self).o0(i0);
        ((api.k8.CodedOutputStream) self).k0(arg1);
        return;
    }

    /** w0(II)V */
    public static void w0(Object self, int arg1, int arg2) throws Throwable {
        arg1 = api.k8.WireFormat.c(arg1, arg2);
        ((api.k8.CodedOutputStream) self).o0(arg1);
        return;
    }

    /** x0(II)V */
    public static void x0(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.k8.CodedOutputStream) self).w0(arg1, i0);
        ((api.k8.CodedOutputStream) self).y0(arg2);
        return;
    }

    /** y0(I)V */
    public static void y0(Object self, int arg1) throws Throwable {
        ((api.k8.CodedOutputStream) self).o0(arg1);
        return;
    }

    /** z0(J)V */
    public static void z0(Object self, long arg1) throws Throwable {
        ((api.k8.CodedOutputStream) self).p0(arg1);
        return;
    }
}
