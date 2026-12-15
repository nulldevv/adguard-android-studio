package lowered.s7;

/** CodedInputStream.java (s7.e) */
public final class CodedInputStream {
    /** [B */
    public byte[] a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    /** Ljava/io/InputStream; */
    public Object f;
    public int g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;

    /** <init>(Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.s7.CodedInputStream) self).h = i0;
        i1 = 0x7fffffff;
        ((api.s7.CodedInputStream) self).j = i1;
        i1 = 64;
        ((api.s7.CodedInputStream) self).l = i1;
        i1 = 0x4000000;
        ((api.s7.CodedInputStream) self).m = i1;
        i1 = 4096;
        o1 = new byte[i1];
        ((api.s7.CodedInputStream) self).a = o1;
        ((api.s7.CodedInputStream) self).c = i0;
        ((api.s7.CodedInputStream) self).e = i0;
        ((api.s7.CodedInputStream) self).i = i0;
        ((api.s7.CodedInputStream) self).f = arg1;
        ((api.s7.CodedInputStream) self).b = i0;
        return;
    }

    /** <init>(Ls7/p;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.s7.CodedInputStream) self).h = i0;
        i0 = 0x7fffffff;
        ((api.s7.CodedInputStream) self).j = i0;
        i0 = 64;
        ((api.s7.CodedInputStream) self).l = i0;
        i0 = 0x4000000;
        ((api.s7.CodedInputStream) self).m = i0;
        o0 = ((api.s7.LiteralByteString) arg1).i;
        ((api.s7.CodedInputStream) self).a = o0;
        i0 = ((api.s7.LiteralByteString) arg1).E();
        ((api.s7.CodedInputStream) self).e = i0;
        iA1 = ((api.s7.LiteralByteString) arg1).size();
        i0 = i0 + iA1;
        ((api.s7.CodedInputStream) self).c = i0;
        iA1 = ((api.s7.CodedInputStream) self).e;
        iA1 = -iA1;
        ((api.s7.CodedInputStream) self).i = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.s7.CodedInputStream) self).f = arg1;
        iA1 = 1;
        ((api.s7.CodedInputStream) self).b = iA1;
        return;
    }

    /** B(ILjava/io/InputStream;)I */
    public static int B(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & 128;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = arg1 & 127;
                    i0 = 7;
                case 3:
                    i1 = 32;
                    i2 = -1;
                    if (i0 >= i1) { block = 9; continue; }
                case 4:
                    i1 = ((api.java.io.InputStream) arg2).read();
                    if (i1 == i2) { block = 8; continue; }
                case 5:
                    i2 = i1 & 127;
                    i2 = i2 << i0;
                    arg1 = arg1 | i2;
                    i1 = i1 & 128;
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return arg1;
                case 7:
                    i0 = i0 + 7;
                    block = 3; continue;
                case 8:
                    oA0 = api.s7.InvalidProtocolBufferException.k();
                    throw (Throwable) oA0;
                case 9:
                    i1 = 64;
                    if (i0 >= i1) { block = 15; continue; }
                case 10:
                    i1 = ((api.java.io.InputStream) arg2).read();
                    if (i1 == i2) { block = 14; continue; }
                case 11:
                    i1 = i1 & 128;
                    if (i1 != 0) { block = 13; continue; }
                case 12:
                    return arg1;
                case 13:
                    i0 = i0 + 7;
                    block = 9; continue;
                case 14:
                    oA0 = api.s7.InvalidProtocolBufferException.k();
                    throw (Throwable) oA0;
                case 15:
                    oA0 = api.s7.InvalidProtocolBufferException.f();
                    throw (Throwable) oA0;
            }
        }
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

    /** g(Ljava/io/InputStream;)Ls7/e; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.s7.CodedInputStream.$allocate();
        ((api.s7.CodedInputStream) o0).$init(arg1);
        return o0;
    }

    /** h(Ls7/p;)Ls7/e; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s7.CodedInputStream.$allocate();
                    ((api.s7.CodedInputStream) o0).$init$2(arg1);
                case 1:
                    try {
                        iA0 = ((api.s7.LiteralByteString) arg1).size();
                        ((api.s7.CodedInputStream) o0).j(iA0);
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** A()I */
    public static int A(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i10 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).e;
                    i1 = ((api.s7.CodedInputStream) self).c;
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    block = 20; continue;
                case 2:
                    o2 = ((api.s7.CodedInputStream) self).a;
                    i3 = i0 + 1;
                    i4 = ((byte[]) o2)[i0];
                    if (i4 < 0) { block = 4; continue; }
                case 3:
                    ((api.s7.CodedInputStream) self).e = i3;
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
                    l4 = (long) i3;
                    l6 = 0L;
                    i8 = Long.compare(l4, l6);
                    if (i8 >= 0) { block = 8; continue; }
                case 7:
                    l2 = -128L;
                    l2 = l2 ^ l4;
                    i0 = (int) l2;
                    block = 24; continue;
                case 8:
                    i4 = i0 + 3;
                    i1 = ((byte[]) o2)[i1];
                    i1 = i1 << 14;
                    i1 = i1 ^ i3;
                    l8 = (long) i1;
                    i3 = Long.compare(l8, l6);
                    if (i3 < 0) { block = 11; continue; }
                case 9:
                    l0 = 16256L;
                    l0 = l0 ^ l8;
                    i0 = (int) l0;
                case 10:
                    i1 = i4;
                    block = 24; continue;
                case 11:
                    i3 = i0 + 4;
                    i4 = ((byte[]) o2)[i4];
                    i4 = i4 << 21;
                    i1 = i1 ^ i4;
                    l4 = (long) i1;
                    i6 = Long.compare(l4, l6);
                    if (i6 >= 0) { block = 14; continue; }
                case 12:
                    l0 = -2080896L;
                    l0 = l0 ^ l4;
                    i0 = (int) l0;
                case 13:
                    i1 = i3;
                    block = 24; continue;
                case 14:
                    i4 = i0 + 5;
                    i3 = ((byte[]) o2)[i3];
                    i5 = i3 << 28;
                    i1 = i1 ^ i5;
                    l5 = (long) i1;
                    l7 = 266354560L;
                    l5 = l5 ^ l7;
                    i1 = (int) l5;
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
                    l0 = ((api.s7.CodedInputStream) self).D();
                    i0 = (int) l0;
                    return i0;
                case 21:
                    i10 = i1;
                    i1 = i0;
                    i0 = i10;
                    block = 24; continue;
                case 22:
                    i0 = i1;
                    block = 10; continue;
                case 23:
                    i0 = i1;
                    block = 13; continue;
                case 24:
                    ((api.s7.CodedInputStream) self).e = i1;
                    return i0;
            }
        }
    }

    /** C()J */
    public static long C(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).e;
                    i1 = ((api.s7.CodedInputStream) self).c;
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    block = 25; continue;
                case 2:
                    o2 = ((api.s7.CodedInputStream) self).a;
                    i3 = i0 + 1;
                    i4 = ((byte[]) o2)[i0];
                    if (i4 < 0) { block = 4; continue; }
                case 3:
                    ((api.s7.CodedInputStream) self).e = i3;
                    l0 = (long) i4;
                    return l0;
                case 4:
                    i1 = i1 - i3;
                    i5 = 9;
                    if (i1 >= i5) { block = 6; continue; }
                case 5:
                    block = 25; continue;
                case 6:
                    i1 = i0 + 2;
                    i3 = ((byte[]) o2)[i3];
                    i3 = i3 << 7;
                    i3 = i3 ^ i4;
                    l3 = (long) i3;
                    l5 = 0L;
                    i7 = Long.compare(l3, l5);
                    if (i7 >= 0) { block = 9; continue; }
                case 7:
                    l5 = -128L;
                case 8:
                    l2 = l3 ^ l5;
                    block = 28; continue;
                case 9:
                    i7 = i0 + 3;
                    i1 = ((byte[]) o2)[i1];
                    i1 = i1 << 14;
                    l8 = (long) i1;
                    l3 = l3 ^ l8;
                    i1 = Long.compare(l3, l5);
                    if (i1 < 0) { block = 13; continue; }
                case 10:
                    l0 = 16256L;
                case 11:
                    l2 = l3 ^ l0;
                case 12:
                    i1 = i7;
                    block = 28; continue;
                case 13:
                    i1 = i0 + 4;
                    i7 = ((byte[]) o2)[i7];
                    i7 = i7 << 21;
                    l7 = (long) i7;
                    l3 = l3 ^ l7;
                    i7 = Long.compare(l3, l5);
                    if (i7 >= 0) { block = 15; continue; }
                case 14:
                    l5 = -2080896L;
                    block = 8; continue;
                case 15:
                    i7 = i0 + 5;
                    i1 = ((byte[]) o2)[i1];
                    l8 = (long) i1;
                    i1 = 28;
                    l8 = l8 << i1;
                    l3 = l3 ^ l8;
                    i1 = Long.compare(l3, l5);
                    if (i1 < 0) { block = 17; continue; }
                case 16:
                    l0 = 266354560L;
                    block = 11; continue;
                case 17:
                    i1 = i0 + 6;
                    i7 = ((byte[]) o2)[i7];
                    l7 = (long) i7;
                    i9 = 35;
                    l7 = l7 << i9;
                    l3 = l3 ^ l7;
                    i7 = Long.compare(l3, l5);
                    if (i7 >= 0) { block = 19; continue; }
                case 18:
                    l5 = -34093383808L;
                    block = 8; continue;
                case 19:
                    i7 = i0 + 7;
                    i1 = ((byte[]) o2)[i1];
                    l8 = (long) i1;
                    i1 = 42;
                    l8 = l8 << i1;
                    l3 = l3 ^ l8;
                    i1 = Long.compare(l3, l5);
                    if (i1 < 0) { block = 21; continue; }
                case 20:
                    l0 = 4363953127296L;
                    block = 11; continue;
                case 21:
                    i1 = i0 + 8;
                    i7 = ((byte[]) o2)[i7];
                    l7 = (long) i7;
                    i9 = 49;
                    l7 = l7 << i9;
                    l3 = l3 ^ l7;
                    i7 = Long.compare(l3, l5);
                    if (i7 >= 0) { block = 23; continue; }
                case 22:
                    l5 = -558586000294016L;
                    block = 8; continue;
                case 23:
                    i7 = i0 + 9;
                    i1 = ((byte[]) o2)[i1];
                    l8 = (long) i1;
                    i1 = 56;
                    l8 = l8 << i1;
                    l3 = l3 ^ l8;
                    l8 = 71499008037633920L;
                    l3 = l3 ^ l8;
                    i1 = Long.compare(l3, l5);
                    if (i1 >= 0) { block = 27; continue; }
                case 24:
                    i1 = i0 + 10;
                    i0 = ((byte[]) o2)[i7];
                    l7 = (long) i0;
                    i0 = Long.compare(l7, l5);
                    if (i0 >= 0) { block = 26; continue; }
                case 25:
                    l0 = ((api.s7.CodedInputStream) self).D();
                    return l0;
                case 26:
                    l2 = l3;
                    block = 28; continue;
                case 27:
                    l2 = l3;
                    block = 12; continue;
                case 28:
                    ((api.s7.CodedInputStream) self).e = i1;
                    return l2;
            }
        }
    }

    /** D()J */
    public static long D(Object self) throws Throwable {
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
                    i3 = ((api.s7.CodedInputStream) self).w();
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
                    o0 = api.s7.InvalidProtocolBufferException.f();
                    throw (Throwable) o0;
            }
        }
    }

    /** E()I */
    public static int E(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.CodedInputStream) self).y();
        return i0;
    }

    /** F()J */
    public static long F(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.s7.CodedInputStream) self).z();
        return l0;
    }

    /** G()I */
    public static int G(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.CodedInputStream) self).A();
        i0 = api.s7.CodedInputStream.b(i0);
        return i0;
    }

    /** H()J */
    public static long H(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.s7.CodedInputStream) self).C();
        l0 = api.s7.CodedInputStream.c(l0);
        return l0;
    }

    /** I()Ljava/lang/String; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).A();
                    i1 = ((api.s7.CodedInputStream) self).c;
                    i2 = ((api.s7.CodedInputStream) self).e;
                    i1 = i1 - i2;
                    o3 = "UTF-8";
                    if (i0 > i1) { block = 3; continue; }
                case 1:
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.String.$allocate();
                    o4 = ((api.s7.CodedInputStream) self).a;
                    ((api.java.lang.String) o1).$init$2(o4, i2, i0, o3);
                    i2 = ((api.s7.CodedInputStream) self).e;
                    i2 = i2 + i0;
                    ((api.s7.CodedInputStream) self).e = i2;
                    return o1;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = "";
                    return o0;
                case 5:
                    o1 = api.java.lang.String.$allocate();
                    o0 = ((api.s7.CodedInputStream) self).x(i0);
                    ((api.java.lang.String) o1).$init$2(o0, o3);
                    return o1;
            }
        }
    }

    /** J()Ljava/lang/String; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).A();
                    i1 = ((api.s7.CodedInputStream) self).e;
                    i2 = ((api.s7.CodedInputStream) self).c;
                    i2 = i2 - i1;
                    if (i0 > i2) { block = 3; continue; }
                case 1:
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.s7.CodedInputStream) self).a;
                    i3 = i1 + i0;
                    ((api.s7.CodedInputStream) self).e = i3;
                    block = 6; continue;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = "";
                    return o0;
                case 5:
                    o2 = ((api.s7.CodedInputStream) self).x(i0);
                    i1 = 0;
                    o1 = null;
                case 6:
                    i3 = i1 + i0;
                    i3 = api.s7.Utf8.f(o2, i1, i3);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = api.java.lang.String.$allocate();
                    o4 = "UTF-8";
                    ((api.java.lang.String) o3).$init$2(o2, i1, i0, o4);
                    return o3;
                case 8:
                    o0 = api.s7.InvalidProtocolBufferException.d();
                    throw (Throwable) o0;
            }
        }
    }

    /** K()I */
    public static int K(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).f();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.s7.CodedInputStream) self).g = i0;
                    return i0;
                case 2:
                    i0 = ((api.s7.CodedInputStream) self).A();
                    ((api.s7.CodedInputStream) self).g = i0;
                    i0 = api.s7.WireFormat.a(i0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.s7.CodedInputStream) self).g;
                    return i0;
                case 4:
                    o0 = api.s7.InvalidProtocolBufferException.c();
                    throw (Throwable) o0;
            }
        }
    }

    /** L()I */
    public static int L(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.CodedInputStream) self).A();
        return i0;
    }

    /** M()J */
    public static long M(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.s7.CodedInputStream) self).C();
        return l0;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).c;
                    i1 = ((api.s7.CodedInputStream) self).d;
                    i0 = i0 + i1;
                    ((api.s7.CodedInputStream) self).c = i0;
                    i1 = ((api.s7.CodedInputStream) self).i;
                    i1 = i1 + i0;
                    i2 = ((api.s7.CodedInputStream) self).j;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    i1 = i1 - i2;
                    ((api.s7.CodedInputStream) self).d = i1;
                    i0 = i0 - i1;
                    ((api.s7.CodedInputStream) self).c = i0;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.s7.CodedInputStream) self).d = i0;
                case 3:
                    return;
            }
        }
    }

    /** O(I)V */
    public static void O(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.s7.CodedInputStream) self).T(arg1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.s7.InvalidProtocolBufferException.k();
                    throw (Throwable) oA1;
            }
        }
    }

    /** P(ILs7/f;)Z */
    public static int P(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.s7.WireFormat.b(arg1);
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
                    i2 = 5;
                    if (i0 != i2) { block = 7; continue; }
                case 6:
                    i0 = ((api.s7.CodedInputStream) self).y();
                    ((api.s7.CodedOutputStream) arg2).o0(arg1);
                    ((api.s7.CodedOutputStream) arg2).U(i0);
                    return i1;
                case 7:
                    oA1 = api.s7.InvalidProtocolBufferException.e();
                    throw (Throwable) oA1;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 9:
                    ((api.s7.CodedOutputStream) arg2).o0(arg1);
                    ((api.s7.CodedInputStream) self).Q(arg2);
                    arg1 = api.s7.WireFormat.a(arg1);
                    arg1 = api.s7.WireFormat.c(arg1, i3);
                    ((api.s7.CodedInputStream) self).a(arg1);
                    ((api.s7.CodedOutputStream) arg2).o0(arg1);
                    return i1;
                case 10:
                    o0 = ((api.s7.CodedInputStream) self).l();
                    ((api.s7.CodedOutputStream) arg2).o0(arg1);
                    ((api.s7.CodedOutputStream) arg2).P(o0);
                    return i1;
                case 11:
                    l2 = ((api.s7.CodedInputStream) self).z();
                    ((api.s7.CodedOutputStream) arg2).o0(arg1);
                    ((api.s7.CodedOutputStream) arg2).V(l2);
                    return i1;
                case 12:
                    l2 = ((api.s7.CodedInputStream) self).t();
                    ((api.s7.CodedOutputStream) arg2).o0(arg1);
                    ((api.s7.CodedOutputStream) arg2).z0(l2);
                    return i1;
            }
        }
    }

    /** Q(Ls7/f;)V */
    public static void Q(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).K();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.s7.CodedInputStream) self).P(i0, arg1);
                    if (i0 != 0) { block = 0; continue; }
                case 2:
                    return;
            }
        }
    }

    /** R(I)V */
    public static void R(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).c;
                    i1 = ((api.s7.CodedInputStream) self).e;
                    i0 = i0 - i1;
                    if (arg1 > i0) { block = 3; continue; }
                case 1:
                    if (arg1 < 0) { block = 3; continue; }
                case 2:
                    i1 = i1 + arg1;
                    ((api.s7.CodedInputStream) self).e = i1;
                    block = 4; continue;
                case 3:
                    ((api.s7.CodedInputStream) self).S(arg1);
                case 4:
                    return;
            }
        }
    }

    /** S(I)V */
    public static void S(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.s7.CodedInputStream) self).i;
                    i1 = ((api.s7.CodedInputStream) self).e;
                    i2 = i0 + i1;
                    i2 = i2 + arg1;
                    i3 = ((api.s7.CodedInputStream) self).j;
                    if (i2 > i3) { block = 6; continue; }
                case 2:
                    i0 = ((api.s7.CodedInputStream) self).c;
                    i1 = i0 - i1;
                    ((api.s7.CodedInputStream) self).e = i0;
                    i0 = 1;
                    ((api.s7.CodedInputStream) self).O(i0);
                case 3:
                    i2 = arg1 - i1;
                    i3 = ((api.s7.CodedInputStream) self).c;
                    if (i2 <= i3) { block = 5; continue; }
                case 4:
                    i1 = i1 + i3;
                    ((api.s7.CodedInputStream) self).e = i3;
                    ((api.s7.CodedInputStream) self).O(i0);
                    block = 3; continue;
                case 5:
                    ((api.s7.CodedInputStream) self).e = i2;
                    return;
                case 6:
                    i3 = i3 - i0;
                    i3 = i3 - i1;
                    ((api.s7.CodedInputStream) self).R(i3);
                    oA1 = api.s7.InvalidProtocolBufferException.k();
                    throw (Throwable) oA1;
                case 7:
                    oA1 = api.s7.InvalidProtocolBufferException.g();
                    throw (Throwable) oA1;
            }
        }
    }

    /** T(I)Z */
    public static int T(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).e;
                    i1 = i0 + arg1;
                    i2 = ((api.s7.CodedInputStream) self).c;
                    if (i1 <= i2) { block = 20; continue; }
                case 1:
                    i1 = ((api.s7.CodedInputStream) self).i;
                    i1 = i1 + i0;
                    i1 = i1 + arg1;
                    i3 = ((api.s7.CodedInputStream) self).j;
                    i4 = 0;
                    o4 = null;
                    if (i1 <= i3) { block = 3; continue; }
                case 2:
                    return i4;
                case 3:
                    o1 = ((api.s7.CodedInputStream) self).f;
                    if (o1 == null) { block = 19; continue; }
                case 4:
                    if (i0 <= 0) { block = 8; continue; }
                case 5:
                    if (i2 <= i0) { block = 7; continue; }
                case 6:
                    o1 = ((api.s7.CodedInputStream) self).a;
                    i2 = i2 - i0;
                    api.java.lang.System.arraycopy(o1, i0, o1, i4, i2);
                case 7:
                    i1 = ((api.s7.CodedInputStream) self).i;
                    i1 = i1 + i0;
                    ((api.s7.CodedInputStream) self).i = i1;
                    i1 = ((api.s7.CodedInputStream) self).c;
                    i1 = i1 - i0;
                    ((api.s7.CodedInputStream) self).c = i1;
                    ((api.s7.CodedInputStream) self).e = i4;
                case 8:
                    o0 = ((api.s7.CodedInputStream) self).f;
                    o1 = ((api.s7.CodedInputStream) self).a;
                    i2 = ((api.s7.CodedInputStream) self).c;
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i3 = i3 - i2;
                    i0 = ((api.java.io.InputStream) o0).read(o1, i2, i3);
                    if (i0 == 0) { block = 18; continue; }
                case 9:
                    i1 = -1;
                    if (i0 < i1) { block = 18; continue; }
                case 10:
                    o1 = ((api.s7.CodedInputStream) self).a;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 > i1) { block = 18; continue; }
                case 11:
                    if (i0 <= 0) { block = 19; continue; }
                case 12:
                    i1 = ((api.s7.CodedInputStream) self).c;
                    i1 = i1 + i0;
                    ((api.s7.CodedInputStream) self).c = i1;
                    i0 = ((api.s7.CodedInputStream) self).i;
                    i0 = i0 + arg1;
                    i1 = ((api.s7.CodedInputStream) self).m;
                    i0 = i0 - i1;
                    if (i0 > 0) { block = 17; continue; }
                case 13:
                    ((api.s7.CodedInputStream) self).N();
                    i0 = ((api.s7.CodedInputStream) self).c;
                    if (i0 < arg1) { block = 15; continue; }
                case 14:
                    arg1 = 1;
                    block = 16; continue;
                case 15:
                    arg1 = ((api.s7.CodedInputStream) self).T(arg1);
                case 16:
                    return arg1;
                case 17:
                    oA1 = api.s7.InvalidProtocolBufferException.j();
                    throw (Throwable) oA1;
                case 18:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = 102;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    o2 = "InputStream#read(byte[]) returned invalid result: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = "\nThe InputStream implementation is buggy.";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 19:
                    return i4;
                case 20:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = 77;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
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

    /** a(I)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).g;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.s7.InvalidProtocolBufferException.b();
                    throw (Throwable) oA1;
            }
        }
    }

    /** d(I)V */
    public static void d(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).c;
                    i1 = ((api.s7.CodedInputStream) self).e;
                    i0 = i0 - i1;
                    if (i0 >= arg1) { block = 2; continue; }
                case 1:
                    ((api.s7.CodedInputStream) self).O(arg1);
                case 2:
                    return;
            }
        }
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).j;
                    i1 = 0x7fffffff;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    return i0;
                case 2:
                    i1 = ((api.s7.CodedInputStream) self).i;
                    i2 = ((api.s7.CodedInputStream) self).e;
                    i1 = i1 + i2;
                    i0 = i0 - i1;
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).e;
                    i1 = ((api.s7.CodedInputStream) self).c;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = 1;
                    i1 = ((api.s7.CodedInputStream) self).T(i0);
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

    /** i(I)V */
    public static void i(Object self, int arg1) throws Throwable {
        ((api.s7.CodedInputStream) self).j = arg1;
        ((api.s7.CodedInputStream) self).N();
        return;
    }

    /** j(I)I */
    public static int j(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.s7.CodedInputStream) self).i;
                    i1 = ((api.s7.CodedInputStream) self).e;
                    i0 = i0 + i1;
                    arg1 = arg1 + i0;
                    i0 = ((api.s7.CodedInputStream) self).j;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    ((api.s7.CodedInputStream) self).j = arg1;
                    ((api.s7.CodedInputStream) self).N();
                    return i0;
                case 3:
                    oA1 = api.s7.InvalidProtocolBufferException.k();
                    throw (Throwable) oA1;
                case 4:
                    oA1 = api.s7.InvalidProtocolBufferException.g();
                    throw (Throwable) oA1;
            }
        }
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.s7.CodedInputStream) self).C();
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

    /** l()Ls7/d; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).A();
                    i1 = ((api.s7.CodedInputStream) self).c;
                    i2 = ((api.s7.CodedInputStream) self).e;
                    i1 = i1 - i2;
                    if (i0 > i1) { block = 7; continue; }
                case 1:
                    if (i0 <= 0) { block = 7; continue; }
                case 2:
                    i1 = ((api.s7.CodedInputStream) self).b;
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.s7.CodedInputStream) self).h;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.s7.BoundedByteString.$allocate();
                    o2 = ((api.s7.CodedInputStream) self).a;
                    i3 = ((api.s7.CodedInputStream) self).e;
                    ((api.s7.BoundedByteString) o1).$init(o2, i3, i0);
                    block = 6; continue;
                case 5:
                    o1 = ((api.s7.CodedInputStream) self).a;
                    o1 = api.s7.ByteString.e(o1, i2, i0);
                case 6:
                    i2 = ((api.s7.CodedInputStream) self).e;
                    i2 = i2 + i0;
                    ((api.s7.CodedInputStream) self).e = i2;
                    return o1;
                case 7:
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o0 = api.s7.ByteString.e;
                    return o0;
                case 9:
                    o1 = api.s7.LiteralByteString.$allocate();
                    o0 = ((api.s7.CodedInputStream) self).x(i0);
                    ((api.s7.LiteralByteString) o1).$init(o0);
                    return o1;
            }
        }
    }

    /** m()D */
    public static double m(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.s7.CodedInputStream) self).z();
        l0 = Double.doubleToRawLongBits(api.java.lang.Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(l0);
    }

    /** n()I */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.CodedInputStream) self).A();
        return i0;
    }

    /** o()I */
    public static int o(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.CodedInputStream) self).y();
        return i0;
    }

    /** p()J */
    public static long p(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.s7.CodedInputStream) self).z();
        return l0;
    }

    /** q()F */
    public static float q(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.CodedInputStream) self).y();
        i0 = Float.floatToRawIntBits(api.java.lang.Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i0);
    }

    /** r(ILs7/q$a;Ls7/g;)V */
    public static void r(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).k;
                    i1 = ((api.s7.CodedInputStream) self).l;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = i0 + 1;
                    ((api.s7.CodedInputStream) self).k = i0;
                    ((api.s7.MessageLite$a) arg2).W(self, arg3);
                    iA2 = 4;
                    arg1 = api.s7.WireFormat.c(arg1, iA2);
                    ((api.s7.CodedInputStream) self).a(arg1);
                    arg1 = ((api.s7.CodedInputStream) self).k;
                    arg1 = arg1 + -1;
                    ((api.s7.CodedInputStream) self).k = arg1;
                    return;
                case 2:
                    oA1 = api.s7.InvalidProtocolBufferException.h();
                    throw (Throwable) oA1;
            }
        }
    }

    /** s()I */
    public static int s(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s7.CodedInputStream) self).A();
        return i0;
    }

    /** t()J */
    public static long t(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.s7.CodedInputStream) self).C();
        return l0;
    }

    /** u(Ls7/s;Ls7/g;)Ls7/q; */
    public static Object u(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).A();
                    i1 = ((api.s7.CodedInputStream) self).k;
                    i2 = ((api.s7.CodedInputStream) self).l;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    i0 = ((api.s7.CodedInputStream) self).j(i0);
                    i1 = ((api.s7.CodedInputStream) self).k;
                    i1 = i1 + 1;
                    ((api.s7.CodedInputStream) self).k = i1;
                    arg1 = ((api.s7.Parser) arg1).b(self, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.s7.MessageLite.class);
                    iA2 = 0;
                    arg2 = null;
                    ((api.s7.CodedInputStream) self).a(iA2);
                    iA2 = ((api.s7.CodedInputStream) self).k;
                    iA2 = iA2 + -1;
                    ((api.s7.CodedInputStream) self).k = iA2;
                    ((api.s7.CodedInputStream) self).i(i0);
                    return arg1;
                case 2:
                    arg1 = api.s7.InvalidProtocolBufferException.h();
                    throw (Throwable) arg1;
            }
        }
    }

    /** v(Ls7/q$a;Ls7/g;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).A();
                    i1 = ((api.s7.CodedInputStream) self).k;
                    i2 = ((api.s7.CodedInputStream) self).l;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    i0 = ((api.s7.CodedInputStream) self).j(i0);
                    i1 = ((api.s7.CodedInputStream) self).k;
                    i1 = i1 + 1;
                    ((api.s7.CodedInputStream) self).k = i1;
                    ((api.s7.MessageLite$a) arg1).W(self, arg2);
                    iA1 = 0;
                    arg1 = null;
                    ((api.s7.CodedInputStream) self).a(iA1);
                    iA1 = ((api.s7.CodedInputStream) self).k;
                    iA1 = iA1 + -1;
                    ((api.s7.CodedInputStream) self).k = iA1;
                    ((api.s7.CodedInputStream) self).i(i0);
                    return;
                case 2:
                    arg1 = api.s7.InvalidProtocolBufferException.h();
                    throw (Throwable) arg1;
            }
        }
    }

    /** w()B */
    public static int w(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).e;
                    i1 = ((api.s7.CodedInputStream) self).c;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.s7.CodedInputStream) self).O(i0);
                case 2:
                    o0 = ((api.s7.CodedInputStream) self).a;
                    i1 = ((api.s7.CodedInputStream) self).e;
                    i2 = i1 + 1;
                    ((api.s7.CodedInputStream) self).e = i2;
                    i0 = ((byte[]) o0)[i1];
                    return i0;
            }
        }
    }

    /** x(I)[B */
    public static Object x(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 > 0) { block = 4; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    oA1 = api.s7.Internal.a;
                    return oA1;
                case 3:
                    oA1 = api.s7.InvalidProtocolBufferException.g();
                    throw (Throwable) oA1;
                case 4:
                    i0 = ((api.s7.CodedInputStream) self).i;
                    i1 = ((api.s7.CodedInputStream) self).e;
                    i2 = i0 + i1;
                    i2 = i2 + arg1;
                    i3 = ((api.s7.CodedInputStream) self).j;
                    if (i2 > i3) { block = 22; continue; }
                case 5:
                    i2 = 4096;
                    i3 = 0;
                    o3 = null;
                    if (arg1 >= i2) { block = 7; continue; }
                case 6:
                    o0 = new byte[arg1];
                    i2 = ((api.s7.CodedInputStream) self).c;
                    i2 = i2 - i1;
                    o4 = ((api.s7.CodedInputStream) self).a;
                    api.java.lang.System.arraycopy(o4, i1, o0, i3, i2);
                    i1 = ((api.s7.CodedInputStream) self).c;
                    ((api.s7.CodedInputStream) self).e = i1;
                    arg1 = arg1 - i2;
                    ((api.s7.CodedInputStream) self).d(arg1);
                    o1 = ((api.s7.CodedInputStream) self).a;
                    api.java.lang.System.arraycopy(o1, i3, o0, i2, arg1);
                    ((api.s7.CodedInputStream) self).e = arg1;
                    return o0;
                case 7:
                    i4 = ((api.s7.CodedInputStream) self).c;
                    i0 = i0 + i4;
                    ((api.s7.CodedInputStream) self).i = i0;
                    ((api.s7.CodedInputStream) self).e = i3;
                    ((api.s7.CodedInputStream) self).c = i3;
                    i4 = i4 - i1;
                    i0 = arg1 - i4;
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                case 8:
                    if (i0 <= 0) { block = 18; continue; }
                case 9:
                    i6 = api.java.lang.Math.min(i0, i2);
                    o7 = new byte[i6];
                    i8 = i3;
                case 10:
                    if (i8 >= i6) { block = 17; continue; }
                case 11:
                    o9 = ((api.s7.CodedInputStream) self).f;
                    i10 = -1;
                    if (o9 != null) { block = 13; continue; }
                case 12:
                    i9 = i10;
                    block = 14; continue;
                case 13:
                    i11 = i6 - i8;
                    i9 = ((api.java.io.InputStream) o9).read(o7, i8, i11);
                case 14:
                    if (i9 == i10) { block = 16; continue; }
                case 15:
                    i10 = ((api.s7.CodedInputStream) self).i;
                    i10 = i10 + i9;
                    ((api.s7.CodedInputStream) self).i = i10;
                    i8 = i8 + i9;
                    block = 10; continue;
                case 16:
                    oA1 = api.s7.InvalidProtocolBufferException.k();
                    throw (Throwable) oA1;
                case 17:
                    i0 = i0 - i6;
                    ((api.java.util.List) o5).add(o7);
                    block = 8; continue;
                case 18:
                    oA1 = new byte[arg1];
                    o0 = ((api.s7.CodedInputStream) self).a;
                    api.java.lang.System.arraycopy(o0, i1, oA1, i3, i4);
                    o0 = ((api.java.util.List) o5).iterator();
                case 19:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, byte[].class);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    api.java.lang.System.arraycopy(o1, i3, oA1, i4, i2);
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i4 = i4 + i1;
                    block = 19; continue;
                case 21:
                    return oA1;
                case 22:
                    i3 = i3 - i0;
                    i3 = i3 - i1;
                    ((api.s7.CodedInputStream) self).R(i3);
                    oA1 = api.s7.InvalidProtocolBufferException.k();
                    throw (Throwable) oA1;
            }
        }
    }

    /** y()I */
    public static int y(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).e;
                    i1 = ((api.s7.CodedInputStream) self).c;
                    i1 = i1 - i0;
                    i2 = 4;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    ((api.s7.CodedInputStream) self).O(i2);
                    i0 = ((api.s7.CodedInputStream) self).e;
                case 2:
                    o1 = ((api.s7.CodedInputStream) self).a;
                    i2 = i0 + 4;
                    ((api.s7.CodedInputStream) self).e = i2;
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

    /** z()J */
    public static long z(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.CodedInputStream) self).e;
                    i1 = ((api.s7.CodedInputStream) self).c;
                    i1 = i1 - i0;
                    i2 = 8;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    ((api.s7.CodedInputStream) self).O(i2);
                    i0 = ((api.s7.CodedInputStream) self).e;
                case 2:
                    o1 = ((api.s7.CodedInputStream) self).a;
                    i3 = i0 + 8;
                    ((api.s7.CodedInputStream) self).e = i3;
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
}
