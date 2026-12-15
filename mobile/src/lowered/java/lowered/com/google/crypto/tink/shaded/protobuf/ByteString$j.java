package lowered.com.google.crypto.tink.shaded.protobuf;

/** ByteString.java (com.google.crypto.tink.shaded.protobuf.h$j) */
public final class ByteString$j {
    /** [B */
    public byte[] l;

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.ByteString$i) self).$init();
        ((api.java.lang.Object) arg1).$getClass();
        ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l = arg1;
        return;
    }

    /** F(Lcom/google/crypto/tink/shaded/protobuf/g;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
        i1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).H();
        i2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).size();
        ((api.com.google.crypto.tink.shaded.protobuf.ByteOutput) arg1).a(o0, i1, i2);
        return;
    }

    /** G(Lcom/google/crypto/tink/shaded/protobuf/h;II)Z */
    public static int G(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
                    if (arg3 > i0) { block = 11; continue; }
                case 1:
                    i0 = arg2 + arg3;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
                    if (i0 > i1) { block = 10; continue; }
                case 2:
                    i1 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString$j ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.ByteString$j.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) arg1).l;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).H();
                    i3 = i3 + arg3;
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).H();
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) arg1).H();
                    iA1 = iA1 + arg2;
                case 4:
                    if (arg3 >= i3) { block = 8; continue; }
                case 5:
                    arg2 = ((byte[]) o0)[arg3];
                    i4 = ((byte[]) o1)[iA1];
                    if (arg2 == i4) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    arg3 = arg3 + 1;
                    iA1 = iA1 + 1;
                    block = 4; continue;
                case 8:
                    iA1 = 1;
                    return iA1;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).u(arg2, i0);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).u(i2, arg3);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).$equals(oA2);
                    return iA1;
                case 10:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Ran off end of other: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA2 = ", ";
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Length too large: ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).size();
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** H()I */
    public static int H(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** b(I)B */
    public static int b(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
        arg1 = ((byte[]) o0)[arg1];
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).size();
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o3).size();
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).size();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString$j ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.ByteString$j.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).t();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).t();
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    if (i1 == 0) { block = 13; continue; }
                case 11:
                    if (i0 == i1) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).size();
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).G(arg1, i2, i0);
                    return iA1;
                case 14:
                    iA1 = ((api.java.lang.Object) arg1).$equals(self);
                    return iA1;
            }
        }
    }

    /** j([BIII)V */
    public static void j(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
        api.java.lang.System.arraycopy(o0, arg2, arg1, arg3, arg4);
        return;
    }

    /** k(I)B */
    public static int k(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
        arg1 = ((byte[]) o0)[arg1];
        return arg1;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).H();
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
        i2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).size();
        i2 = i2 + i0;
        i0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.n(o1, i0, i2);
        return i0;
    }

    /** q()Lcom/google/crypto/tink/shaded/protobuf/i; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
        i1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).H();
        i2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).size();
        i3 = 1;
        o0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.j(o0, i1, i2, i3);
        return o0;
    }

    /** r(III)I */
    public static int r(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
        i1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).H();
        i1 = i1 + arg2;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.Internal.i(arg1, o0, i1, arg3);
        return arg1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** u(II)Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object u(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).size();
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ByteString.d(arg1, arg2, i0);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                    return oA1;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$e.$allocate();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).H();
                    i2 = i2 + arg1;
                    ((api.com.google.crypto.tink.shaded.protobuf.ByteString$e) o0).$init(o1, i2, arg2);
                    return o0;
            }
        }
    }

    /** z(Ljava/nio/charset/Charset;)Ljava/lang/String; */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0;
        o0 = api.java.lang.String.$allocate();
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).l;
        i2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).H();
        i3 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) self).size();
        ((api.java.lang.String) o0).$init(o1, i2, i3, arg1);
        return o0;
    }
}
