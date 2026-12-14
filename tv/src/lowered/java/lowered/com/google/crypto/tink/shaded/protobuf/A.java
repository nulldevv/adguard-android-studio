package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.A */
public final class A {
    /** Ljava/nio/charset/Charset; */
    public static Object a;
    /** Ljava/nio/charset/Charset; */
    public static Object b;
    /** Ljava/nio/charset/Charset; */
    public static Object c;
    /** [B */
    public static byte[] d;
    /** Ljava/nio/ByteBuffer; */
    public static Object e;
    /** Lcom/google/crypto/tink/shaded/protobuf/i; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "US-ASCII";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.com.google.crypto.tink.shaded.protobuf.A.a = o0;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.com.google.crypto.tink.shaded.protobuf.A.b = o0;
        o0 = "ISO-8859-1";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.com.google.crypto.tink.shaded.protobuf.A.c = o0;
        i0 = 0;
        o0 = null;
        o0 = new byte[i0];
        api.com.google.crypto.tink.shaded.protobuf.A.d = o0;
        o1 = api.java.nio.ByteBuffer.wrap(o0);
        api.com.google.crypto.tink.shaded.protobuf.A.e = o1;
        o0 = api.com.google.crypto.tink.shaded.protobuf.i.h(o0);
        api.com.google.crypto.tink.shaded.protobuf.A.f = o0;
        return;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object arg1) throws Throwable {
        ((api.java.lang.Object) arg1).$getClass();
        return arg1;
    }

    /** b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Z)I */
    public static int c(int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1231;
                    block = 3; continue;
                case 2:
                    arg1 = 1237;
                case 3:
                    return arg1;
            }
        }
    }

    /** d([B)I */
    public static int d(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.A.e(arg1, i1, i0);
        return iA0;
    }

    /** e([BII)I */
    public static int e(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.A.i(arg3, arg1, arg2, arg3);
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                case 2:
                    return iA0;
            }
        }
    }

    /** f(J)I */
    public static int f(long arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        i0 = 32;
        l0 = arg1 >>> i0;
        arg1 = arg1 ^ l0;
        iA0 = (int) arg1;
        return iA0;
    }

    /** g([B)Z */
    public static int g(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.t0.m(arg1);
        return iA0;
    }

    /** h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.S.class);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.S) arg1).b();
        arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.S.class);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.S$a) arg1).g0(arg2);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.S$a) arg1).o0();
        return arg1;
    }

    /** i(I[BII)I */
    public static int i(int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg3;
                case 1:
                    i1 = arg3 + arg4;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    arg1 = arg1 * 31;
                    i1 = ((byte[]) arg2)[i0];
                    arg1 = arg1 + i1;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return arg1;
            }
        }
    }

    /** j([B)Ljava/lang/String; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.String.$allocate();
        o1 = api.com.google.crypto.tink.shaded.protobuf.A.b;
        ((api.java.lang.String) o0).$init(arg1, o1);
        return o0;
    }
}
