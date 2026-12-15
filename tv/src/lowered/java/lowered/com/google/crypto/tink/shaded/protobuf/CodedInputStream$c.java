package lowered.com.google.crypto.tink.shaded.protobuf;

/** CodedInputStream.java (com.google.crypto.tink.shaded.protobuf.i$c) */
public final class CodedInputStream$c {
    /** Ljava/io/InputStream; */
    public Object g;
    /** [B */
    public byte[] h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    /** <init>(Ljava/io/InputStream;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) self).$init(o0);
        i0 = 0x7fffffff;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).n = i0;
        o0 = "input";
        api.com.google.crypto.tink.shaded.protobuf.Internal.b(arg1, o0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).g = arg1;
        arg1 = new byte[arg2];
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i = iA1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = iA1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m = iA1;
        return;
    }

    /** <init>(Ljava/io/InputStream;ILcom/google/crypto/tink/shaded/protobuf/i$a;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).$init(arg1, arg2);
        return;
    }

    /** F(Ljava/io/InputStream;)I */
    public static int F(Object arg1) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA0 = ((api.java.io.InputStream) arg1).available();
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA0;
                case 2:
                    arg1 = caughtError;
                    ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg1).j();
                    throw (Throwable) arg1;
            }
        }
    }

    /** G(Ljava/io/InputStream;[BII)I */
    public static int G(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA0 = ((api.java.io.InputStream) arg1).read(arg2, arg3, arg4);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA0;
                case 2:
                    arg1 = caughtError;
                    ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg1).j();
                    throw (Throwable) arg1;
            }
        }
    }

    /** R()V */
    public static void R(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).j;
                    i0 = i0 + i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i = i0;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i1 = i1 + i0;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).n;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    i1 = i1 - i2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).j = i1;
                    i0 = i0 - i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i = i0;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).j = i0;
                case 3:
                    return;
            }
        }
    }

    /** T(Ljava/io/InputStream;J)J */
    public static long T(Object arg1, long arg2) throws Throwable {
        long lA0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        lA0 = ((api.java.io.InputStream) arg1).skip(arg2);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return lA0;
                case 2:
                    arg1 = caughtError;
                    ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg1).j();
                    throw (Throwable) arg1;
            }
        }
    }

    /** X()V */
    public static void X(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i0 = i0 - i1;
                    i1 = 10;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).Y();
                    block = 3; continue;
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).Z();
                case 3:
                    return;
            }
        }
    }

    /** Y()V */
    public static void Y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 10;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i3 = i2 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i3;
                    i1 = ((byte[]) o1)[i2];
                    if (i1 < 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.f();
                    throw (Throwable) o0;
            }
        }
    }

    /** Z()V */
    public static void Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 10;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).I();
                    if (i1 < 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.f();
                    throw (Throwable) o0;
            }
        }
    }

    /** A()Ljava/lang/String; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).O();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i3 = i2 - i1;
                    if (i0 > i3) { block = 3; continue; }
                case 1:
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i3 = i1 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i3;
                    block = 8; continue;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = "";
                    return o0;
                case 5:
                    i1 = 0;
                    o1 = null;
                    if (i0 > i2) { block = 7; continue; }
                case 6:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).S(i0);
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i0;
                    block = 8; continue;
                case 7:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).J(i0, i1);
                case 8:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.e(o2, i1, i0);
                    return o0;
            }
        }
    }

    /** B()I */
    public static int B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).e();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).l = i0;
                    return i0;
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).O();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).l = i0;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(i0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).l;
                    return i0;
                case 4:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.c();
                    throw (Throwable) o0;
            }
        }
    }

    /** C()I */
    public static int C(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).O();
        return i0;
    }

    /** D()J */
    public static long D(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).P();
        return l0;
    }

    /** E(I)Z */
    public static int E(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    if (i0 == i1) { block = 11; continue; }
                case 2:
                    i2 = 2;
                    if (i0 == i2) { block = 10; continue; }
                case 3:
                    i2 = 3;
                    i3 = 4;
                    if (i0 == i2) { block = 9; continue; }
                case 4:
                    if (i0 == i3) { block = 8; continue; }
                case 5:
                    arg1 = 5;
                    if (i0 != arg1) { block = 7; continue; }
                case 6:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).V(i3);
                    return i1;
                case 7:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) oA1;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 9:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).U();
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(arg1);
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.c(arg1, i3);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).a(arg1);
                    return i1;
                case 10:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).O();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).V(arg1);
                    return i1;
                case 11:
                    arg1 = 8;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).V(arg1);
                    return i1;
                case 12:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).X();
                    return i1;
            }
        }
    }

    /** H(I)Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object H(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).K(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(o0);
                    return oA1;
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i2 = i1 - i0;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i3 = i3 + i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m = i3;
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i = i1;
                    i3 = arg1 - i2;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).L(i3);
                    oA1 = new byte[arg1];
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    api.java.lang.System.arraycopy(o4, i0, oA1, i1, i2);
                    o0 = ((api.java.util.List) o3).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, byte[].class);
                    i4 = java.lang.reflect.Array.getLength(o3);
                    api.java.lang.System.arraycopy(o3, i1, oA1, i2, i4);
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i2 = i2 + i3;
                    block = 3; continue;
                case 5:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.D(oA1);
                    return oA1;
            }
        }
    }

    /** I()B */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).S(i0);
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i2 = i1 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i2;
                    i0 = ((byte[]) o0)[i1];
                    return i0;
            }
        }
    }

    /** J(IZ)[B */
    public static Object J(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).K(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.arrays.byte$1) o0).$clone();
                    o0 = oA1;
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                case 3:
                    return o0;
                case 4:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i1 = i0 - arg2;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i2 = i2 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m = i2;
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i = i0;
                    i2 = arg1 - i1;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).L(i2);
                    oA1 = new byte[arg1];
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    api.java.lang.System.arraycopy(o3, arg2, oA1, i0, i1);
                    oA2 = ((api.java.util.List) o2).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) oA2).next();
                    o2 = bridge.Runtime.cast(o2, byte[].class);
                    i3 = java.lang.reflect.Array.getLength(o2);
                    api.java.lang.System.arraycopy(o2, i0, oA1, i1, i3);
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i1 = i1 + i2;
                    block = 5; continue;
                case 7:
                    return oA1;
            }
        }
    }

    /** K(I)[B */
    public static Object K(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.Internal.d;
                    return oA1;
                case 2:
                    if (arg1 < 0) { block = 17; continue; }
                case 3:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i2 = i0 + i1;
                    i2 = i2 + arg1;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) self).c;
                    i3 = i2 - i3;
                    if (i3 > 0) { block = 16; continue; }
                case 4:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).n;
                    if (i2 > i3) { block = 15; continue; }
                case 5:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i0 = i0 - i1;
                    i1 = arg1 - i0;
                    i2 = 4096;
                    if (i1 < i2) { block = 9; continue; }
                case 6:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).g;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c.F(o2);
                    if (i1 > i2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 9:
                    o1 = new byte[arg1];
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i4 = 0;
                    o4 = null;
                    api.java.lang.System.arraycopy(o2, i3, o1, i4, i0);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i2 = i2 + i3;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m = i2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i4;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i = i4;
                case 10:
                    if (i0 >= arg1) { block = 14; continue; }
                case 11:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).g;
                    i3 = arg1 - i0;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c.G(o2, o1, i0, i3);
                    i3 = -1;
                    if (i2 == i3) { block = 13; continue; }
                case 12:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i3 = i3 + i2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m = i3;
                    i0 = i0 + i2;
                    block = 10; continue;
                case 13:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA1;
                case 14:
                    return o1;
                case 15:
                    i3 = i3 - i0;
                    i3 = i3 - i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).V(i3);
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA1;
                case 16:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.l();
                    throw (Throwable) oA1;
                case 17:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA1;
            }
        }
    }

    /** L(I)Ljava/util/List; */
    public static Object L(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 1:
                    if (arg1 <= 0) { block = 8; continue; }
                case 2:
                    i1 = 4096;
                    i1 = api.java.lang.Math.min(arg1, i1);
                    o2 = new byte[i1];
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i1) { block = 7; continue; }
                case 4:
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).g;
                    i5 = i1 - i3;
                    i4 = ((api.java.io.InputStream) o4).read(o2, i3, i5);
                    i5 = -1;
                    if (i4 == i5) { block = 6; continue; }
                case 5:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i5 = i5 + i4;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m = i5;
                    i3 = i3 + i4;
                    block = 3; continue;
                case 6:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA1;
                case 7:
                    arg1 = arg1 - i1;
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** M()I */
    public static int M(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i1 = i1 - i0;
                    i2 = 4;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).S(i2);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i2 = i0 + 4;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i2;
                    i2 = ((byte[]) o1)[i0];
                    i2 = i2 & 255;
                    i3 = i0 + 1;
                    i3 = ((byte[]) o1)[i3];
                    i3 = i3 & 255;
                    i3 = i3 << 8;
                    i2 = i2 | i3;
                    i3 = i0 + 2;
                    i3 = ((byte[]) o1)[i3];
                    i3 = i3 & 255;
                    i3 = i3 << 16;
                    i2 = i2 | i3;
                    i0 = i0 + 3;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    i0 = i0 << 24;
                    i0 = i0 | i2;
                    return i0;
            }
        }
    }

    /** N()J */
    public static long N(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i1 = i1 - i0;
                    i2 = 8;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).S(i2);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i3 = i0 + 8;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i3;
                    i3 = ((byte[]) o1)[i0];
                    l3 = (long) i3;
                    l5 = 255L;
                    l3 = l3 & l5;
                    i7 = i0 + 1;
                    i7 = ((byte[]) o1)[i7];
                    l7 = (long) i7;
                    l7 = l7 & l5;
                    l7 = l7 << i2;
                    l2 = l3 | l7;
                    i4 = i0 + 2;
                    i4 = ((byte[]) o1)[i4];
                    l7 = (long) i4;
                    l7 = l7 & l5;
                    i4 = 16;
                    l7 = l7 << i4;
                    l2 = l2 | l7;
                    i4 = i0 + 3;
                    i4 = ((byte[]) o1)[i4];
                    l7 = (long) i4;
                    l7 = l7 & l5;
                    i4 = 24;
                    l7 = l7 << i4;
                    l2 = l2 | l7;
                    i4 = i0 + 4;
                    i4 = ((byte[]) o1)[i4];
                    l7 = (long) i4;
                    l7 = l7 & l5;
                    i4 = 32;
                    l7 = l7 << i4;
                    l2 = l2 | l7;
                    i4 = i0 + 5;
                    i4 = ((byte[]) o1)[i4];
                    l7 = (long) i4;
                    l7 = l7 & l5;
                    i4 = 40;
                    l7 = l7 << i4;
                    l2 = l2 | l7;
                    i4 = i0 + 6;
                    i4 = ((byte[]) o1)[i4];
                    l7 = (long) i4;
                    l7 = l7 & l5;
                    i4 = 48;
                    l7 = l7 << i4;
                    l2 = l2 | l7;
                    i0 = i0 + 7;
                    i0 = ((byte[]) o1)[i0];
                    l0 = (long) i0;
                    l0 = l0 & l5;
                    i4 = 56;
                    l0 = l0 << i4;
                    l0 = l0 | l2;
                    return l0;
            }
        }
    }

    /** O()I */
    public static int O(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    block = 20; continue;
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i3 = i0 + 1;
                    i4 = ((byte[]) o2)[i0];
                    if (i4 < 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i3;
                    return i4;
                case 4:
                    i1 = i1 - i3;
                    i5 = 9;
                    if (i1 >= i5) { block = 6; continue; }
                case 5:
                    block = 20; continue;
                case 6:
                    i1 = i0 + 2;
                    i3 = ((byte[]) o2)[i3];
                    i3 = i3 << 7;
                    i3 = i3 ^ i4;
                    if (i3 >= 0) { block = 8; continue; }
                case 7:
                    i0 = i3 ^ -128;
                    block = 24; continue;
                case 8:
                    i4 = i0 + 3;
                    i1 = ((byte[]) o2)[i1];
                    i1 = i1 << 14;
                    i1 = i1 ^ i3;
                    if (i1 < 0) { block = 11; continue; }
                case 9:
                    i0 = i1 ^ 16256;
                case 10:
                    i1 = i4;
                    block = 24; continue;
                case 11:
                    i3 = i0 + 4;
                    i4 = ((byte[]) o2)[i4];
                    i4 = i4 << 21;
                    i1 = i1 ^ i4;
                    if (i1 >= 0) { block = 14; continue; }
                case 12:
                    i0 = -2080896;
                    i0 = i0 ^ i1;
                case 13:
                    i1 = i3;
                    block = 24; continue;
                case 14:
                    i4 = i0 + 5;
                    i3 = ((byte[]) o2)[i3];
                    i5 = i3 << 28;
                    i1 = i1 ^ i5;
                    i5 = 0xfe03f80;
                    i1 = i1 ^ i5;
                    if (i3 >= 0) { block = 22; continue; }
                case 15:
                    i3 = i0 + 6;
                    i4 = ((byte[]) o2)[i4];
                    if (i4 >= 0) { block = 23; continue; }
                case 16:
                    i4 = i0 + 7;
                    i3 = ((byte[]) o2)[i3];
                    if (i3 >= 0) { block = 22; continue; }
                case 17:
                    i3 = i0 + 8;
                    i4 = ((byte[]) o2)[i4];
                    if (i4 >= 0) { block = 23; continue; }
                case 18:
                    i4 = i0 + 9;
                    i3 = ((byte[]) o2)[i3];
                    if (i3 >= 0) { block = 22; continue; }
                case 19:
                    i0 = i0 + 10;
                    i2 = ((byte[]) o2)[i4];
                    if (i2 >= 0) { block = 21; continue; }
                case 20:
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).Q();
                    i0 = (int) l0;
                    return i0;
                case 21:
                    i6 = i1;
                    i1 = i0;
                    i0 = i6;
                    block = 24; continue;
                case 22:
                    i0 = i1;
                    block = 10; continue;
                case 23:
                    i0 = i1;
                    block = 13; continue;
                case 24:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i1;
                    return i0;
            }
        }
    }

    /** P()J */
    public static long P(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    block = 24; continue;
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i3 = i0 + 1;
                    i4 = ((byte[]) o2)[i0];
                    if (i4 < 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i3;
                    l0 = (long) i4;
                    return l0;
                case 4:
                    i1 = i1 - i3;
                    i5 = 9;
                    if (i1 >= i5) { block = 6; continue; }
                case 5:
                    block = 24; continue;
                case 6:
                    i1 = i0 + 2;
                    i3 = ((byte[]) o2)[i3];
                    i3 = i3 << 7;
                    i3 = i3 ^ i4;
                    if (i3 >= 0) { block = 8; continue; }
                case 7:
                    i0 = i3 ^ -128;
                    l2 = (long) i0;
                    block = 27; continue;
                case 8:
                    i4 = i0 + 3;
                    i1 = ((byte[]) o2)[i1];
                    i1 = i1 << 14;
                    i1 = i1 ^ i3;
                    if (i1 < 0) { block = 10; continue; }
                case 9:
                    i0 = i1 ^ 16256;
                    l2 = (long) i0;
                    i1 = i4;
                    block = 27; continue;
                case 10:
                    i3 = i0 + 4;
                    i4 = ((byte[]) o2)[i4];
                    i4 = i4 << 21;
                    i1 = i1 ^ i4;
                    if (i1 >= 0) { block = 12; continue; }
                case 11:
                    i0 = -2080896;
                    i0 = i0 ^ i1;
                    l0 = (long) i0;
                    l10 = l0;
                    i1 = i3;
                    l2 = l10;
                    block = 27; continue;
                case 12:
                    l4 = (long) i1;
                    i1 = i0 + 5;
                    i3 = ((byte[]) o2)[i3];
                    l6 = (long) i3;
                    i3 = 28;
                    l6 = l6 << i3;
                    l3 = l4 ^ l6;
                    l5 = 0L;
                    i7 = Long.compare(l3, l5);
                    if (i7 < 0) { block = 15; continue; }
                case 13:
                    l5 = 266354560L;
                case 14:
                    l2 = l3 ^ l5;
                    block = 27; continue;
                case 15:
                    i7 = i0 + 6;
                    i1 = ((byte[]) o2)[i1];
                    l8 = (long) i1;
                    i1 = 35;
                    l8 = l8 << i1;
                    l3 = l3 ^ l8;
                    i1 = Long.compare(l3, l5);
                    if (i1 >= 0) { block = 18; continue; }
                case 16:
                    l0 = -34093383808L;
                case 17:
                    l2 = l3 ^ l0;
                    i1 = i7;
                    block = 27; continue;
                case 18:
                    i1 = i0 + 7;
                    i7 = ((byte[]) o2)[i7];
                    l7 = (long) i7;
                    i9 = 42;
                    l7 = l7 << i9;
                    l3 = l3 ^ l7;
                    i7 = Long.compare(l3, l5);
                    if (i7 < 0) { block = 20; continue; }
                case 19:
                    l5 = 4363953127296L;
                    block = 14; continue;
                case 20:
                    i7 = i0 + 8;
                    i1 = ((byte[]) o2)[i1];
                    l8 = (long) i1;
                    i1 = 49;
                    l8 = l8 << i1;
                    l3 = l3 ^ l8;
                    i1 = Long.compare(l3, l5);
                    if (i1 >= 0) { block = 22; continue; }
                case 21:
                    l0 = -558586000294016L;
                    block = 17; continue;
                case 22:
                    i1 = i0 + 9;
                    i7 = ((byte[]) o2)[i7];
                    l7 = (long) i7;
                    i9 = 56;
                    l7 = l7 << i9;
                    l3 = l3 ^ l7;
                    l7 = 71499008037633920L;
                    l3 = l3 ^ l7;
                    i7 = Long.compare(l3, l5);
                    if (i7 >= 0) { block = 26; continue; }
                case 23:
                    i0 = i0 + 10;
                    i1 = ((byte[]) o2)[i1];
                    l1 = (long) i1;
                    i1 = Long.compare(l1, l5);
                    if (i1 >= 0) { block = 25; continue; }
                case 24:
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).Q();
                    return l0;
                case 25:
                    i1 = i0;
                case 26:
                    l2 = l3;
                case 27:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i1;
                    return l2;
            }
        }
    }

    /** Q()J */
    public static long Q(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = 64;
                    if (i2 >= i3) { block = 5; continue; }
                case 2:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).I();
                    i4 = i3 & 127;
                    l4 = (long) i4;
                    l4 = l4 << i2;
                    l0 = l0 | l4;
                    i3 = i3 & 128;
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    return l0;
                case 4:
                    i2 = i2 + 7;
                    block = 1; continue;
                case 5:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.f();
                    throw (Throwable) o0;
            }
        }
    }

    /** S(I)V */
    public static void S(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).a0(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) self).c;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i0 = i0 - i1;
                    if (arg1 <= i0) { block = 3; continue; }
                case 2:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.l();
                    throw (Throwable) oA1;
                case 3:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA1;
                case 4:
                    return;
            }
        }
    }

    /** U()V */
    public static void U(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).B();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).E(i0);
                    if (i0 != 0) { block = 0; continue; }
                case 2:
                    return;
            }
        }
    }

    /** V(I)V */
    public static void V(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i0 = i0 - i1;
                    if (arg1 > i0) { block = 3; continue; }
                case 1:
                    if (arg1 < 0) { block = 3; continue; }
                case 2:
                    i1 = i1 + arg1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i1;
                    block = 4; continue;
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).W(arg1);
                case 4:
                    return;
            }
        }
    }

    /** W(I)V */
    public static void W(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 19; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i2 = i0 + i1;
                    i2 = i2 + arg1;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).n;
                    if (i2 > i3) { block = 18; continue; }
                case 2:
                    i0 = i0 + i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m = i0;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i0 = i0 - i1;
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i = i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i1;
                case 3:
                    if (i0 >= arg1) { block = 12; continue; }
                case 4:
                    i1 = arg1 - i0;
                case 5:
                    try {
                        o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).g;
                        l3 = (long) i1;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c.T(o2, l3);
                        l5 = 0L;
                        i5 = Long.compare(l1, l5);
                        if (i5 < 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        i3 = Long.compare(l1, l3);
                        if (i3 > 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        if (i5 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        i1 = (int) l1;
                        i0 = i0 + i1;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        oA1 = api.java.lang.IllegalStateException.$allocate();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).g;
                        o4 = ((api.java.lang.Object) o4).$getClass();
                        ((api.java.lang.StringBuilder) o3).append$2(o4);
                        o4 = "#skip returned invalid result: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(l1);
                        o1 = "\nThe InputStream implementation is buggy.";
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.lang.IllegalStateException) oA1).$init(o1);
                        throw (Throwable) oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    oA1 = caughtError;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i1 = i1 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m = i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).R();
                    throw (Throwable) oA1;
                case 12:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i1 = i1 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m = i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).R();
                    if (i0 >= arg1) { block = 17; continue; }
                case 13:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = i0 - i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i0;
                    i0 = 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).S(i0);
                case 14:
                    i2 = arg1 - i1;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    if (i2 <= i3) { block = 16; continue; }
                case 15:
                    i1 = i1 + i3;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i3;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).S(i0);
                    block = 14; continue;
                case 16:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i2;
                case 17:
                    return;
                case 18:
                    i3 = i3 - i0;
                    i3 = i3 - i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).V(i3);
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA1;
                case 19:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA1;
            }
        }
    }

    /** a(I)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).l;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.b();
                    throw (Throwable) oA1;
            }
        }
    }

    /** a0(I)Z */
    public static int a0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = i0 + arg1;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    if (i1 <= i2) { block = 19; continue; }
                case 1:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) self).c;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i1 = i1 - i3;
                    i1 = i1 - i0;
                    i4 = 0;
                    o4 = null;
                    if (arg1 <= i1) { block = 3; continue; }
                case 2:
                    return i4;
                case 3:
                    i3 = i3 + i0;
                    i3 = i3 + arg1;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).n;
                    if (i3 <= i1) { block = 5; continue; }
                case 4:
                    return i4;
                case 5:
                    if (i0 <= 0) { block = 9; continue; }
                case 6:
                    if (i2 <= i0) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i2 = i2 - i0;
                    api.java.lang.System.arraycopy(o1, i0, o1, i4, i2);
                case 8:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i1 = i1 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m = i1;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i1 = i1 - i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i = i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i4;
                case 9:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).g;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i3 = i3 - i2;
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) self).c;
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i5 = i5 - i6;
                    i5 = i5 - i2;
                    i3 = api.java.lang.Math.min(i3, i5);
                    i0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c.G(o0, o1, i2, i3);
                    if (i0 == 0) { block = 18; continue; }
                case 10:
                    i1 = -1;
                    if (i0 < i1) { block = 18; continue; }
                case 11:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 > i1) { block = 18; continue; }
                case 12:
                    if (i0 <= 0) { block = 17; continue; }
                case 13:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i1 = i1 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i = i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).R();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    if (i0 < arg1) { block = 15; continue; }
                case 14:
                    arg1 = 1;
                    block = 16; continue;
                case 15:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).a0(arg1);
                case 16:
                    return arg1;
                case 17:
                    return i4;
                case 18:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).g;
                    o2 = ((api.java.lang.Object) o2).$getClass();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = "#read(byte[]) returned invalid result: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = "\nThe InputStream implementation is buggy.";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 19:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "refillBuffer() called when ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " bytes were already available in buffer";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
        i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
        i0 = i0 + i1;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = 1;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).a0(i0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** k(I)V */
    public static void k(Object self, int arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).n = arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).R();
        return;
    }

    /** l(I)I */
    public static int l(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).m;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i0 = i0 + i1;
                    arg1 = arg1 + i0;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).n;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).n = arg1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).R();
                    return i0;
                case 3:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA1;
                case 4:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA1;
            }
        }
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).P();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** n()Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).O();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = i1 - i2;
                    if (i0 > i1) { block = 3; continue; }
                case 1:
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.g(o1, i2, i0);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i2 = i2 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i2;
                    return o1;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                    return o0;
                case 5:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).H(i0);
                    return o0;
            }
        }
    }

    /** o()D */
    public static double o(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).N();
        l0 = Double.doubleToRawLongBits(api.java.lang.Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(l0);
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).O();
        return i0;
    }

    /** q()I */
    public static int q(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).M();
        return i0;
    }

    /** r()J */
    public static long r(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).N();
        return l0;
    }

    /** s()F */
    public static float s(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).M();
        i0 = Float.floatToRawIntBits(api.java.lang.Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i0);
    }

    /** t()I */
    public static int t(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).O();
        return i0;
    }

    /** u()J */
    public static long u(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).P();
        return l0;
    }

    /** v()I */
    public static int v(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).M();
        return i0;
    }

    /** w()J */
    public static long w(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).N();
        return l0;
    }

    /** x()I */
    public static int x(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).O();
        i0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.b(i0);
        return i0;
    }

    /** y()J */
    public static long y(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).P();
        l0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.c(l0);
        return l0;
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).O();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i1 = i1 - i2;
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.String.$allocate();
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    o4 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o1).$init(o3, i2, i0, o4);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i2 = i2 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i2;
                    return o1;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = "";
                    return o0;
                case 5:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).i;
                    if (i0 > i1) { block = 7; continue; }
                case 6:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).S(i0);
                    o1 = api.java.lang.String.$allocate();
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).h;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    o4 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o1).$init(o2, i3, i0, o4);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k;
                    i2 = i2 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).k = i2;
                    return o1;
                case 7:
                    o1 = api.java.lang.String.$allocate();
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$c) self).J(i0, i2);
                    o2 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o1).$init(o0, o2);
                    return o1;
            }
        }
    }
}
