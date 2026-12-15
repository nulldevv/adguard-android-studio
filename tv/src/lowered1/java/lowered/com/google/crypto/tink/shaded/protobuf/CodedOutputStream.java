package lowered.com.google.crypto.tink.shaded.protobuf;

/** CodedOutputStream.java (com.google.crypto.tink.shaded.protobuf.k) */
public abstract class CodedOutputStream {
    /** Ljava/util/logging/Logger; */
    public static Object c;
    public static boolean d;
    /** Lcom/google/crypto/tink/shaded/protobuf/l; */
    public Object a;
    public boolean b;

    /** A0(ILcom/google/crypto/tink/shaded/protobuf/S;)V */
    public abstract void A0(int arg1, Object arg2);

    /** B0(ILcom/google/crypto/tink/shaded/protobuf/h;)V */
    public abstract void B0(int arg1, Object arg2);

    /** K0(ILjava/lang/String;)V */
    public abstract void K0(int arg1, String arg2);

    /** L0(II)V */
    public abstract void L0(int arg1, int arg2);

    /** M0(II)V */
    public abstract void M0(int arg1, int arg2);

    /** N0(I)V */
    public abstract void N0(int arg1);

    /** O0(IJ)V */
    public abstract void O0(int arg1, long arg2);

    /** P0(J)V */
    public abstract void P0(long arg1);

    /** a([BII)V */
    public abstract void a(byte[] arg1, int arg2, int arg3);

    /** e0()I */
    public abstract int e0();

    /** f0(B)V */
    public abstract void f0(byte arg1);

    /** g0(IZ)V */
    public abstract void g0(int arg1, boolean arg2);

    /** i0(ILcom/google/crypto/tink/shaded/protobuf/h;)V */
    public abstract void i0(int arg1, Object arg2);

    /** n0(II)V */
    public abstract void n0(int arg1, int arg2);

    /** o0(I)V */
    public abstract void o0(int arg1);

    /** p0(IJ)V */
    public abstract void p0(int arg1, long arg2);

    /** q0(J)V */
    public abstract void q0(long arg1);

    /** v0(II)V */
    public abstract void v0(int arg1, int arg2);

    /** w0(I)V */
    public abstract void w0(int arg1);

