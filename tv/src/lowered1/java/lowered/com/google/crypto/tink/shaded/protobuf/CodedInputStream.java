package lowered.com.google.crypto.tink.shaded.protobuf;

/** CodedInputStream.java (com.google.crypto.tink.shaded.protobuf.i) */
public abstract class CodedInputStream {
    public static volatile int f;
    public int a;
    public int b;
    public int c;
    /** Lcom/google/crypto/tink/shaded/protobuf/j; */
    public Object d;
    public boolean e;

    /** A()Ljava/lang/String; */
    public abstract String A();

    /** B()I */
    public abstract int B();

    /** C()I */
    public abstract int C();

    /** D()J */
    public abstract long D();

    /** E(I)Z */
    public abstract boolean E(int arg1);

    /** a(I)V */
    public abstract void a(int arg1);

    /** d()I */
    public abstract int d();

    /** e()Z */
    public abstract boolean e();

    /** k(I)V */
    public abstract void k(int arg1);

    /** l(I)I */
    public abstract int l(int arg1);

    /** m()Z */
    public abstract boolean m();

    /** n()Lcom/google/crypto/tink/shaded/protobuf/h; */
    public abstract Object n();

    /** o()D */
    public abstract double o();

    /** p()I */
    public abstract int p();

    /** q()I */
    public abstract int q();

    /** r()J */
    public abstract long r();

    /** s()F */
    public abstract float s();

    /** t()I */
    public abstract int t();

    /** u()J */
    public abstract long u();

    /** v()I */
    public abstract int v();

    /** w()J */
    public abstract long w();

    /** x()I */
    public abstract int x();

    /** y()J */
    public abstract long y();

    /** z()Ljava/lang/String; */
    public abstract String z();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.f;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) self).b = i0;
        i0 = 0x7fffffff;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) self).c = i0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) self).e = i0;
        return;
    }

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/i$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) self).$init();
        return;
    }

    /** b(I)I */
    public static int b(int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 >>> 1;
        arg1 = arg1 & 1;
        arg1 = -arg1;
        arg1 = arg1 ^ i0;
        return arg1;
    }

    /** c(J)J */
    public static long c(long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = 1;
        l0 = arg1 >>> i0;
        l2 = 1L;
        arg1 = arg1 & l2;
        arg1 = -arg1;
        arg1 = arg1 ^ l0;
        return arg1;
    }

    /** f(Ljava/io/InputStream;)Lcom/google/crypto/tink/shaded/protobuf/i; */
    public static Object f(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 4096;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.g(arg1, i0);
        return arg1;
    }

    /** g(Ljava/io/InputStream;I)Lcom/google/crypto/tink/shaded/protobuf/i; */
    public static Object g(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 <= 0) { block = 4; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Internal.d;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.h(arg1);
                    return arg1;
                case 3:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) o0).$init(arg1, arg2, o1);
                    return o0;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "bufferSize must be > 0";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h([B)Lcom/google/crypto/tink/shaded/protobuf/i; */
    public static Object h(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.i(arg1, i1, i0);
        return arg1;
    }

    /** i([BII)Lcom/google/crypto/tink/shaded/protobuf/i; */
    public static Object i(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.j(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** j([BIIZ)Lcom/google/crypto/tink/shaded/protobuf/i; */
    public static Object j(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b.$allocate();
                    i5 = 0;
                    o5 = null;
                    o0 = o6;
                    o1 = arg1;
                    i2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) o0).$init(o1, i2, i3, i4, o5);
                case 1:
                    try {
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) o6).l(arg3);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o6;
                case 3:
                    arg1 = caughtError;
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init$2(arg1);
                    throw (Throwable) oA1;
            }
        }
    }
}
