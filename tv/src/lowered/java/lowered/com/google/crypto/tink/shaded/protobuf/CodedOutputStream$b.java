package lowered.com.google.crypto.tink.shaded.protobuf;

/** CodedOutputStream.java (com.google.crypto.tink.shaded.protobuf.k$b) */
public final class CodedOutputStream$b {
    /** [B */
    public byte[] e;
    public int f;
    public int g;
    public int h;

    /** <init>([BII)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).$init(o0);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = arg2 | arg3;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = arg2 + arg3;
                    i1 = i1 - i2;
                    i0 = i0 | i1;
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e = arg1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).f = arg2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = arg2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).g = i2;
                    return;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) oA2, (api.java.lang.Object) oA3};
                    oA2 = "Array range is invalid. Buffer.length=%d, offset=%d, length=%d";
                    arg1 = api.java.lang.String.format(oA2, arg1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    oA2 = "buffer";
                    ((api.java.lang.NullPointerException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** A0(ILcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void A0(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 1;
        i1 = 3;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(i0, i1);
        i2 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).M0(i2, arg1);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).S0(i1, arg2);
        arg1 = 4;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(i0, arg1);
        return;
    }

    /** B0(ILcom/google/crypto/tink/shaded/protobuf/h;)V */
    public static void B0(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 1;
        i1 = 3;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(i0, i1);
        i2 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).M0(i2, arg1);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).i0(i1, arg2);
        arg1 = 4;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(i0, arg1);
        return;
    }

    /** K0(ILjava/lang/String;)V */
    public static void K0(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(arg1, i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).U0(arg2);
        return;
    }

    /** L0(II)V */
    public static void L0(Object self, int arg1, int arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.c(arg1, arg2);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).N0(arg1);
        return;
    }

    /** M0(II)V */
    public static void M0(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(arg1, i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).N0(arg2);
        return;
    }

    /** N0(I)V */
    public static void N0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & -128;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                        i2 = i1 + 1;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i2;
                        arg1 = (byte) arg1;
                        ((byte[]) o0)[i1] = (byte) arg1;
                        return;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA1 = caughtError;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                        i2 = i1 + 1;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i2;
                        i2 = arg1 & 127;
                        i2 = i2 | 128;
                        i2 = (byte) i2;
                        ((byte[]) o0)[i1] = (byte) i2;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    arg1 = arg1 >>> 7;
                    block = 0; continue;
                case 5:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c.$allocate();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).g;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = 1;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o2 = "Pos: %d, limit: %d, len: %d";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c) o0).$init(o1, oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** O0(IJ)V */
    public static void O0(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(arg1, i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).P0(arg2);
        return;
    }

    /** P0(J)V */
    public static void P0(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.b();
                    i1 = 7;
                    l2 = 0L;
                    l4 = -128L;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e0();
                    i6 = 10;
                    if (i0 < i6) { block = 5; continue; }
                case 2:
                    l6 = arg1 & l4;
                    i0 = Long.compare(l6, l2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                    i2 = i1 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i2;
                    l1 = (long) i1;
                    iA1 = (int) arg1;
                    iA1 = (byte) iA1;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o0, l1, iA1);
                    return;
                case 4:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                    i7 = i6 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i7;
                    l6 = (long) i6;
                    i8 = (int) arg1;
                    i8 = i8 & 127;
                    i8 = i8 | 128;
                    i8 = (byte) i8;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o0, l6, i8);
                    arg1 = arg1 >>> i1;
                    block = 2; continue;
                case 5:
                    l6 = arg1 & l4;
                    i0 = Long.compare(l6, l2);
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                        i2 = i1 + 1;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i2;
                        iA1 = (int) arg1;
                        iA1 = (byte) iA1;
                        ((byte[]) o0)[i1] = (byte) iA1;
                        return;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        oA1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                        i6 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                        i7 = i6 + 1;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i7;
                        i7 = (int) arg1;
                        i7 = i7 & 127;
                        i7 = i7 | 128;
                        i7 = (byte) i7;
                        ((byte[]) o0)[i6] = (byte) i7;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    arg1 = arg1 >>> i1;
                    block = 5; continue;
                case 10:
                    oA2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c.$allocate();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).g;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = 1;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o1 = "Pos: %d, limit: %d, len: %d";
                    o0 = api.java.lang.String.format(o1, o0);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c) oA2).$init(o0, oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** Q0([BII)V */
    public static void Q0(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                        api.java.lang.System.arraycopy(arg1, arg2, o0, i1, arg3);
                        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                        iA1 = iA1 + arg3;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = iA1;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    oA2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c.$allocate();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).g;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    oA3 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) oA3};
                    o0 = "Pos: %d, limit: %d, len: %d";
                    oA3 = api.java.lang.String.format(o0, oA3);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c) oA2).$init(oA3, arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** R0(Lcom/google/crypto/tink/shaded/protobuf/h;)V */
    public static void R0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).N0(i0);
        ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).F(self);
        return;
    }

    /** S0(ILcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void S0(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(arg1, i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).T0(arg2);
        return;
    }

    /** T0(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void T0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) arg1).c();
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).N0(i0);
        ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) arg1).f(self);
        return;
    }

    /** U0(Ljava/lang/String;)V */
    public static void U0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                case 1:
                    try {
                        i1 = ((api.java.lang.String) arg1).length();
                        i1 = i1 * 3;
                        i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i1);
                        i2 = ((api.java.lang.String) arg1).length();
                        i2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i2);
                        if (i2 != i1) { block = 5; continue; }
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.Utf8$d error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = i0 + i2;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i1;
                        o3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                        i4 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e0();
                        i1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.f(arg1, o3, i1, i4);
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i0;
                        i3 = i1 - i0;
                        i3 = i3 - i2;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).N0(i3);
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i1;
                        block = 9; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.Utf8$d error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.Utf8$d error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 8; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.Utf8$d error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.g(arg1);
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).N0(i1);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                        i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                        i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e0();
                        i1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.f(arg1, o1, i2, i3);
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i1;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.Utf8$d error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c) o0).$init(arg1);
                    throw (Throwable) o0;
                case 8:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).a0(arg1, o1);
                case 9:
                    return;
            }
        }
    }

    /** a([BII)V */
    public static void a(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).Q0(arg1, arg2, arg3);
        return;
    }

    /** e0()I */
    public static int e0(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).g;
        i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
        i0 = i0 - i1;
        return i0;
    }

    /** f0(B)V */
    public static void f0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                        i2 = i1 + 1;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i2;
                        ((byte[]) o0)[i1] = (byte) arg1;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    oA1 = caughtError;
                    o0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c.$allocate();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).g;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = 1;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o2 = "Pos: %d, limit: %d, len: %d";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c) o0).$init(o1, oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** g0(IZ)V */
    public static void g0(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(arg1, i0);
        arg1 = (byte) arg2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).f0(arg1);
        return;
    }

    /** i0(ILcom/google/crypto/tink/shaded/protobuf/h;)V */
    public static void i0(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(arg1, i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).R0(arg2);
        return;
    }

    /** n0(II)V */
    public static void n0(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 5;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(arg1, i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).o0(arg2);
        return;
    }

    /** o0(I)V */
    public static void o0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                        i2 = i1 + 1;
                        i3 = arg1 & 255;
                        i3 = (byte) i3;
                        ((byte[]) o0)[i1] = (byte) i3;
                        i3 = i1 + 2;
                        i4 = arg1 >> 8;
                        i4 = i4 & 255;
                        i4 = (byte) i4;
                        ((byte[]) o0)[i2] = (byte) i4;
                        i2 = i1 + 3;
                        i4 = arg1 >> 16;
                        i4 = i4 & 255;
                        i4 = (byte) i4;
                        ((byte[]) o0)[i3] = (byte) i4;
                        i1 = i1 + 4;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i1;
                        arg1 = arg1 >> 24;
                        arg1 = arg1 & 255;
                        arg1 = (byte) arg1;
                        ((byte[]) o0)[i2] = (byte) arg1;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    oA1 = caughtError;
                    o0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c.$allocate();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).g;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = 1;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o2 = "Pos: %d, limit: %d, len: %d";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c) o0).$init(o1, oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** p0(IJ)V */
    public static void p0(Object self, int arg1, long arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(arg1, i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).q0(arg2);
        return;
    }

    /** q0(J)V */
    public static void q0(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).e;
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                        i2 = i1 + 1;
                        i3 = (int) arg1;
                        i3 = i3 & 255;
                        i3 = (byte) i3;
                        ((byte[]) o0)[i1] = (byte) i3;
                        i3 = i1 + 2;
                        i4 = 8;
                        l5 = arg1 >> i4;
                        i5 = (int) l5;
                        i5 = i5 & 255;
                        i5 = (byte) i5;
                        ((byte[]) o0)[i2] = (byte) i5;
                        i2 = i1 + 3;
                        i5 = 16;
                        l5 = arg1 >> i5;
                        i5 = (int) l5;
                        i5 = i5 & 255;
                        i5 = (byte) i5;
                        ((byte[]) o0)[i3] = (byte) i5;
                        i3 = i1 + 4;
                        i5 = 24;
                        l5 = arg1 >> i5;
                        i5 = (int) l5;
                        i5 = i5 & 255;
                        i5 = (byte) i5;
                        ((byte[]) o0)[i2] = (byte) i5;
                        i2 = i1 + 5;
                        i5 = 32;
                        l5 = arg1 >> i5;
                        i5 = (int) l5;
                        i5 = i5 & 255;
                        i5 = (byte) i5;
                        ((byte[]) o0)[i3] = (byte) i5;
                        i3 = i1 + 6;
                        i5 = 40;
                        l5 = arg1 >> i5;
                        i5 = (int) l5;
                        i5 = i5 & 255;
                        i5 = (byte) i5;
                        ((byte[]) o0)[i2] = (byte) i5;
                        i2 = i1 + 7;
                        i5 = 48;
                        l5 = arg1 >> i5;
                        i5 = (int) l5;
                        i5 = i5 & 255;
                        i5 = (byte) i5;
                        ((byte[]) o0)[i3] = (byte) i5;
                        i1 = i1 + i4;
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h = i1;
                        i1 = 56;
                        arg1 = arg1 >> i1;
                        iA1 = (int) arg1;
                        iA1 = iA1 & 255;
                        iA1 = (byte) iA1;
                        ((byte[]) o0)[i2] = (byte) iA1;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    oA1 = caughtError;
                    oA2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c.$allocate();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).h;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).g;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = 1;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o1 = "Pos: %d, limit: %d, len: %d";
                    o0 = api.java.lang.String.format(o1, o0);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$c) oA2).$init(o0, oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** v0(II)V */
    public static void v0(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(arg1, i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).w0(arg2);
        return;
    }

    /** w0(I)V */
    public static void w0(Object self, int arg1) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).N0(arg1);
                    block = 3; continue;
                case 2:
                    l0 = (long) arg1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).P0(l0);
                case 3:
                    return;
            }
        }
    }

    /** z0(ILcom/google/crypto/tink/shaded/protobuf/S;Lcom/google/crypto/tink/shaded/protobuf/h0;)V */
    public static void z0(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        i0 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).L0(arg1, i0);
        oA1 = arg2;
        oA1 = bridge.Runtime.cast(oA1, api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.class);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) oA1).j(arg3);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b) self).N0(arg1);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg3).e(arg2, oA1);
        return;
    }
}