    /** z0(ILcom/google/crypto/tink/shaded/protobuf/S;Lcom/google/crypto/tink/shaded/protobuf/h0;)V */
    public abstract void z0(int arg1, Object arg2, Object arg3);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.class;
        o0 = ((api.java.lang.Class) o0).getName();
        o0 = api.java.util.logging.Logger.getLogger(o0);
        api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.c = o0;
        i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.E();
        api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.d = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.ByteOutput) self).$init();
        return;
    }

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/k$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).$init();
        return;
    }

    /** A(ILcom/google/crypto/tink/shaded/protobuf/E;)I */
    public static int A(int arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.B(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** B(Lcom/google/crypto/tink/shaded/protobuf/E;)I */
    public static int B(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) arg1).b();
        iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA0);
        return iA0;
    }

    /** C(I)I */
    public static int C(int arg1) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(arg1);
        i0 = i0 + arg1;
        return i0;
    }

    /** D(ILcom/google/crypto/tink/shaded/protobuf/S;)I */
    public static int D(int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 1;
        i0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i0);
        i1 = 2;
        i0 = i0 * i1;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.U(i1, arg1);
        i0 = i0 + arg1;
        arg1 = 3;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.E(arg1, arg2);
        i0 = i0 + arg1;
        return i0;
    }

    /** E(ILcom/google/crypto/tink/shaded/protobuf/S;)I */
    public static int E(int arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.G(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** F(ILcom/google/crypto/tink/shaded/protobuf/S;Lcom/google/crypto/tink/shaded/protobuf/h0;)I */
    public static int F(int arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.H(arg2, arg3);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** G(Lcom/google/crypto/tink/shaded/protobuf/S;)I */
    public static int G(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) arg1).c();
        iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA0);
        return iA0;
    }

    /** H(Lcom/google/crypto/tink/shaded/protobuf/S;Lcom/google/crypto/tink/shaded/protobuf/h0;)I */
    public static int H(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.class);
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) arg1).j(arg2);
        iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA0);
        return iA0;
    }

    /** I(ILcom/google/crypto/tink/shaded/protobuf/h;)I */
    public static int I(int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 1;
        i0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i0);
        i1 = 2;
        i0 = i0 * i1;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.U(i1, arg1);
        i0 = i0 + arg1;
        arg1 = 3;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.g(arg1, arg2);
        i0 = i0 + arg1;
        return i0;
    }

    /** J(II)I */
    public static int J(int arg1, int arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.K(arg2);
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** K(I)I */
    public static int K(int arg1) throws Throwable {
        arg1 = 4;
        return arg1;
    }

    /** L(IJ)I */
    public static int L(int arg1, long arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.M(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** M(J)I */
    public static int M(long arg1) throws Throwable {
        int iA0 = 0;
        iA0 = 8;
        return iA0;
    }

    /** N(II)I */
    public static int N(int arg1, int arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.O(arg2);
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** O(I)I */
    public static int O(int arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Y(arg1);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(arg1);
        return arg1;
    }

    /** P(IJ)I */
    public static int P(int arg1, long arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Q(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** Q(J)I */
    public static int Q(long arg1) throws Throwable {
        int iA0 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Z(arg1);
        iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.X(arg1);
        return iA0;
    }

    /** R(ILjava/lang/String;)I */
    public static int R(int arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.S(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** S(Ljava/lang/String;)I */
    public static int S(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.g(arg1);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.Utf8$d error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    arg1 = ((api.java.lang.String) arg1).getBytes(o0);
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                case 3:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA0);
                    return iA0;
            }
        }
    }

    /** T(I)I */
    public static int T(int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.c(arg1, i0);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(arg1);
        return arg1;
    }

    /** U(II)I */
    public static int U(int arg1, int arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(arg2);
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** V(I)I */
    public static int V(int arg1) throws Throwable {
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

    /** W(IJ)I */
    public static int W(int arg1, long arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.X(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** X(J)I */
    public static int X(long arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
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
                    i0 = Long.compare(arg1, l2);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    iA0 = 10;
                    return iA0;
                case 4:
                    l0 = -34359738368L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 28;
                    arg1 = arg1 >>> i0;
                    i0 = 6;
                    block = 7; continue;
                case 6:
                    i0 = 2;
                case 7:
                    l4 = -2097152L;
                    l4 = l4 & arg1;
                    i1 = Long.compare(l4, l2);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    i0 = i0 + 2;
                    i1 = 14;
                    arg1 = arg1 >>> i1;
                case 9:
                    l4 = -16384L;
                    arg1 = arg1 & l4;
                    iA0 = Long.compare(arg1, l2);
                    if (iA0 == 0) { block = 11; continue; }
                case 10:
                    i0 = i0 + 1;
                case 11:
                    return i0;
            }
        }
    }

    /** Y(I)I */
    public static int Y(int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 << 1;
        arg1 = arg1 >> 31;
        arg1 = arg1 ^ i0;
        return arg1;
    }

    /** Z(J)J */
    public static long Z(long arg1) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L;
        i0 = 1;
        l0 = arg1 << i0;
        i2 = 63;
        arg1 = arg1 >> i2;
        arg1 = arg1 ^ l0;
        return arg1;
    }

    /** b()Z */
    public static int b() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.d;
        return i0;
    }

    /** c0([B)Lcom/google/crypto/tink/shaded/protobuf/k; */
    public static Object c0(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.d0(arg1, i1, i0);
        return arg1;
    }

    /** d(IZ)I */
    public static int d(int arg1, int arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.e(arg2);
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** d0([BII)Lcom/google/crypto/tink/shaded/protobuf/k; */
    public static Object d0(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** e(Z)I */
    public static int e(int arg1) throws Throwable {
        arg1 = 1;
        return arg1;
    }

    /** f([B)I */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = java.lang.reflect.Array.getLength(arg1);
        iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA0);
        return iA0;
    }

    /** g(ILcom/google/crypto/tink/shaded/protobuf/h;)I */
    public static int g(int arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.h(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/h;)I */
    public static int h(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
        iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA0);
        return iA0;
    }

    /** i(ID)I */
    public static int i(int arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.j(Double.longBitsToDouble(bits1));
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** j(D)I */
    public static int j(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int iA0 = 0;
        iA0 = 8;
        return iA0;
    }

    /** k(II)I */
    public static int k(int arg1, int arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.l(arg2);
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** l(I)I */
    public static int l(int arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.w(arg1);
        return arg1;
    }

    /** m(II)I */
    public static int m(int arg1, int arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.n(arg2);
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** n(I)I */
    public static int n(int arg1) throws Throwable {
        arg1 = 4;
        return arg1;
    }

    /** o(IJ)I */
    public static int o(int arg1, long arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.p(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** p(J)I */
    public static int p(long arg1) throws Throwable {
        int iA0 = 0;
        iA0 = 8;
        return iA0;
    }

    /** q(IF)I */
    public static int q(int arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        bits1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.r(Float.intBitsToFloat(bits1));
        arg1 = arg1 + bits1;
        return arg1;
    }

    /** r(F)I */
    public static int r(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        bits0 = 4;
        return bits0;
    }

    /** s(ILcom/google/crypto/tink/shaded/protobuf/S;Lcom/google/crypto/tink/shaded/protobuf/h0;)I */
    public static int s(int arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        arg1 = arg1 * 2;
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.u(arg2, arg3);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** t(Lcom/google/crypto/tink/shaded/protobuf/S;)I */
    public static int t(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) arg1).c();
        return iA0;
    }

    /** u(Lcom/google/crypto/tink/shaded/protobuf/S;Lcom/google/crypto/tink/shaded/protobuf/h0;)I */
    public static int u(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.class);
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) arg1).j(arg2);
        return iA0;
    }

    /** v(II)I */
    public static int v(int arg1, int arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.w(arg2);
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** w(I)I */
    public static int w(int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(arg1);
                    return arg1;
                case 2:
                    arg1 = 10;
                    return arg1;
            }
        }
    }

    /** x(IJ)I */
    public static int x(int arg1, long arg2) throws Throwable {
        int iA1 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
        iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.y(arg2);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** y(J)I */
    public static int y(long arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.X(arg1);
        return iA0;
    }

    /** z(ILcom/google/crypto/tink/shaded/protobuf/E;)I */
    public static int z(int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 1;
        i0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i0);
        i1 = 2;
        i0 = i0 * i1;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.U(i1, arg1);
        i0 = i0 + arg1;
        arg1 = 3;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.A(arg1, arg2);
        i0 = i0 + arg1;
        return i0;
    }

    /** C0(II)V */
    public static void C0(Object self, int arg1, int arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).n0(arg1, arg2);
        return;
    }

    /** D0(I)V */
    public static void D0(Object self, int arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).o0(arg1);
        return;
    }

    /** E0(IJ)V */
    public static void E0(Object self, int arg1, long arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).p0(arg1, arg2);
        return;
    }

    /** F0(J)V */
    public static void F0(Object self, long arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).q0(arg1);
        return;
    }

    /** G0(II)V */
    public static void G0(Object self, int arg1, int arg2) throws Throwable {
        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Y(arg2);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).M0(arg1, arg2);
        return;
    }

    /** H0(I)V */
    public static void H0(Object self, int arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Y(arg1);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).N0(arg1);
        return;
    }

    /** I0(IJ)V */
    public static void I0(Object self, int arg1, long arg2) throws Throwable {
        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Z(arg2);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).O0(arg1, arg2);
        return;
    }

    /** J0(J)V */
    public static void J0(Object self, long arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Z(arg1);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).P0(arg1);
        return;
    }

    /** a0(Ljava/lang/String;Lcom/google/crypto/tink/shaded/protobuf/t0$d;)V */
    public static void a0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.c;
                    o1 = api.java.util.logging.Level.WARNING;
                    o2 = "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!";
                    ((api.java.util.logging.Logger) o0).log(o1, o2, arg2);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    arg1 = ((api.java.lang.String) arg1).getBytes(arg2);
                case 1:
                    try {
                        iA2 = java.lang.reflect.Array.getLength(arg1);
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).N0(iA2);
                        iA2 = java.lang.reflect.Array.getLength(arg1);
                        i0 = 0;
                        o0 = null;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).a(arg1, i0, iA2);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** b0()Z */
    public static int b0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).b;
        return i0;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).e0();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Did not write as much data as expected.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** h0(Z)V */
    public static void h0(Object self, int arg1) throws Throwable {
        arg1 = (byte) arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).f0(arg1);
        return;
    }

    /** j0(ID)V */
    public static void j0(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        bits2 = api.java.lang.Double.doubleToRawLongBits(Double.longBitsToDouble(bits2));
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).p0(arg1, bits2);
        return;
    }

    /** k0(D)V */
    public static void k0(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        bits1 = api.java.lang.Double.doubleToRawLongBits(Double.longBitsToDouble(bits1));
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).q0(bits1);
        return;
    }

    /** l0(II)V */
    public static void l0(Object self, int arg1, int arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).v0(arg1, arg2);
        return;
    }

    /** m0(I)V */
    public static void m0(Object self, int arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).w0(arg1);
        return;
    }

    /** r0(IF)V */
    public static void r0(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        bits2 = api.java.lang.Float.floatToRawIntBits(Float.intBitsToFloat(bits2));
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).n0(arg1, bits2);
        return;
    }

    /** s0(F)V */
    public static void s0(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        bits1 = api.java.lang.Float.floatToRawIntBits(Float.intBitsToFloat(bits1));
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).o0(bits1);
        return;
    }

    /** t0(ILcom/google/crypto/tink/shaded/protobuf/S;Lcom/google/crypto/tink/shaded/protobuf/h0;)V */
    public static void t0(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA2 = 0;
        i0 = 3;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).L0(arg1, i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).u0(arg2, arg3);
        iA2 = 4;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).L0(arg1, iA2);
        return;
    }

    /** u0(Lcom/google/crypto/tink/shaded/protobuf/S;Lcom/google/crypto/tink/shaded/protobuf/h0;)V */
    public static void u0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).e(arg1, o0);
        return;
    }

    /** x0(IJ)V */
    public static void x0(Object self, int arg1, long arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).O0(arg1, arg2);
        return;
    }

    /** y0(J)V */
    public static void y0(Object self, long arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).P0(arg1);
        return;
    }
}
