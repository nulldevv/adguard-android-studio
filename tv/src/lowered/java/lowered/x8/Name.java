package lowered.x8;

/** Name.java (x8.j0) */
public final class Name {
    /** [B */
    public static byte[] k;
    /** [B */
    public static byte[] l;
    /** Lx8/j0; */
    public static Object m;
    /** Lx8/j0; */
    public static Object n;
    /** Ljava/text/DecimalFormat; */
    public static Object o;
    /** [B */
    public static byte[] p;
    /** Lx8/j0; */
    public static Object q;
    /** [B */
    public byte[] e;
    public long i;
    public int j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = new byte[i1];
                    ((byte[]) o2)[i0] = (byte) i0;
                    api.x8.Name.k = o2;
                    i2 = 2;
                    o2 = new byte[i2];
                    ((byte[]) o2)[0] = (byte) 1;
                    ((byte[]) o2)[1] = (byte) 42;
                    api.x8.Name.l = o2;
                    o2 = api.java.text.DecimalFormat.$allocate();
                    ((api.java.text.DecimalFormat) o2).$init();
                    api.x8.Name.o = o2;
                    i3 = 256;
                    o3 = new byte[i3];
                    api.x8.Name.p = o3;
                    i3 = 3;
                    ((api.java.text.DecimalFormat) o2).setMinimumIntegerDigits(i3);
                    i2 = i0;
                case 1:
                    o3 = api.x8.Name.p;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i2 >= i4) { block = 8; continue; }
                case 2:
                    i4 = 65;
                    if (i2 < i4) { block = 6; continue; }
                case 3:
                    i4 = 90;
                    if (i2 <= i4) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i4 = i2 + 32;
                    i4 = (byte) i4;
                    ((byte[]) o3)[i2] = (byte) i4;
                    block = 7; continue;
                case 6:
                    i4 = (byte) i2;
                    ((byte[]) o3)[i2] = (byte) i4;
                case 7:
                    i2 = i2 + i1;
                    block = 1; continue;
                case 8:
                    o2 = api.x8.Name.$allocate();
                    ((api.x8.Name) o2).$init();
                    api.x8.Name.m = o2;
                    o3 = api.x8.Name.k;
                    ((api.x8.Name) o2).f(o3, i0, i1);
                    o2 = api.x8.Name.$allocate();
                    ((api.x8.Name) o2).$init();
                    api.x8.Name.n = o2;
                    o3 = new byte[i0];
                    ((api.x8.Name) o2).e = o3;
                    o2 = api.x8.Name.$allocate();
                    ((api.x8.Name) o2).$init();
                    api.x8.Name.q = o2;
                    o3 = api.x8.Name.l;
                    ((api.x8.Name) o2).f(o3, i0, i1);
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.x8.Name) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lx8/j0;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o14 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.java.lang.Object) self).$init();
                    o3 = "";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 52; continue; }
                case 1:
                    o3 = "@";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o1 = api.x8.Name.n;
                    api.x8.Name.j(o1, o0);
                    block = 5; continue;
                case 4:
                    api.x8.Name.j(o2, o0);
                case 5:
                    return;
                case 6:
                    o3 = ".";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.x8.Name.m;
                    api.x8.Name.j(o1, o0);
                    return;
                case 8:
                    i3 = 64;
                    o3 = new byte[i3];
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = -1;
                    i11 = 1;
                    i12 = 0;
                    o12 = null;
                case 9:
                    i13 = ((api.java.lang.String) arg1).length();
                    o14 = "bad escape";
                    i15 = 3;
                    if (i7 >= i13) { block = 39; continue; }
                case 10:
                    i13 = ((api.java.lang.String) o1).charAt(i7);
                    i13 = (byte) i13;
                    o5 = "label too long";
                    i6 = 63;
                    if (i9 == 0) { block = 27; continue; }
                case 11:
                    i4 = 48;
                    if (i13 < i4) { block = 19; continue; }
                case 12:
                    i4 = 57;
                    if (i13 > i4) { block = 19; continue; }
                case 13:
                    if (i8 >= i15) { block = 19; continue; }
                case 14:
                    i8 = i8 + 1;
                    i12 = i12 * 10;
                    i13 = i13 + -48;
                    i12 = i12 + i13;
                    i4 = 255;
                    if (i12 > i4) { block = 18; continue; }
                case 15:
                    if (i8 >= i15) { block = 17; continue; }
                case 16:
                    block = 37; continue;
                case 17:
                    i13 = (byte) i12;
                    block = 23; continue;
                case 18:
                    o1 = api.x8.Name.u(o1, o14);
                    throw (Throwable) o1;
                case 19:
                    if (i8 <= 0) { block = 23; continue; }
                case 20:
                    if (i8 < i15) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    o1 = api.x8.Name.u(o1, o14);
                    throw (Throwable) o1;
                case 23:
                    if (i11 > i6) { block = 26; continue; }
                case 24:
                    i4 = i11 + 1;
                    ((byte[]) o3)[i11] = (byte) i13;
                    i10 = i11;
                    i9 = 0;
                    o9 = null;
                case 25:
                    i11 = i4;
                    block = 37; continue;
                case 26:
                    o1 = api.x8.Name.u(o1, o5);
                    throw (Throwable) o1;
                case 27:
                    i4 = 92;
                    if (i13 != i4) { block = 29; continue; }
                case 28:
                    i8 = 0;
                    o8 = null;
                    i9 = 1;
                    i12 = 0;
                    o12 = null;
                    block = 37; continue;
                case 29:
                    i4 = 46;
                    if (i13 != i4) { block = 33; continue; }
                case 30:
                    i4 = -1;
                    if (i10 == i4) { block = 32; continue; }
                case 31:
                    i11 = i11 + -1;
                    i5 = (byte) i11;
                    i6 = 0;
                    o6 = null;
                    ((byte[]) o3)[i6] = (byte) i5;
                    i5 = 1;
                    ((api.x8.Name) o0).e(o1, o3, i6, i5);
                    i10 = i4;
                    i11 = 1;
                    block = 37; continue;
                case 32:
                    o2 = "invalid empty label";
                    o1 = api.x8.Name.u(o1, o2);
                    throw (Throwable) o1;
                case 33:
                    i4 = -1;
                    if (i10 != i4) { block = 35; continue; }
                case 34:
                    i10 = i7;
                case 35:
                    if (i11 > i6) { block = 38; continue; }
                case 36:
                    i4 = i11 + 1;
                    ((byte[]) o3)[i11] = (byte) i13;
                    block = 25; continue;
                case 37:
                    i7 = i7 + 1;
                    block = 9; continue;
                case 38:
                    o1 = api.x8.Name.u(o1, o5);
                    throw (Throwable) o1;
                case 39:
                    if (i8 <= 0) { block = 43; continue; }
                case 40:
                    if (i8 < i15) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    o1 = api.x8.Name.u(o1, o14);
                    throw (Throwable) o1;
                case 43:
                    if (i9 != 0) { block = 51; continue; }
                case 44:
                    i4 = -1;
                    if (i10 != i4) { block = 46; continue; }
                case 45:
                    o3 = api.x8.Name.k;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    ((api.x8.Name) o0).e(o1, o3, i5, i4);
                    block = 47; continue;
                case 46:
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    i11 = i11 - i4;
                    i6 = (byte) i11;
                    ((byte[]) o3)[i5] = (byte) i6;
                    ((api.x8.Name) o0).e(o1, o3, i5, i4);
                    i4 = i5;
                case 47:
                    if (o2 == null) { block = 50; continue; }
                case 48:
                    if (i4 != 0) { block = 50; continue; }
                case 49:
                    o3 = ((api.x8.Name) o2).e;
                    i4 = ((api.x8.Name) o2).t(i5);
                    i2 = ((api.x8.Name) arg2).p();
                    ((api.x8.Name) o0).e(o1, o3, i4, i2);
                case 50:
                    return;
                case 51:
                    o1 = api.x8.Name.u(o1, o14);
                    throw (Throwable) o1;
                case 52:
                    o2 = "empty name";
                    o1 = api.x8.Name.u(o1, o2);
                    throw (Throwable) o1;
            }
        }
    }

    /** <init>(Lx8/j0;I)V */
    public static void initialize$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = ((api.x8.Name) arg1).r();
                    if (arg2 > i0) { block = 6; continue; }
                case 1:
                    o1 = ((api.x8.Name) arg1).e;
                    ((api.x8.Name) self).e = o1;
                    i0 = i0 - arg2;
                    ((api.x8.Name) self).v(i0);
                    i1 = 0;
                    o1 = null;
                case 2:
                    i2 = 7;
                    if (i1 >= i2) { block = 5; continue; }
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    i2 = i1 + arg2;
                    i2 = ((api.x8.Name) arg1).t(i2);
                    ((api.x8.Name) self).w(i1, i2);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 5:
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "attempted to remove too many labels";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>(Lx8/s;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 64;
                    o0 = new byte[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 != 0) { block = 18; continue; }
                case 2:
                    i4 = ((api.x8.DNSInput) arg1).j();
                    i5 = i4 & 192;
                    i6 = 1;
                    if (i5 == 0) { block = 13; continue; }
                case 3:
                    i7 = 192;
                    if (i5 != i7) { block = 12; continue; }
                case 4:
                    i5 = ((api.x8.DNSInput) arg1).j();
                    i4 = i4 & -193;
                    i4 = i4 << 8;
                    i5 = i5 + i4;
                    o4 = "verbosecompression";
                    i7 = api.x8.Options.a(o4);
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    o7 = api.java.lang.System.err;
                    o8 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o8).$init();
                    o9 = "currently ";
                    ((api.java.lang.StringBuffer) o8).append(o9);
                    i9 = ((api.x8.DNSInput) arg1).b();
                    ((api.java.lang.StringBuffer) o8).append$2(i9);
                    o9 = ", pointer to ";
                    ((api.java.lang.StringBuffer) o8).append(o9);
                    ((api.java.lang.StringBuffer) o8).append$2(i5);
                    o8 = ((api.java.lang.StringBuffer) o8).$toString();
                    ((api.java.io.PrintStream) o7).println(o8);
                case 6:
                    i7 = ((api.x8.DNSInput) arg1).b();
                    i7 = i7 + -2;
                    if (i5 >= i7) { block = 11; continue; }
                case 7:
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    ((api.x8.DNSInput) arg1).o();
                    i3 = i6;
                case 9:
                    ((api.x8.DNSInput) arg1).c(i5);
                    i4 = api.x8.Options.a(o4);
                    if (i4 == 0) { block = 1; continue; }
                case 10:
                    o4 = api.java.lang.System.err;
                    o6 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o6).$init();
                    o7 = "current name \'";
                    ((api.java.lang.StringBuffer) o6).append(o7);
                    ((api.java.lang.StringBuffer) o6).append$2(self);
                    o7 = "\', seeking to ";
                    ((api.java.lang.StringBuffer) o6).append(o7);
                    ((api.java.lang.StringBuffer) o6).append$2(i5);
                    o5 = ((api.java.lang.StringBuffer) o6).$toString();
                    ((api.java.io.PrintStream) o4).println(o5);
                    block = 1; continue;
                case 11:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "bad compression";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "bad label type";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 13:
                    i5 = ((api.x8.Name) self).p();
                    i7 = 128;
                    if (i5 >= i7) { block = 17; continue; }
                case 14:
                    if (i4 != 0) { block = 16; continue; }
                case 15:
                    o2 = api.x8.Name.k;
                    ((api.x8.Name) self).d(o2, i1, i6);
                    i2 = i6;
                    block = 1; continue;
                case 16:
                    i5 = (byte) i4;
                    ((byte[]) o0)[i1] = (byte) i5;
                    ((api.x8.DNSInput) arg1).d(o0, i6, i4);
                    ((api.x8.Name) self).d(o0, i1, i6);
                    block = 1; continue;
                case 17:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "too many labels";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 18:
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    ((api.x8.DNSInput) arg1).m();
                case 20:
                    return;
            }
        }
    }

    /** i(Lx8/j0;Lx8/j0;)Lx8/j0; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Name) arg1).q();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.x8.Name.$allocate();
                    ((api.x8.Name) o0).$init();
                    api.x8.Name.j(arg1, o0);
                    arg1 = ((api.x8.Name) arg2).e;
                    i1 = 0;
                    o1 = null;
                    i1 = ((api.x8.Name) arg2).t(i1);
                    iA1 = ((api.x8.Name) arg2).p();
                    ((api.x8.Name) o0).d(arg1, i1, iA1);
                    return o0;
            }
        }
    }

    /** j(Lx8/j0;Lx8/j0;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.x8.Name) arg1).t(i0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.x8.Name) arg1).e;
                    ((api.x8.Name) arg2).e = o0;
                    l0 = ((api.x8.Name) arg1).i;
                    ((api.x8.Name) arg2).i = l0;
                    block = 7; continue;
                case 2:
                    i1 = ((api.x8.Name) arg1).t(i0);
                    o2 = ((api.x8.Name) arg1).e;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i2 = i2 - i1;
                    i3 = ((api.x8.Name) arg1).r();
                    o4 = new byte[i2];
                    ((api.x8.Name) arg2).e = o4;
                    o5 = ((api.x8.Name) arg1).e;
                    api.java.lang.System.arraycopy(o5, i1, o4, i0, i2);
                case 3:
                    if (i0 >= i3) { block = 6; continue; }
                case 4:
                    i2 = 7;
                    if (i0 >= i2) { block = 6; continue; }
                case 5:
                    i2 = ((api.x8.Name) arg1).t(i0);
                    i2 = i2 - i1;
                    ((api.x8.Name) arg2).w(i0, i2);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 6:
                    ((api.x8.Name) arg2).v(i3);
                case 7:
                    return;
            }
        }
    }

    /** l(Ljava/lang/String;)Lx8/j0; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = api.x8.Name.o(arg1, o0);
                    } catch (caught.x8.TextParseException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "Invalid name \'";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** o(Ljava/lang/String;Lx8/j0;)Lx8/j0; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "@";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    o0 = ".";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.x8.Name.m;
                    return arg1;
                case 5:
                    o0 = api.x8.Name.$allocate();
                    ((api.x8.Name) o0).$init(arg1, arg2);
                    return o0;
            }
        }
    }

    /** u(Ljava/lang/String;Ljava/lang/String;)Lx8/W0; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.x8.TextParseException.$allocate();
        o1 = api.java.lang.StringBuffer.$allocate();
        ((api.java.lang.StringBuffer) o1).$init();
        o2 = "\'";
        ((api.java.lang.StringBuffer) o1).append(o2);
        ((api.java.lang.StringBuffer) o1).append(arg1);
        arg1 = "\': ";
        ((api.java.lang.StringBuffer) o1).append(arg1);
        ((api.java.lang.StringBuffer) o1).append(arg2);
        arg1 = ((api.java.lang.StringBuffer) o1).$toString();
        ((api.x8.TextParseException) o0).$init(arg1);
        return o0;
    }

    /** A(Lx8/u;Lx8/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    ((api.x8.Name) self).B(arg1);
                    block = 3; continue;
                case 2:
                    ((api.x8.Name) self).z(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** B(Lx8/u;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.x8.Name) self).C();
        ((api.x8.DNSOutput) arg1).f(o0);
        return;
    }

    /** C()[B */
    public static Object C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Name) self).r();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = new byte[i1];
                    return o0;
                case 2:
                    o2 = ((api.x8.Name) self).e;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i3 = ((api.x8.Name) self).t(i1);
                    i2 = i2 - i3;
                    o2 = new byte[i2];
                    i3 = ((api.x8.Name) self).t(i1);
                    i4 = i1;
                    i5 = i4;
                case 3:
                    if (i4 >= i0) { block = 10; continue; }
                case 4:
                    o6 = ((api.x8.Name) self).e;
                    i6 = ((byte[]) o6)[i3];
                    i7 = 63;
                    if (i6 > i7) { block = 9; continue; }
                case 5:
                    i7 = i5 + 1;
                    i3 = i3 + 1;
                    ((byte[]) o2)[i5] = (byte) i6;
                    i5 = i7;
                    i7 = i1;
                case 6:
                    if (i7 >= i6) { block = 8; continue; }
                case 7:
                    i8 = i5 + 1;
                    o9 = api.x8.Name.p;
                    o10 = ((api.x8.Name) self).e;
                    i11 = i3 + 1;
                    i3 = ((byte[]) o10)[i3];
                    i3 = i3 & 255;
                    i3 = ((byte[]) o9)[i3];
                    ((byte[]) o2)[i5] = (byte) i3;
                    i7 = i7 + 1;
                    i5 = i8;
                    i3 = i11;
                    block = 6; continue;
                case 8:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "invalid label";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 10:
                    return o2;
            }
        }
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.x8.Name.class);
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i3 = ((api.x8.Name) self).r();
                    i4 = ((api.x8.Name) o1).r();
                    if (i3 <= i4) { block = 4; continue; }
                case 3:
                    i5 = i4;
                    block = 5; continue;
                case 4:
                    i5 = i3;
                case 5:
                    i6 = 1;
                    i7 = i6;
                case 6:
                    if (i7 > i5) { block = 16; continue; }
                case 7:
                    i8 = i3 - i7;
                    i8 = ((api.x8.Name) o0).t(i8);
                    i9 = i4 - i7;
                    i9 = ((api.x8.Name) o1).t(i9);
                    o10 = ((api.x8.Name) o0).e;
                    i10 = ((byte[]) o10)[i8];
                    o11 = ((api.x8.Name) o1).e;
                    i11 = ((byte[]) o11)[i9];
                    i12 = i2;
                case 8:
                    if (i12 >= i10) { block = 13; continue; }
                case 9:
                    if (i12 >= i11) { block = 13; continue; }
                case 10:
                    o13 = api.x8.Name.p;
                    o14 = ((api.x8.Name) o0).e;
                    i15 = i12 + i8;
                    i15 = i15 + i6;
                    i14 = ((byte[]) o14)[i15];
                    i14 = i14 & 255;
                    i14 = ((byte[]) o13)[i14];
                    o15 = ((api.x8.Name) o1).e;
                    i16 = i12 + i9;
                    i16 = i16 + 1;
                    i15 = ((byte[]) o15)[i16];
                    i15 = i15 & 255;
                    i13 = ((byte[]) o13)[i15];
                    i14 = i14 - i13;
                    if (i14 == 0) { block = 12; continue; }
                case 11:
                    return i14;
                case 12:
                    i12 = i12 + 1;
                    block = 8; continue;
                case 13:
                    if (i10 == i11) { block = 15; continue; }
                case 14:
                    i10 = i10 - i11;
                    return i10;
                case 15:
                    i7 = i7 + 1;
                    block = 6; continue;
                case 16:
                    i3 = i3 - i4;
                    return i3;
            }
        }
    }

    /** d([BII)V */
    public static void d(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Name) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.x8.Name) self).t(i1);
                    i0 = i0 - i2;
                case 3:
                    i4 = arg2;
                    i2 = i1;
                    i3 = i2;
                case 4:
                    if (i2 >= arg3) { block = 8; continue; }
                case 5:
                    i5 = ((byte[]) arg1)[i4];
                    i6 = 63;
                    if (i5 > i6) { block = 7; continue; }
                case 6:
                    i5 = i5 + 1;
                    i4 = i4 + i5;
                    i3 = i3 + i5;
                    i2 = i2 + 1;
                    block = 4; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "invalid label";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 8:
                    i2 = i0 + i3;
                    i4 = 255;
                    if (i2 > i4) { block = 17; continue; }
                case 9:
                    i4 = ((api.x8.Name) self).p();
                    i5 = i4 + arg3;
                    i6 = 128;
                    if (i5 > i6) { block = 16; continue; }
                case 10:
                    o2 = new byte[i2];
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o6 = ((api.x8.Name) self).e;
                    i7 = ((api.x8.Name) self).t(i1);
                    api.java.lang.System.arraycopy(o6, i7, o2, i1, i0);
                case 12:
                    api.java.lang.System.arraycopy(arg1, arg2, o2, i0, i3);
                    ((api.x8.Name) self).e = o2;
                case 13:
                    if (i1 >= arg3) { block = 15; continue; }
                case 14:
                    iA1 = i4 + i1;
                    ((api.x8.Name) self).w(iA1, i0);
                    iA1 = ((byte[]) o2)[i0];
                    iA1 = iA1 + 1;
                    i0 = i0 + iA1;
                    i1 = i1 + 1;
                    block = 13; continue;
                case 15:
                    ((api.x8.Name) self).v(i5);
                    return;
                case 16:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "too many labels";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 17:
                    arg1 = api.x8.NameTooLongException.$allocate();
                    ((api.x8.NameTooLongException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Ljava/lang/String;[BII)V */
    public static void e(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.x8.Name) self).d(arg2, arg3, arg4);
                    } catch (caught.x8.NameTooLongException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg2 = "Name too long";
                    arg1 = api.x8.Name.u(arg1, arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 14; continue; }
                case 3:
                    i1 = (arg1 instanceof api.x8.Name ? 1 : 0);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.x8.Name.class);
                    i1 = ((api.x8.Name) arg1).j;
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    ((api.x8.Name) arg1).$hashCode();
                case 7:
                    i1 = ((api.x8.Name) self).j;
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    ((api.x8.Name) self).$hashCode();
                case 9:
                    i1 = ((api.x8.Name) arg1).j;
                    i2 = ((api.x8.Name) self).j;
                    if (i1 == i2) { block = 11; continue; }
                case 10:
                    return i0;
                case 11:
                    i1 = ((api.x8.Name) arg1).r();
                    i2 = ((api.x8.Name) self).r();
                    if (i1 == i2) { block = 13; continue; }
                case 12:
                    return i0;
                case 13:
                    o1 = ((api.x8.Name) arg1).e;
                    iA1 = ((api.x8.Name) arg1).t(i0);
                    iA1 = ((api.x8.Name) self).k(o1, iA1);
                    return iA1;
                case 14:
                    return i0;
            }
        }
    }

    /** f([BII)V */
    public static void f(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.x8.Name) self).d(arg1, arg2, arg3);
                    } catch (caught.x8.NameTooLongException error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }

    /** g([BI)Ljava/lang/String; */
    public static Object g(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    i1 = arg2 + 1;
                    arg2 = ((byte[]) arg1)[arg2];
                    i2 = i1;
                case 1:
                    i3 = i1 + arg2;
                    if (i2 >= i3) { block = 18; continue; }
                case 2:
                    i3 = ((byte[]) arg1)[i2];
                    i3 = i3 & 255;
                    i4 = 32;
                    i5 = 92;
                    if (i3 <= i4) { block = 16; continue; }
                case 3:
                    i4 = 127;
                    if (i3 < i4) { block = 5; continue; }
                case 4:
                    block = 16; continue;
                case 5:
                    i4 = 34;
                    if (i3 == i4) { block = 15; continue; }
                case 6:
                    i4 = 40;
                    if (i3 == i4) { block = 15; continue; }
                case 7:
                    i4 = 41;
                    if (i3 == i4) { block = 15; continue; }
                case 8:
                    i4 = 46;
                    if (i3 == i4) { block = 15; continue; }
                case 9:
                    i4 = 59;
                    if (i3 == i4) { block = 15; continue; }
                case 10:
                    if (i3 == i5) { block = 15; continue; }
                case 11:
                    i4 = 64;
                    if (i3 == i4) { block = 15; continue; }
                case 12:
                    i4 = 36;
                    if (i3 != i4) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i3 = (char) i3;
                    ((api.java.lang.StringBuffer) o0).append(i3);
                    block = 17; continue;
                case 15:
                    ((api.java.lang.StringBuffer) o0).append(i5);
                    i3 = (char) i3;
                    ((api.java.lang.StringBuffer) o0).append(i3);
                    block = 17; continue;
                case 16:
                    ((api.java.lang.StringBuffer) o0).append(i5);
                    o4 = api.x8.Name.o;
                    l5 = (long) i3;
                    o3 = ((api.java.text.NumberFormat) o4).format(l5);
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 17:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 18:
                    arg1 = ((api.java.lang.StringBuffer) o0).$toString();
                    return arg1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Name) self).j;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.x8.Name) self).t(i0);
                case 3:
                    o2 = ((api.x8.Name) self).e;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 5; continue; }
                case 4:
                    i3 = i0 << 3;
                    o4 = api.x8.Name.p;
                    i2 = ((byte[]) o2)[i1];
                    i2 = i2 & 255;
                    i2 = ((byte[]) o4)[i2];
                    i3 = i3 + i2;
                    i0 = i0 + i3;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    ((api.x8.Name) self).j = i0;
                    return i0;
            }
        }
    }

    /** k([BI)Z */
    public static int k(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o4 = null, o6 = null, o7 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Name) self).r();
                    i1 = 0;
                    o1 = null;
                    i2 = ((api.x8.Name) self).t(i1);
                    i3 = i1;
                case 1:
                    if (i3 >= i0) { block = 12; continue; }
                case 2:
                    o4 = ((api.x8.Name) self).e;
                    i4 = ((byte[]) o4)[i2];
                    i5 = ((byte[]) arg1)[arg2];
                    if (i4 == i5) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = i2 + 1;
                    arg2 = arg2 + 1;
                    i5 = 63;
                    if (i4 > i5) { block = 11; continue; }
                case 5:
                    i5 = i1;
                case 6:
                    if (i5 >= i4) { block = 10; continue; }
                case 7:
                    o6 = api.x8.Name.p;
                    o7 = ((api.x8.Name) self).e;
                    i8 = i2 + 1;
                    i2 = ((byte[]) o7)[i2];
                    i2 = i2 & 255;
                    i2 = ((byte[]) o6)[i2];
                    i7 = arg2 + 1;
                    arg2 = ((byte[]) arg1)[arg2];
                    arg2 = arg2 & 255;
                    arg2 = ((byte[]) o6)[arg2];
                    if (i2 == arg2) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    i5 = i5 + 1;
                    arg2 = i7;
                    i2 = i8;
                    block = 6; continue;
                case 10:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "invalid label";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 12:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** m(Lx8/r;)Lx8/j0; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Record) arg1).o();
                    arg1 = ((api.x8.DNAMERecord) arg1).J();
                    i1 = ((api.x8.Name) self).x(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i1 = ((api.x8.Name) self).r();
                    i2 = ((api.x8.Name) o0).r();
                    i1 = i1 - i2;
                    i2 = ((api.x8.Name) self).s();
                    i0 = ((api.x8.Name) o0).s();
                    i2 = i2 - i0;
                    i0 = 0;
                    o0 = null;
                    i3 = ((api.x8.Name) self).t(i0);
                    i4 = ((api.x8.Name) arg1).r();
                    i5 = ((api.x8.Name) arg1).s();
                    i6 = i2 + i5;
                    i7 = 255;
                    if (i6 > i7) { block = 8; continue; }
                case 3:
                    o7 = api.x8.Name.$allocate();
                    ((api.x8.Name) o7).$init();
                    i1 = i1 + i4;
                    ((api.x8.Name) o7).v(i1);
                    o4 = new byte[i6];
                    ((api.x8.Name) o7).e = o4;
                    o6 = ((api.x8.Name) self).e;
                    api.java.lang.System.arraycopy(o6, i3, o4, i0, i2);
                    arg1 = ((api.x8.Name) arg1).e;
                    o3 = ((api.x8.Name) o7).e;
                    api.java.lang.System.arraycopy(arg1, i0, o3, i2, i5);
                    iA1 = i0;
                case 4:
                    i2 = 7;
                    if (i0 >= i2) { block = 7; continue; }
                case 5:
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    ((api.x8.Name) o7).w(i0, iA1);
                    o2 = ((api.x8.Name) o7).e;
                    i2 = ((byte[]) o2)[iA1];
                    i2 = i2 + 1;
                    iA1 = iA1 + i2;
                    i0 = i0 + 1;
                    block = 4; continue;
                case 7:
                    return o7;
                case 8:
                    arg1 = api.x8.NameTooLongException.$allocate();
                    ((api.x8.NameTooLongException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.x8.Name) self).i;
        l2 = 255L;
        l0 = l0 & l2;
        i0 = (int) l0;
        return i0;
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Name) self).r();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.x8.Name) self).e;
                    i3 = 1;
                    i0 = i0 - i3;
                    i0 = ((api.x8.Name) self).t(i0);
                    i0 = ((byte[]) o2)[i0];
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i1 = i3;
                case 4:
                    return i1;
            }
        }
    }

    /** r()I */
    public static int r(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.x8.Name) self).p();
        return i0;
    }

    /** s()S */
    public static int s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Name) self).p();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.x8.Name) self).e;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = ((api.x8.Name) self).t(i1);
                    i0 = i0 - i1;
                    i0 = (short) i0;
                    return i0;
            }
        }
    }

    /** t(I)I */
    public static int t(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.x8.Name) self).p();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 3:
                    if (arg1 < 0) { block = 11; continue; }
                case 4:
                    i0 = ((api.x8.Name) self).p();
                    if (arg1 >= i0) { block = 11; continue; }
                case 5:
                    i0 = 7;
                    if (arg1 >= i0) { block = 7; continue; }
                case 6:
                    i0 = i0 - arg1;
                    i0 = i0 * 8;
                    l1 = ((api.x8.Name) self).i;
                    l0 = l1 >>> i0;
                    arg1 = (int) l0;
                    arg1 = arg1 & 255;
                    return arg1;
                case 7:
                    i0 = 6;
                    i1 = ((api.x8.Name) self).t(i0);
                case 8:
                    if (i0 >= arg1) { block = 10; continue; }
                case 9:
                    o2 = ((api.x8.Name) self).e;
                    i2 = ((byte[]) o2)[i1];
                    i2 = i2 + 1;
                    i1 = i1 + i2;
                    i0 = i0 + 1;
                    block = 8; continue;
                case 10:
                    return i1;
                case 11:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "label out of range";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.x8.Name) self).y(i0);
        return o0;
    }

    /** v(I)V */
    public static void v(Object self, int arg1) throws Throwable {
        long l0 = 0L, l2 = 0L;
        l0 = ((api.x8.Name) self).i;
        l2 = -256L;
        l0 = l0 & l2;
        l2 = (long) arg1;
        l0 = l0 | l2;
        ((api.x8.Name) self).i = l0;
        return;
    }

    /** w(II)V */
    public static void w(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        long l1 = 0L, l3 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 7;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = i0 - arg1;
                    i0 = i0 * 8;
                    l1 = ((api.x8.Name) self).i;
                    l3 = 255L;
                    l3 = l3 << i0;
                    l3 = ~l3;
                    l1 = l1 & l3;
                    lA1 = (long) arg2;
                    lA1 = lA1 << i0;
                    lA1 = lA1 | l1;
                    ((api.x8.Name) self).i = lA1;
                    return;
            }
        }
    }

    /** x(Lx8/j0;)Z */
    public static int x(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Name) self).r();
                    i1 = ((api.x8.Name) arg1).r();
                    if (i1 <= i0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    if (i1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.x8.Name) self).$equals(arg1);
                    return iA1;
                case 4:
                    o2 = ((api.x8.Name) self).e;
                    i0 = i0 - i1;
                    i0 = ((api.x8.Name) self).t(i0);
                    iA1 = ((api.x8.Name) arg1).k(o2, i0);
                    return iA1;
            }
        }
    }

    /** y(Z)Ljava/lang/String; */
    public static Object y(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Name) self).r();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = "@";
                    return oA1;
                case 2:
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 5; continue; }
                case 3:
                    o2 = ((api.x8.Name) self).e;
                    i3 = ((api.x8.Name) self).t(i1);
                    i2 = ((byte[]) o2)[i3];
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    oA1 = ".";
                    return oA1;
                case 5:
                    o2 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o2).$init();
                    i3 = ((api.x8.Name) self).t(i1);
                case 6:
                    if (i1 >= i0) { block = 15; continue; }
                case 7:
                    o4 = ((api.x8.Name) self).e;
                    i4 = ((byte[]) o4)[i3];
                    i5 = 63;
                    if (i4 > i5) { block = 14; continue; }
                case 8:
                    i5 = 46;
                    if (i4 != 0) { block = 11; continue; }
                case 9:
                    if (arg1 != 0) { block = 15; continue; }
                case 10:
                    ((api.java.lang.StringBuffer) o2).append(i5);
                    block = 15; continue;
                case 11:
                    if (i1 <= 0) { block = 13; continue; }
                case 12:
                    ((api.java.lang.StringBuffer) o2).append(i5);
                case 13:
                    o5 = ((api.x8.Name) self).e;
                    o5 = ((api.x8.Name) self).g(o5, i3);
                    ((api.java.lang.StringBuffer) o2).append(o5);
                    i4 = i4 + 1;
                    i3 = i3 + i4;
                    i1 = i1 + 1;
                    block = 6; continue;
                case 14:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "invalid label";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 15:
                    oA1 = ((api.java.lang.StringBuffer) o2).$toString();
                    return oA1;
            }
        }
    }

    /** z(Lx8/u;Lx8/n;)V */
    public static void z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Name) self).q();
                    if (i0 == 0) { block = 15; continue; }
                case 1:
                    i0 = ((api.x8.Name) self).r();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    i3 = i0 + -1;
                    if (i2 >= i3) { block = 14; continue; }
                case 3:
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    o3 = self;
                    block = 6; continue;
                case 5:
                    o3 = api.x8.Name.$allocate();
                    ((api.x8.Name) o3).$init(self, i2);
                case 6:
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    i4 = ((api.x8.Compression$n) arg2).b(o3);
                    block = 9; continue;
                case 8:
                    i4 = -1;
                case 9:
                    if (i4 < 0) { block = 11; continue; }
                case 10:
                    iA2 = 49152;
                    iA2 = iA2 | i4;
                    ((api.x8.DNSOutput) arg1).i(iA2);
                    return;
                case 11:
                    if (arg2 == null) { block = 13; continue; }
                case 12:
                    i4 = ((api.x8.DNSOutput) arg1).b();
                    ((api.x8.Compression$n) arg2).a(i4, o3);
                case 13:
                    i3 = ((api.x8.Name) self).t(i2);
                    o4 = ((api.x8.Name) self).e;
                    i5 = ((byte[]) o4)[i3];
                    i5 = i5 + 1;
                    ((api.x8.DNSOutput) arg1).g(o4, i3, i5);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 14:
                    ((api.x8.DNSOutput) arg1).l(i1);
                    return;
                case 15:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "toWire() called on non-absolute name";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
