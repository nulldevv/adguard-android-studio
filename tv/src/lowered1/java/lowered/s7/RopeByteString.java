package lowered.s7;

/** RopeByteString.java (s7.u) */
public final class RopeByteString {
    /** [I */
    public static int[] o;
    public int i;
    /** Ls7/d; */
    public Object j;
    /** Ls7/d; */
    public Object k;
    public int l;
    public int m;
    public int n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 1;
                    i2 = i1;
                case 1:
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    o3 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.List) o0).add(o3);
                    i2 = i2 + i1;
                    i4 = i2;
                    i2 = i1;
                    i1 = i4;
                    block = 1; continue;
                case 3:
                    i1 = 0x7fffffff;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.List) o0).add(o1);
                    i1 = ((api.java.util.List) o0).size();
                    o1 = new int[i1];
                    api.s7.RopeByteString.o = o1;
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = api.s7.RopeByteString.o;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.List) o0).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    ((int[]) o2)[i1] = i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** <init>(Ls7/d;Ls7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        ((api.s7.ByteString) self).$init();
        i0 = 0;
        o0 = null;
        ((api.s7.RopeByteString) self).n = i0;
        ((api.s7.RopeByteString) self).j = arg1;
        ((api.s7.RopeByteString) self).k = arg2;
        i0 = ((api.s7.ByteString) arg1).size();
        ((api.s7.RopeByteString) self).l = i0;
        i1 = ((api.s7.ByteString) arg2).size();
        i0 = i0 + i1;
        ((api.s7.RopeByteString) self).i = i0;
        iA1 = ((api.s7.ByteString) arg1).k();
        iA2 = ((api.s7.ByteString) arg2).k();
        iA1 = api.java.lang.Math.max(iA1, iA2);
        iA1 = iA1 + 1;
        ((api.s7.RopeByteString) self).m = iA1;
        return;
    }

    /** <init>(Ls7/d;Ls7/d;Ls7/u$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.s7.RopeByteString) self).$init(arg1, arg2);
        return;
    }

    /** C(Ls7/u;)Ls7/d; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.s7.RopeByteString) arg1).j;
        return arg1;
    }

    /** D(Ls7/u;)Ls7/d; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.s7.RopeByteString) arg1).k;
        return arg1;
    }

    /** E()[I */
    public static Object E() throws Throwable {
        Object o0 = null;
        o0 = api.s7.RopeByteString.o;
        return o0;
    }

    /** F(Ls7/d;Ls7/d;)Ls7/d; */
    public static Object F(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.s7.RopeByteString ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.s7.RopeByteString.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = ((api.s7.ByteString) arg2).size();
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 19; continue;
                case 5:
                    i2 = ((api.s7.ByteString) arg1).size();
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    arg1 = arg2;
                    block = 19; continue;
                case 7:
                    i2 = ((api.s7.ByteString) arg1).size();
                    i3 = ((api.s7.ByteString) arg2).size();
                    i2 = i2 + i3;
                    i3 = 128;
                    if (i2 >= i3) { block = 9; continue; }
                case 8:
                    arg1 = api.s7.RopeByteString.G(arg1, arg2);
                    block = 19; continue;
                case 9:
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o4 = ((api.s7.RopeByteString) o0).k;
                    i4 = ((api.s7.ByteString) o4).size();
                    i5 = ((api.s7.ByteString) arg2).size();
                    i4 = i4 + i5;
                    if (i4 >= i3) { block = 12; continue; }
                case 11:
                    arg1 = ((api.s7.RopeByteString) o0).k;
                    arg1 = api.s7.RopeByteString.G(arg1, arg2);
                    arg2 = api.s7.RopeByteString.$allocate();
                    o0 = ((api.s7.RopeByteString) o0).j;
                    ((api.s7.RopeByteString) arg2).$init(o0, arg1);
                    block = 6; continue;
                case 12:
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    o3 = ((api.s7.RopeByteString) o0).j;
                    i3 = ((api.s7.ByteString) o3).k();
                    o4 = ((api.s7.RopeByteString) o0).k;
                    i4 = ((api.s7.ByteString) o4).k();
                    if (i3 <= i4) { block = 16; continue; }
                case 14:
                    i3 = ((api.s7.RopeByteString) o0).k();
                    i4 = ((api.s7.ByteString) arg2).k();
                    if (i3 <= i4) { block = 16; continue; }
                case 15:
                    arg1 = api.s7.RopeByteString.$allocate();
                    o1 = ((api.s7.RopeByteString) o0).k;
                    ((api.s7.RopeByteString) arg1).$init(o1, arg2);
                    arg2 = api.s7.RopeByteString.$allocate();
                    o0 = ((api.s7.RopeByteString) o0).j;
                    ((api.s7.RopeByteString) arg2).$init(o0, arg1);
                    block = 6; continue;
                case 16:
                    i0 = ((api.s7.ByteString) arg1).k();
                    i3 = ((api.s7.ByteString) arg2).k();
                    i0 = api.java.lang.Math.max(i0, i3);
                    i0 = i0 + 1;
                    o3 = api.s7.RopeByteString.o;
                    i0 = ((int[]) o3)[i0];
                    if (i2 < i0) { block = 18; continue; }
                case 17:
                    o0 = api.s7.RopeByteString.$allocate();
                    ((api.s7.RopeByteString) o0).$init(arg1, arg2);
                    arg1 = o0;
                    block = 19; continue;
                case 18:
                    o0 = api.s7.RopeByteString$b.$allocate();
                    ((api.s7.RopeByteString$b) o0).$init(o1);
                    arg1 = api.s7.RopeByteString$b.a(o0, arg1, arg2);
                case 19:
                    return arg1;
            }
        }
    }

    /** G(Ls7/d;Ls7/d;)Ls7/p; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = ((api.s7.ByteString) arg1).size();
        i1 = ((api.s7.ByteString) arg2).size();
        i2 = i0 + i1;
        o2 = new byte[i2];
        i3 = 0;
        o3 = null;
        ((api.s7.ByteString) arg1).h(o2, i3, i3, i0);
        ((api.s7.ByteString) arg2).h(o2, i3, i0, i1);
        arg1 = api.s7.LiteralByteString.$allocate();
        ((api.s7.LiteralByteString) arg1).$init(o2);
        return arg1;
    }

    /** A(Ljava/io/OutputStream;II)V */
    public static void A(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + arg3;
                    i1 = ((api.s7.RopeByteString) self).l;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.s7.RopeByteString) self).j;
                    ((api.s7.ByteString) o0).A(arg1, arg2, arg3);
                    block = 5; continue;
                case 2:
                    if (arg2 < i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.s7.RopeByteString) self).k;
                    arg2 = arg2 - i1;
                    ((api.s7.ByteString) o0).A(arg1, arg2, arg3);
                    block = 5; continue;
                case 4:
                    i1 = i1 - arg2;
                    o0 = ((api.s7.RopeByteString) self).j;
                    ((api.s7.ByteString) o0).A(arg1, arg2, i1);
                    oA2 = ((api.s7.RopeByteString) self).k;
                    i0 = 0;
                    o0 = null;
                    arg3 = arg3 - i1;
                    ((api.s7.ByteString) oA2).A(arg1, i0, arg3);
                case 5:
                    return;
            }
        }
    }

    /** H(Ls7/d;)Z */
    public static int H(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s7.RopeByteString$c.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.s7.RopeByteString$c) o0).$init(self, o1);
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.s7.LiteralByteString.class);
                    o3 = api.s7.RopeByteString$c.$allocate();
                    ((api.s7.RopeByteString$c) o3).$init(arg1, o1);
                    arg1 = ((api.java.util.Iterator) o3).next();
                    arg1 = bridge.Runtime.cast(arg1, api.s7.LiteralByteString.class);
                    i1 = 0;
                    o1 = null;
                    i4 = i1;
                    i5 = i4;
                    i6 = i5;
                case 1:
                    i7 = ((api.s7.LiteralByteString) o2).size();
                    i7 = i7 - i4;
                    i8 = ((api.s7.LiteralByteString) arg1).size();
                    i8 = i8 - i5;
                    i9 = api.java.lang.Math.min(i7, i8);
                    if (i4 != 0) { block = 3; continue; }
                case 2:
                    i10 = ((api.s7.LiteralByteString) o2).D(arg1, i5, i9);
                    block = 4; continue;
                case 3:
                    i10 = ((api.s7.LiteralByteString) arg1).D(o2, i4, i9);
                case 4:
                    if (i10 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i6 = i6 + i9;
                    i10 = ((api.s7.RopeByteString) self).i;
                    if (i6 < i10) { block = 10; continue; }
                case 7:
                    if (i6 != i10) { block = 9; continue; }
                case 8:
                    iA1 = 1;
                    return iA1;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    if (i9 != i7) { block = 12; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.s7.LiteralByteString.class);
                    i4 = i1;
                    block = 13; continue;
                case 12:
                    i4 = i4 + i9;
                case 13:
                    if (i9 != i8) { block = 15; continue; }
                case 14:
                    arg1 = ((api.java.util.Iterator) o3).next();
                    arg1 = bridge.Runtime.cast(arg1, api.s7.LiteralByteString.class);
                    i5 = i1;
                    block = 1; continue;
                case 15:
                    i5 = i5 + i9;
                    block = 1; continue;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null;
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
                    arg1 = bridge.Runtime.cast(arg1, api.s7.ByteString.class);
                    i1 = ((api.s7.RopeByteString) self).i;
                    i3 = ((api.s7.ByteString) arg1).size();
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.s7.RopeByteString) self).i;
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    i0 = ((api.s7.RopeByteString) self).n;
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    i0 = ((api.s7.ByteString) arg1).v();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    i1 = ((api.s7.RopeByteString) self).n;
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    iA1 = ((api.s7.RopeByteString) self).H(arg1);
                    return iA1;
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
                    i0 = ((api.s7.RopeByteString) self).n;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.s7.RopeByteString) self).i;
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.s7.RopeByteString) self).s(i0, i1, i0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    ((api.s7.RopeByteString) self).n = i0;
                case 4:
                    return i0;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s7.RopeByteString) self).p();
        return o0;
    }

    /** j([BIII)V */
    public static void j(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + arg4;
                    i1 = ((api.s7.RopeByteString) self).l;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.s7.RopeByteString) self).j;
                    ((api.s7.ByteString) o0).j(arg1, arg2, arg3, arg4);
                    block = 5; continue;
                case 2:
                    if (arg2 < i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.s7.RopeByteString) self).k;
                    arg2 = arg2 - i1;
                    ((api.s7.ByteString) o0).j(arg1, arg2, arg3, arg4);
                    block = 5; continue;
                case 4:
                    i1 = i1 - arg2;
                    o0 = ((api.s7.RopeByteString) self).j;
                    ((api.s7.ByteString) o0).j(arg1, arg2, arg3, i1);
                    oA2 = ((api.s7.RopeByteString) self).k;
                    arg3 = arg3 + i1;
                    arg4 = arg4 - i1;
                    i0 = 0;
                    o0 = null;
                    ((api.s7.ByteString) oA2).j(arg1, i0, arg3, arg4);
                case 5:
                    return;
            }
        }
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.RopeByteString) self).m;
        return i0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.RopeByteString) self).i;
                    o1 = api.s7.RopeByteString.o;
                    i2 = ((api.s7.RopeByteString) self).m;
                    i1 = ((int[]) o1)[i2];
                    if (i0 < i1) { block = 2; continue; }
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

    /** n()Z */
    public static int n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s7.RopeByteString) self).j;
                    i1 = ((api.s7.RopeByteString) self).l;
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.s7.ByteString) o0).t(i2, i2, i1);
                    o1 = ((api.s7.RopeByteString) self).k;
                    i3 = ((api.s7.ByteString) o1).size();
                    i0 = ((api.s7.ByteString) o1).t(i0, i2, i3);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i2 = 1;
                case 2:
                    return i2;
            }
        }
    }

    /** p()Ls7/d$a; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.s7.RopeByteString$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s7.RopeByteString$d) o0).$init(self, o1);
        return o0;
    }

    /** q()Ls7/e; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.s7.RopeByteString$e.$allocate();
        ((api.s7.RopeByteString$e) o0).$init(self);
        o0 = api.s7.CodedInputStream.g(o0);
        return o0;
    }

    /** s(III)I */
    public static int s(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + arg3;
                    i1 = ((api.s7.RopeByteString) self).l;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.s7.RopeByteString) self).j;
                    arg1 = ((api.s7.ByteString) o0).s(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    if (arg2 < i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.s7.RopeByteString) self).k;
                    arg2 = arg2 - i1;
                    arg1 = ((api.s7.ByteString) o0).s(arg1, arg2, arg3);
                    return arg1;
                case 4:
                    i1 = i1 - arg2;
                    o0 = ((api.s7.RopeByteString) self).j;
                    arg1 = ((api.s7.ByteString) o0).s(arg1, arg2, i1);
                    oA2 = ((api.s7.RopeByteString) self).k;
                    i0 = 0;
                    o0 = null;
                    arg3 = arg3 - i1;
                    arg1 = ((api.s7.ByteString) oA2).s(arg1, i0, arg3);
                    return arg1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.RopeByteString) self).i;
        return i0;
    }

    /** t(III)I */
    public static int t(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + arg3;
                    i1 = ((api.s7.RopeByteString) self).l;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.s7.RopeByteString) self).j;
                    arg1 = ((api.s7.ByteString) o0).t(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    if (arg2 < i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.s7.RopeByteString) self).k;
                    arg2 = arg2 - i1;
                    arg1 = ((api.s7.ByteString) o0).t(arg1, arg2, arg3);
                    return arg1;
                case 4:
                    i1 = i1 - arg2;
                    o0 = ((api.s7.RopeByteString) self).j;
                    arg1 = ((api.s7.ByteString) o0).t(arg1, arg2, i1);
                    oA2 = ((api.s7.RopeByteString) self).k;
                    i0 = 0;
                    o0 = null;
                    arg3 = arg3 - i1;
                    arg1 = ((api.s7.ByteString) oA2).t(arg1, i0, arg3);
                    return arg1;
            }
        }
    }

    /** v()I */
    public static int v(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.RopeByteString) self).n;
        return i0;
    }

    /** x(Ljava/lang/String;)Ljava/lang/String; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.String.$allocate();
        o1 = ((api.s7.ByteString) self).w();
        ((api.java.lang.String) o0).$init$2(o1, arg1);
        return o0;
    }
}
