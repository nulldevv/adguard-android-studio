package lowered.s7;

/** LiteralByteString.java (s7.p) */
public final class LiteralByteString {
    /** [B */
    public byte[] i;
    public int j;

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.s7.ByteString) self).$init();
        i0 = 0;
        o0 = null;
        ((api.s7.LiteralByteString) self).j = i0;
        ((api.s7.LiteralByteString) self).i = arg1;
        return;
    }

    /** F(I[BII)I */
    public static int F(int arg1, Object arg2, int arg3, int arg4) throws Throwable {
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

    /** A(Ljava/io/OutputStream;II)V */
    public static void A(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.s7.LiteralByteString) self).i;
        i1 = ((api.s7.LiteralByteString) self).E();
        i1 = i1 + arg2;
        ((api.java.io.OutputStream) arg1).write(o0, i1, arg3);
        return;
    }

    /** C(I)B */
    public static int C(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.s7.LiteralByteString) self).i;
        arg1 = ((byte[]) o0)[arg1];
        return arg1;
    }

    /** D(Ls7/p;II)Z */
    public static int D(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.LiteralByteString) arg1).size();
                    if (arg3 > i0) { block = 9; continue; }
                case 1:
                    i0 = arg2 + arg3;
                    i1 = ((api.s7.LiteralByteString) arg1).size();
                    if (i0 > i1) { block = 8; continue; }
                case 2:
                    o0 = ((api.s7.LiteralByteString) self).i;
                    o1 = ((api.s7.LiteralByteString) arg1).i;
                    i2 = ((api.s7.LiteralByteString) self).E();
                    i2 = i2 + arg3;
                    arg3 = ((api.s7.LiteralByteString) self).E();
                    iA1 = ((api.s7.LiteralByteString) arg1).E();
                    iA1 = iA1 + arg2;
                case 3:
                    if (arg3 >= i2) { block = 7; continue; }
                case 4:
                    arg2 = ((byte[]) o0)[arg3];
                    i3 = ((byte[]) o1)[iA1];
                    if (arg2 == i3) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 6:
                    arg3 = arg3 + 1;
                    iA1 = iA1 + 1;
                    block = 3; continue;
                case 7:
                    iA1 = 1;
                    return iA1;
                case 8:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    iA1 = ((api.s7.LiteralByteString) arg1).size();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = 59;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    o2 = "Ran off end of other: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA2 = ", ";
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = ((api.s7.LiteralByteString) self).size();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 40;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "Length too large: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** E()I */
    public static int E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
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
                    i1 = (arg1 instanceof api.s7.ByteString ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.s7.LiteralByteString) self).size();
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.s7.ByteString.class);
                    i3 = ((api.s7.ByteString) o3).size();
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.s7.LiteralByteString) self).size();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    i0 = (arg1 instanceof api.s7.LiteralByteString ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.s7.LiteralByteString.class);
                    i0 = ((api.s7.LiteralByteString) self).size();
                    iA1 = ((api.s7.LiteralByteString) self).D(arg1, i2, i0);
                    return iA1;
                case 10:
                    i0 = (arg1 instanceof api.s7.RopeByteString ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    iA1 = ((api.java.lang.Object) arg1).$equals(self);
                    return iA1;
                case 12:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.java.lang.String.valueOf(arg1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = ((api.java.lang.String) arg1).length();
                    i2 = i2 + 49;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    o2 = "Has a new type of ByteString been created? Found ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.LiteralByteString) self).j;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.s7.LiteralByteString) self).size();
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.s7.LiteralByteString) self).s(i0, i1, i0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    ((api.s7.LiteralByteString) self).j = i0;
                case 4:
                    return i0;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s7.LiteralByteString) self).p();
        return o0;
    }

    /** j([BIII)V */
    public static void j(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.s7.LiteralByteString) self).i;
        api.java.lang.System.arraycopy(o0, arg2, arg1, arg3, arg4);
        return;
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0;
        i0 = ((api.s7.LiteralByteString) self).E();
        o1 = ((api.s7.LiteralByteString) self).i;
        i2 = ((api.s7.LiteralByteString) self).size();
        i2 = i2 + i0;
        i0 = api.s7.Utf8.f(o1, i0, i2);
        return i0;
    }

    /** p()Ls7/d$a; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.s7.LiteralByteString$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s7.LiteralByteString$b) o0).$init(self, o1);
        return o0;
    }

    /** q()Ls7/e; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.s7.CodedInputStream.h(self);
        return o0;
    }

    /** s(III)I */
    public static int s(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.s7.LiteralByteString) self).i;
        i1 = ((api.s7.LiteralByteString) self).E();
        i1 = i1 + arg2;
        arg1 = api.s7.LiteralByteString.F(arg1, o0, i1, arg3);
        return arg1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.s7.LiteralByteString) self).i;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** t(III)I */
    public static int t(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        i0 = ((api.s7.LiteralByteString) self).E();
        i0 = i0 + arg2;
        oA2 = ((api.s7.LiteralByteString) self).i;
        arg3 = arg3 + i0;
        arg1 = api.s7.Utf8.g(arg1, oA2, i0, arg3);
        return arg1;
    }

    /** v()I */
    public static int v(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.LiteralByteString) self).j;
        return i0;
    }

    /** x(Ljava/lang/String;)Ljava/lang/String; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0;
        o0 = api.java.lang.String.$allocate();
        o1 = ((api.s7.LiteralByteString) self).i;
        i2 = ((api.s7.LiteralByteString) self).E();
        i3 = ((api.s7.LiteralByteString) self).size();
        ((api.java.lang.String) o0).$init$2(o1, i2, i3, arg1);
        return o0;
    }
}
