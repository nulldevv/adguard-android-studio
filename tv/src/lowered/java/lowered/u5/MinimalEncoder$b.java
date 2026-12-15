package lowered.u5;

/** MinimalEncoder.java (u5.k$b) */
public final class MinimalEncoder$b {
    /** [I */
    public static int[] g;
    /** [I */
    public static int[] h;
    /** [I */
    public static int[] i;
    /** Lu5/k$c; */
    public Object a;
    /** Lu5/k$d; */
    public Object b;
    public int c;
    public int d;
    /** Lu5/k$b; */
    public Object e;
    public int f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 28;
        o0 = new int[i0];
        ((int[]) o0)[0] = 3;
        ((int[]) o0)[1] = 5;
        ((int[]) o0)[2] = 8;
        ((int[]) o0)[3] = 10;
        ((int[]) o0)[4] = 12;
        ((int[]) o0)[5] = 16;
        ((int[]) o0)[6] = 18;
        ((int[]) o0)[7] = 22;
        ((int[]) o0)[8] = 30;
        ((int[]) o0)[9] = 32;
        ((int[]) o0)[10] = 36;
        ((int[]) o0)[11] = 44;
        ((int[]) o0)[12] = 49;
        ((int[]) o0)[13] = 62;
        ((int[]) o0)[14] = 86;
        ((int[]) o0)[15] = 114;
        ((int[]) o0)[16] = 144;
        ((int[]) o0)[17] = 174;
        ((int[]) o0)[18] = 204;
        ((int[]) o0)[19] = 280;
        ((int[]) o0)[20] = 368;
        ((int[]) o0)[21] = 456;
        ((int[]) o0)[22] = 576;
        ((int[]) o0)[23] = 696;
        ((int[]) o0)[24] = 816;
        ((int[]) o0)[25] = 1050;
        ((int[]) o0)[26] = 1304;
        ((int[]) o0)[27] = 1558;
        api.u5.MinimalEncoder$b.g = o0;
        i0 = 24;
        o0 = new int[i0];
        ((int[]) o0)[0] = 3;
        ((int[]) o0)[1] = 5;
        ((int[]) o0)[2] = 8;
        ((int[]) o0)[3] = 12;
        ((int[]) o0)[4] = 18;
        ((int[]) o0)[5] = 22;
        ((int[]) o0)[6] = 30;
        ((int[]) o0)[7] = 36;
        ((int[]) o0)[8] = 44;
        ((int[]) o0)[9] = 62;
        ((int[]) o0)[10] = 86;
        ((int[]) o0)[11] = 114;
        ((int[]) o0)[12] = 144;
        ((int[]) o0)[13] = 174;
        ((int[]) o0)[14] = 204;
        ((int[]) o0)[15] = 280;
        ((int[]) o0)[16] = 368;
        ((int[]) o0)[17] = 456;
        ((int[]) o0)[18] = 576;
        ((int[]) o0)[19] = 696;
        ((int[]) o0)[20] = 816;
        ((int[]) o0)[21] = 1050;
        ((int[]) o0)[22] = 1304;
        ((int[]) o0)[23] = 1558;
        api.u5.MinimalEncoder$b.h = o0;
        i0 = 6;
        o0 = new int[i0];
        ((int[]) o0)[0] = 5;
        ((int[]) o0)[1] = 10;
        ((int[]) o0)[2] = 16;
        ((int[]) o0)[3] = 33;
        ((int[]) o0)[4] = 32;
        ((int[]) o0)[5] = 49;
        api.u5.MinimalEncoder$b.i = o0;
        return;
    }

    /** <init>(Lu5/k$c;Lu5/k$d;IILu5/k$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, oA4 = null;
        int i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.u5.MinimalEncoder$b) self).a = arg1;
                    ((api.u5.MinimalEncoder$b) self).b = arg2;
                    ((api.u5.MinimalEncoder$b) self).c = arg3;
                    ((api.u5.MinimalEncoder$b) self).d = arg4;
                    ((api.u5.MinimalEncoder$b) self).e = arg5;
                    arg4 = 0;
                    oA4 = null;
                    if (arg5 == null) { block = 2; continue; }
                case 1:
                    iA5 = ((api.u5.MinimalEncoder$b) arg5).f;
                    block = 3; continue;
                case 2:
                    iA5 = arg4;
                case 3:
                    o0 = ((api.u5.MinimalEncoder$b) self).t();
                    o1 = api.u5.MinimalEncoder$a.a;
                    i2 = ((api.java.lang.Enum) arg2).ordinal();
                    i1 = ((int[]) o1)[i2];
                    switch (i1) {
                        case 1: block = 40; continue;
                        case 2: block = 29; continue;
                        case 3: block = 15; continue;
                        case 4: block = 15; continue;
                        case 5: block = 15; continue;
                        case 6: block = 5; continue;
                    }
                case 4:
                    block = 49; continue;
                case 5:
                    iA1 = iA5 + 3;
                    arg2 = api.u5.MinimalEncoder$d.ASCII;
                    if (o0 == arg2) { block = 14; continue; }
                case 6:
                    arg2 = api.u5.MinimalEncoder$d.B256;
                    if (o0 != arg2) { block = 8; continue; }
                case 7:
                    block = 14; continue;
                case 8:
                    arg2 = api.u5.MinimalEncoder$d.C40;
                    if (o0 == arg2) { block = 13; continue; }
                case 9:
                    arg2 = api.u5.MinimalEncoder$d.TEXT;
                    if (o0 == arg2) { block = 13; continue; }
                case 10:
                    arg2 = api.u5.MinimalEncoder$d.X12;
                    if (o0 != arg2) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    iA5 = iA1;
                    block = 49; continue;
                case 13:
                    iA5 = iA5 + 5;
                    block = 49; continue;
                case 14:
                    iA5 = iA5 + 4;
                    block = 49; continue;
                case 15:
                    o1 = api.u5.MinimalEncoder$d.X12;
                    if (arg2 != o1) { block = 17; continue; }
                case 16:
                    iA5 = iA5 + 2;
                    block = 20; continue;
                case 17:
                    i2 = 1;
                    o3 = new int[i2];
                    o4 = api.u5.MinimalEncoder$d.C40;
                    if (arg2 != o4) { block = 19; continue; }
                case 18:
                    arg4 = i2;
                case 19:
                    iA1 = api.u5.MinimalEncoder.j(arg1, arg3, arg4, o3);
                    iA1 = iA1 * 2;
                    iA5 = iA5 + iA1;
                case 20:
                    arg1 = api.u5.MinimalEncoder$d.ASCII;
                    if (o0 == arg1) { block = 28; continue; }
                case 21:
                    arg1 = api.u5.MinimalEncoder$d.B256;
                    if (o0 != arg1) { block = 23; continue; }
                case 22:
                    block = 28; continue;
                case 23:
                    if (o0 == arg2) { block = 49; continue; }
                case 24:
                    arg1 = api.u5.MinimalEncoder$d.C40;
                    if (o0 == arg1) { block = 27; continue; }
                case 25:
                    arg1 = api.u5.MinimalEncoder$d.TEXT;
                    if (o0 == arg1) { block = 27; continue; }
                case 26:
                    if (o0 != o1) { block = 49; continue; }
                case 27:
                    iA5 = iA5 + 2;
                    block = 49; continue;
                case 28:
                    iA5 = iA5 + 1;
                    block = 49; continue;
                case 29:
                    iA1 = iA5 + 1;
                    arg2 = api.u5.MinimalEncoder$d.B256;
                    if (o0 == arg2) { block = 31; continue; }
                case 30:
                    iA5 = iA5 + 2;
                    block = 34; continue;
                case 31:
                    iA2 = ((api.u5.MinimalEncoder$b) self).g();
                    arg3 = 250;
                    if (iA2 != arg3) { block = 33; continue; }
                case 32:
                    block = 30; continue;
                case 33:
                    iA5 = iA1;
                case 34:
                    arg1 = api.u5.MinimalEncoder$d.ASCII;
                    if (o0 != arg1) { block = 36; continue; }
                case 35:
                    block = 28; continue;
                case 36:
                    arg1 = api.u5.MinimalEncoder$d.C40;
                    if (o0 == arg1) { block = 27; continue; }
                case 37:
                    arg1 = api.u5.MinimalEncoder$d.TEXT;
                    if (o0 == arg1) { block = 27; continue; }
                case 38:
                    arg1 = api.u5.MinimalEncoder$d.X12;
                    if (o0 != arg1) { block = 49; continue; }
                case 39:
                    block = 27; continue;
                case 40:
                    iA2 = iA5 + 1;
                    arg4 = ((api.r5.MinimalECIInput) arg1).b(arg3);
                    if (arg4 != 0) { block = 44; continue; }
                case 41:
                    arg3 = ((api.r5.MinimalECIInput) arg1).charAt(arg3);
                    iA1 = ((api.r5.MinimalECIInput) arg1).f();
                    iA1 = api.u5.MinimalEncoder.k(arg3, iA1);
                    if (iA1 == 0) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    iA5 = iA2;
                    block = 45; continue;
                case 44:
                    iA5 = iA5 + 2;
                case 45:
                    arg1 = api.u5.MinimalEncoder$d.C40;
                    if (o0 == arg1) { block = 28; continue; }
                case 46:
                    arg1 = api.u5.MinimalEncoder$d.TEXT;
                    if (o0 == arg1) { block = 28; continue; }
                case 47:
                    arg1 = api.u5.MinimalEncoder$d.X12;
                    if (o0 != arg1) { block = 49; continue; }
                case 48:
                    block = 28; continue;
                case 49:
                    ((api.u5.MinimalEncoder$b) self).f = iA5;
                    return;
            }
        }
    }

    /** <init>(Lu5/k$c;Lu5/k$d;IILu5/k$b;Lu5/k$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        ((api.u5.MinimalEncoder$b) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** a(Lu5/k$b;)I */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.u5.MinimalEncoder$b) arg1).c;
        return iA0;
    }

    /** b(Lu5/k$b;)Lu5/k$c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.u5.MinimalEncoder$b) arg1).a;
        return arg1;
    }

    /** c(Lu5/k$b;)Lu5/k$d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.u5.MinimalEncoder$b) arg1).b;
        return arg1;
    }

    /** d(Lu5/k$b;)Lu5/k$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.u5.MinimalEncoder$b) arg1).e;
        return arg1;
    }

    /** e(Lu5/k$b;)I */
    public static int e(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.u5.MinimalEncoder$b) arg1).d;
        return iA0;
    }

    /** f(Lu5/k$b;)I */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.u5.MinimalEncoder$b) arg1).f;
        return iA0;
    }

    /** h(I)[B */
    public static Object h(int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = (byte) arg1;
        i0 = 1;
        o0 = new byte[i0];
        i1 = 0;
        o1 = null;
        ((byte[]) o0)[i1] = (byte) arg1;
        return o0;
    }

    /** i(II)[B */
    public static Object i(int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = (byte) arg1;
        arg2 = (byte) arg2;
        i0 = 2;
        o0 = new byte[i0];
        i1 = 0;
        o1 = null;
        ((byte[]) o0)[i1] = (byte) arg1;
        arg1 = 1;
        ((byte[]) o0)[arg1] = (byte) arg2;
        return o0;
    }

    /** j(ZICI)I */
    public static int j(int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != arg4) { block = 2; continue; }
                case 1:
                    arg1 = 27;
                    return arg1;
                case 2:
                    arg4 = 127;
                    i0 = 95;
                    i1 = 90;
                    i2 = 57;
                    i3 = 47;
                    i4 = 32;
                    i5 = 31;
                    i6 = 64;
                    i7 = 3;
                    if (arg1 == 0) { block = 20; continue; }
                case 3:
                    if (arg3 > i5) { block = 5; continue; }
                case 4:
                    block = 19; continue;
                case 5:
                    if (arg3 != i4) { block = 7; continue; }
                case 6:
                    arg3 = i7;
                    block = 19; continue;
                case 7:
                    if (arg3 > i3) { block = 9; continue; }
                case 8:
                    arg3 = arg3 + -33;
                    block = 19; continue;
                case 9:
                    if (arg3 > i2) { block = 11; continue; }
                case 10:
                    arg3 = arg3 + -44;
                    block = 19; continue;
                case 11:
                    if (arg3 > i6) { block = 13; continue; }
                case 12:
                    arg3 = arg3 + -43;
                    block = 19; continue;
                case 13:
                    if (arg3 > i1) { block = 15; continue; }
                case 14:
                    arg3 = arg3 + -51;
                    block = 19; continue;
                case 15:
                    if (arg3 > i0) { block = 17; continue; }
                case 16:
                    arg3 = arg3 + -69;
                    block = 19; continue;
                case 17:
                    if (arg3 > arg4) { block = 19; continue; }
                case 18:
                    arg3 = arg3 + -96;
                case 19:
                    return arg3;
                case 20:
                    arg1 = 0;
                    oA0 = null;
                    if (arg3 != 0) { block = 22; continue; }
                case 21:
                    arg3 = arg1;
                    block = 53; continue;
                case 22:
                    if (arg2 != 0) { block = 25; continue; }
                case 23:
                    if (arg3 > i7) { block = 25; continue; }
                case 24:
                    arg3 = arg3 + -1;
                    block = 53; continue;
                case 25:
                    i8 = 1;
                    if (arg2 != i8) { block = 28; continue; }
                case 26:
                    if (arg3 > i5) { block = 28; continue; }
                case 27:
                    block = 53; continue;
                case 28:
                    if (arg3 != i4) { block = 30; continue; }
                case 29:
                    arg3 = i7;
                    block = 53; continue;
                case 30:
                    arg2 = 33;
                    if (arg3 < arg2) { block = 33; continue; }
                case 31:
                    if (arg3 > i3) { block = 33; continue; }
                case 32:
                    arg3 = arg3 + -33;
                    block = 53; continue;
                case 33:
                    arg2 = 48;
                    if (arg3 < arg2) { block = 36; continue; }
                case 34:
                    if (arg3 > i2) { block = 36; continue; }
                case 35:
                    arg3 = arg3 + -44;
                    block = 53; continue;
                case 36:
                    arg2 = 58;
                    if (arg3 < arg2) { block = 39; continue; }
                case 37:
                    if (arg3 > i6) { block = 39; continue; }
                case 38:
                    arg3 = arg3 + -43;
                    block = 53; continue;
                case 39:
                    arg2 = 65;
                    if (arg3 < arg2) { block = 42; continue; }
                case 40:
                    if (arg3 > i1) { block = 42; continue; }
                case 41:
                    arg3 = arg3 + -64;
                    block = 53; continue;
                case 42:
                    arg2 = 91;
                    if (arg3 < arg2) { block = 45; continue; }
                case 43:
                    if (arg3 > i0) { block = 45; continue; }
                case 44:
                    arg3 = arg3 + -69;
                    block = 53; continue;
                case 45:
                    arg2 = 96;
                    if (arg3 != arg2) { block = 47; continue; }
                case 46:
                    block = 21; continue;
                case 47:
                    arg1 = 97;
                    if (arg3 < arg1) { block = 50; continue; }
                case 48:
                    arg1 = 122;
                    if (arg3 > arg1) { block = 50; continue; }
                case 49:
                    arg3 = arg3 + -83;
                    block = 53; continue;
                case 50:
                    arg1 = 123;
                    if (arg3 < arg1) { block = 53; continue; }
                case 51:
                    if (arg3 > arg4) { block = 53; continue; }
                case 52:
                    arg3 = arg3 + -96;
                case 53:
                    return arg3;
            }
        }
    }

    /** v(CZI)I */
    public static int v(int arg1, int arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.u5.MinimalEncoder.a(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    if (arg2 != 0) { block = 5; continue; }
                case 3:
                    i0 = api.u5.MinimalEncoder.b(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = 0;
                    oA0 = null;
                    block = 11; continue;
                case 5:
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    i0 = api.u5.MinimalEncoder.c(arg1, arg3);
                    if (i0 != 0) { block = 9; continue; }
                case 7:
                    if (arg2 != 0) { block = 10; continue; }
                case 8:
                    arg1 = api.u5.MinimalEncoder.d(arg1, arg3);
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = 1;
                    block = 11; continue;
                case 10:
                    arg1 = 2;
                case 11:
                    return arg1;
            }
        }
    }

    /** w(C)I */
    public static int w(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 13;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    block = 14; continue;
                case 2:
                    i0 = 42;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    block = 14; continue;
                case 4:
                    i0 = 62;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    arg1 = 2;
                    block = 14; continue;
                case 6:
                    i0 = 32;
                    if (arg1 != i0) { block = 8; continue; }
                case 7:
                    arg1 = 3;
                    block = 14; continue;
                case 8:
                    i0 = 48;
                    if (arg1 < i0) { block = 11; continue; }
                case 9:
                    i0 = 57;
                    if (arg1 > i0) { block = 11; continue; }
                case 10:
                    arg1 = arg1 + -44;
                    block = 14; continue;
                case 11:
                    i0 = 65;
                    if (arg1 < i0) { block = 14; continue; }
                case 12:
                    i0 = 90;
                    if (arg1 > i0) { block = 14; continue; }
                case 13:
                    arg1 = arg1 + -51;
                case 14:
                    return arg1;
            }
        }
    }

    /** y([BIIII)V */
    public static void y(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        arg3 = arg3 & 255;
        arg3 = arg3 * 1600;
        arg4 = arg4 & 255;
        arg4 = arg4 * 40;
        arg3 = arg3 + arg4;
        arg4 = arg5 & 255;
        arg3 = arg3 + arg4;
        arg3 = arg3 + 1;
        arg4 = arg3 / 256;
        arg4 = (byte) arg4;
        ((byte[]) arg1)[arg2] = (byte) arg4;
        arg2 = arg2 + 1;
        arg3 = arg3 % 256;
        arg3 = (byte) arg3;
        ((byte[]) arg1)[arg2] = (byte) arg3;
        return;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = self;
                case 1:
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.u5.MinimalEncoder$b) o1).b;
                    o3 = api.u5.MinimalEncoder$d.B256;
                    if (o2 != o3) { block = 5; continue; }
                case 3:
                    i2 = 250;
                    if (i0 > i2) { block = 5; continue; }
                case 4:
                    i0 = i0 + 1;
                    o1 = ((api.u5.MinimalEncoder$b) o1).e;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** k(ZI)[B */
    public static Object k(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.u5.MinimalEncoder$b) self).d;
                    if (i2 >= i3) { block = 16; continue; }
                case 2:
                    o3 = ((api.u5.MinimalEncoder$b) self).a;
                    i4 = ((api.u5.MinimalEncoder$b) self).c;
                    i4 = i4 + i2;
                    i3 = ((api.r5.MinimalECIInput) o3).charAt(i4);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    i4 = api.u5.HighLevelEncoder.h(i3);
                    if (i4 != 0) { block = 6; continue; }
                case 4:
                    if (arg1 != 0) { block = 7; continue; }
                case 5:
                    i4 = api.u5.HighLevelEncoder.j(i3);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    i3 = api.u5.MinimalEncoder$b.j(arg1, i1, i3, arg2);
                    i3 = (byte) i3;
                    o3 = api.java.lang.Byte.valueOf(i3);
                    ((api.java.util.List) o0).add(o3);
                    block = 15; continue;
                case 7:
                    i4 = api.u5.MinimalEncoder.k(i3, arg2);
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    i4 = api.u5.MinimalEncoder$b.v(i3, arg1, arg2);
                    i5 = (byte) i4;
                    o5 = api.java.lang.Byte.valueOf(i5);
                    ((api.java.util.List) o0).add(o5);
                    i3 = api.u5.MinimalEncoder$b.j(arg1, i4, i3, arg2);
                    i3 = (byte) i3;
                    o3 = api.java.lang.Byte.valueOf(i3);
                    ((api.java.util.List) o0).add(o3);
                    block = 15; continue;
                case 9:
                    i3 = i3 & 255;
                    i3 = i3 + -128;
                    i3 = (char) i3;
                    i4 = 30;
                    i5 = 1;
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    i6 = api.u5.HighLevelEncoder.h(i3);
                    if (i6 != 0) { block = 13; continue; }
                case 11:
                    if (arg1 != 0) { block = 14; continue; }
                case 12:
                    i6 = api.u5.HighLevelEncoder.j(i3);
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o5 = api.java.lang.Byte.valueOf(i5);
                    ((api.java.util.List) o0).add(o5);
                    o4 = api.java.lang.Byte.valueOf(i4);
                    ((api.java.util.List) o0).add(o4);
                    i3 = api.u5.MinimalEncoder$b.j(arg1, i1, i3, arg2);
                    i3 = (byte) i3;
                    o3 = api.java.lang.Byte.valueOf(i3);
                    ((api.java.util.List) o0).add(o3);
                    block = 15; continue;
                case 14:
                    o5 = api.java.lang.Byte.valueOf(i5);
                    ((api.java.util.List) o0).add(o5);
                    o4 = api.java.lang.Byte.valueOf(i4);
                    ((api.java.util.List) o0).add(o4);
                    i4 = api.u5.MinimalEncoder$b.v(i3, arg1, arg2);
                    i5 = (byte) i4;
                    o5 = api.java.lang.Byte.valueOf(i5);
                    ((api.java.util.List) o0).add(o5);
                    i3 = api.u5.MinimalEncoder$b.j(arg1, i4, i3, arg2);
                    i3 = (byte) i3;
                    o3 = api.java.lang.Byte.valueOf(i3);
                    ((api.java.util.List) o0).add(o3);
                case 15:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 16:
                    arg1 = ((api.java.util.List) o0).size();
                    arg1 = arg1 % 3;
                    if (arg1 == 0) { block = 18; continue; }
                case 17:
                    oA1 = api.java.lang.Byte.valueOf(i1);
                    ((api.java.util.List) o0).add(oA1);
                case 18:
                    arg1 = ((api.java.util.List) o0).size();
                    arg1 = arg1 / 3;
                    arg1 = arg1 * 2;
                    oA1 = new byte[arg1];
                    arg2 = i1;
                case 19:
                    i2 = ((api.java.util.List) o0).size();
                    if (i1 >= i2) { block = 21; continue; }
                case 20:
                    o2 = ((api.java.util.List) o0).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Byte.class);
                    i2 = ((api.java.lang.Byte) o2).byteValue();
                    i2 = i2 & 255;
                    i3 = i1 + 1;
                    o3 = ((api.java.util.List) o0).get(i3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Byte.class);
                    i3 = ((api.java.lang.Byte) o3).byteValue();
                    i3 = i3 & 255;
                    i4 = i1 + 2;
                    o4 = ((api.java.util.List) o0).get(i4);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Byte.class);
                    i4 = ((api.java.lang.Byte) o4).byteValue();
                    i4 = i4 & 255;
                    api.u5.MinimalEncoder$b.y(oA1, arg2, i2, i3, i4);
                    arg2 = arg2 + 2;
                    i1 = i1 + 3;
                    block = 19; continue;
                case 21:
                    return oA1;
            }
        }
    }

    /** l(I)I */
    public static int l(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.u5.MinimalEncoder$b) self).r(arg1);
        i0 = i0 - arg1;
        return i0;
    }

    /** m()[B */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u5.MinimalEncoder$a.a;
                    o1 = ((api.u5.MinimalEncoder$b) self).b;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    switch (i0) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    o0 = new byte[i1];
                    return o0;
                case 2:
                    o0 = ((api.u5.MinimalEncoder$b) self).n();
                    return o0;
                case 3:
                    o0 = ((api.u5.MinimalEncoder$b) self).x();
                    return o0;
                case 4:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i0 = ((api.r5.MinimalECIInput) o0).f();
                    o0 = ((api.u5.MinimalEncoder$b) self).k(i1, i0);
                    return o0;
                case 5:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i0 = ((api.r5.MinimalECIInput) o0).f();
                    o0 = ((api.u5.MinimalEncoder$b) self).k(i2, i0);
                    return o0;
                case 6:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.u5.MinimalEncoder$b) self).c;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i1);
                    o0 = api.u5.MinimalEncoder$b.h(i0);
                    return o0;
                case 7:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.u5.MinimalEncoder$b) self).c;
                    i0 = ((api.r5.MinimalECIInput) o0).b(i1);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.u5.MinimalEncoder$b) self).c;
                    i0 = ((api.r5.MinimalECIInput) o0).a(i1);
                    i0 = i0 + i2;
                    i1 = 241;
                    o0 = api.u5.MinimalEncoder$b.i(i1, i0);
                    return o0;
                case 9:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.u5.MinimalEncoder$b) self).c;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i1);
                    o1 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.r5.MinimalECIInput) o1).f();
                    i0 = api.u5.MinimalEncoder.k(i0, i1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.u5.MinimalEncoder$b) self).c;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i1);
                    i0 = i0 + -127;
                    i1 = 235;
                    o0 = api.u5.MinimalEncoder$b.i(i1, i0);
                    return o0;
                case 11:
                    i0 = ((api.u5.MinimalEncoder$b) self).d;
                    i1 = 2;
                    if (i0 != i1) { block = 13; continue; }
                case 12:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.u5.MinimalEncoder$b) self).c;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i1);
                    i0 = i0 + -48;
                    i0 = i0 * 10;
                    o1 = ((api.u5.MinimalEncoder$b) self).a;
                    i3 = ((api.u5.MinimalEncoder$b) self).c;
                    i3 = i3 + i2;
                    i1 = ((api.r5.MinimalECIInput) o1).charAt(i3);
                    i0 = i0 + i1;
                    i0 = i0 + 82;
                    o0 = api.u5.MinimalEncoder$b.h(i0);
                    return o0;
                case 13:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.u5.MinimalEncoder$b) self).c;
                    i0 = ((api.r5.MinimalECIInput) o0).h(i1);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    i0 = 232;
                    o0 = api.u5.MinimalEncoder$b.h(i0);
                    return o0;
                case 15:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.u5.MinimalEncoder$b) self).c;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i1);
                    i0 = i0 + i2;
                    o0 = api.u5.MinimalEncoder$b.h(i0);
                    return o0;
            }
        }
    }

    /** n()[B */
    public static Object n(Object self) throws Throwable {
        Object o1 = null, o5 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u5.MinimalEncoder$b) self).d;
                    l0 = Double.doubleToRawLongBits((double) i0);
                    l2 = 4616189618054758400L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l0)));
                    i0 = (int) Double.longBitsToDouble(l0);
                    i1 = i0 * 3;
                    o1 = new byte[i1];
                    i2 = ((api.u5.MinimalEncoder$b) self).c;
                    i3 = ((api.u5.MinimalEncoder$b) self).d;
                    i3 = i3 + i2;
                    i4 = 1;
                    i3 = i3 - i4;
                    o5 = ((api.u5.MinimalEncoder$b) self).a;
                    i5 = ((api.r5.MinimalECIInput) o5).length();
                    i5 = i5 - i4;
                    i3 = api.java.lang.Math.min(i3, i5);
                    i5 = 0;
                    o5 = null;
                    i6 = i5;
                case 1:
                    if (i6 >= i0) { block = 12; continue; }
                case 2:
                    i7 = 4;
                    o8 = new int[i7];
                    i9 = i5;
                case 3:
                    if (i9 >= i7) { block = 11; continue; }
                case 4:
                    if (i2 > i3) { block = 6; continue; }
                case 5:
                    o10 = ((api.u5.MinimalEncoder$b) self).a;
                    i11 = i2 + 1;
                    i2 = ((api.r5.MinimalECIInput) o10).charAt(i2);
                    i2 = i2 & 63;
                    ((int[]) o8)[i9] = i2;
                    i2 = i11;
                    block = 10; continue;
                case 6:
                    i10 = i3 + 1;
                    if (i2 != i10) { block = 8; continue; }
                case 7:
                    i10 = 31;
                    block = 9; continue;
                case 8:
                    i10 = i5;
                case 9:
                    ((int[]) o8)[i9] = i10;
                case 10:
                    i9 = i9 + 1;
                    block = 3; continue;
                case 11:
                    i7 = ((int[]) o8)[i5];
                    i7 = i7 << 18;
                    i9 = ((int[]) o8)[i4];
                    i9 = i9 << 12;
                    i7 = i7 | i9;
                    i9 = 2;
                    i9 = ((int[]) o8)[i9];
                    i9 = i9 << 6;
                    i7 = i7 | i9;
                    i9 = 3;
                    i8 = ((int[]) o8)[i9];
                    i7 = i7 | i8;
                    i8 = i7 >> 16;
                    i8 = i8 & 255;
                    i8 = (byte) i8;
                    ((byte[]) o1)[i6] = (byte) i8;
                    i8 = i6 + 1;
                    i9 = i7 >> 8;
                    i9 = i9 & 255;
                    i9 = (byte) i9;
                    ((byte[]) o1)[i8] = (byte) i9;
                    i8 = i6 + 2;
                    i7 = i7 & 255;
                    i7 = (byte) i7;
                    ((byte[]) o1)[i8] = (byte) i7;
                    i6 = i6 + 3;
                    block = 1; continue;
                case 12:
                    return o1;
            }
        }
    }

    /** o()Lu5/k$d; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.MinimalEncoder$b) self).b;
                    o1 = api.u5.MinimalEncoder$d.EDF;
                    if (o0 != o1) { block = 6; continue; }
                case 1:
                    i0 = ((api.u5.MinimalEncoder$b) self).d;
                    i1 = 4;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o0 = api.u5.MinimalEncoder$d.ASCII;
                    return o0;
                case 3:
                    i0 = ((api.u5.MinimalEncoder$b) self).p();
                    if (i0 <= 0) { block = 6; continue; }
                case 4:
                    i1 = ((api.u5.MinimalEncoder$b) self).f;
                    i1 = i1 + i0;
                    i1 = ((api.u5.MinimalEncoder$b) self).l(i1);
                    i0 = 2 - i0;
                    if (i1 > i0) { block = 6; continue; }
                case 5:
                    o0 = api.u5.MinimalEncoder$d.ASCII;
                    return o0;
                case 6:
                    o0 = ((api.u5.MinimalEncoder$b) self).b;
                    o1 = api.u5.MinimalEncoder$d.C40;
                    if (o0 == o1) { block = 9; continue; }
                case 7:
                    o1 = api.u5.MinimalEncoder$d.TEXT;
                    if (o0 == o1) { block = 9; continue; }
                case 8:
                    o1 = api.u5.MinimalEncoder$d.X12;
                    if (o0 != o1) { block = 15; continue; }
                case 9:
                    i0 = ((api.u5.MinimalEncoder$b) self).c;
                    i1 = ((api.u5.MinimalEncoder$b) self).d;
                    i0 = i0 + i1;
                    o1 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.r5.MinimalECIInput) o1).length();
                    if (i0 < i1) { block = 12; continue; }
                case 10:
                    i0 = ((api.u5.MinimalEncoder$b) self).f;
                    i0 = ((api.u5.MinimalEncoder$b) self).l(i0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = api.u5.MinimalEncoder$d.ASCII;
                    return o0;
                case 12:
                    i0 = ((api.u5.MinimalEncoder$b) self).p();
                    i1 = 1;
                    if (i0 != i1) { block = 15; continue; }
                case 13:
                    i0 = ((api.u5.MinimalEncoder$b) self).f;
                    i0 = i0 + i1;
                    i0 = ((api.u5.MinimalEncoder$b) self).l(i0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    o0 = api.u5.MinimalEncoder$d.ASCII;
                    return o0;
                case 15:
                    o0 = ((api.u5.MinimalEncoder$b) self).b;
                    return o0;
            }
        }
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i0 = ((api.r5.MinimalECIInput) o0).length();
                    i1 = ((api.u5.MinimalEncoder$b) self).c;
                    i2 = ((api.u5.MinimalEncoder$b) self).d;
                    i1 = i1 + i2;
                    i2 = i0 - i1;
                    i3 = 4;
                    i4 = 0;
                    o4 = null;
                    if (i2 > i3) { block = 31; continue; }
                case 1:
                    if (i1 < i0) { block = 3; continue; }
                case 2:
                    block = 31; continue;
                case 3:
                    i0 = 1;
                    if (i2 != i0) { block = 7; continue; }
                case 4:
                    o2 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.r5.MinimalECIInput) o2).charAt(i1);
                    o2 = ((api.u5.MinimalEncoder$b) self).a;
                    i2 = ((api.r5.MinimalECIInput) o2).f();
                    i1 = api.u5.MinimalEncoder.k(i1, i2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i4;
                case 6:
                    return i0;
                case 7:
                    i3 = 2;
                    if (i2 != i3) { block = 16; continue; }
                case 8:
                    o2 = ((api.u5.MinimalEncoder$b) self).a;
                    i2 = ((api.r5.MinimalECIInput) o2).charAt(i1);
                    o5 = ((api.u5.MinimalEncoder$b) self).a;
                    i5 = ((api.r5.MinimalECIInput) o5).f();
                    i2 = api.u5.MinimalEncoder.k(i2, i5);
                    if (i2 != 0) { block = 15; continue; }
                case 9:
                    o2 = ((api.u5.MinimalEncoder$b) self).a;
                    i5 = i1 + 1;
                    i2 = ((api.r5.MinimalECIInput) o2).charAt(i5);
                    o6 = ((api.u5.MinimalEncoder$b) self).a;
                    i6 = ((api.r5.MinimalECIInput) o6).f();
                    i2 = api.u5.MinimalEncoder.k(i2, i6);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    block = 15; continue;
                case 11:
                    o2 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.r5.MinimalECIInput) o2).charAt(i1);
                    i1 = api.u5.HighLevelEncoder.f(i1);
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    o1 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.r5.MinimalECIInput) o1).charAt(i5);
                    i1 = api.u5.HighLevelEncoder.f(i1);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i0;
                case 14:
                    return i3;
                case 15:
                    return i4;
                case 16:
                    i0 = 3;
                    if (i2 != i0) { block = 26; continue; }
                case 17:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i1);
                    i0 = api.u5.HighLevelEncoder.f(i0);
                    if (i0 == 0) { block = 21; continue; }
                case 18:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i2 = i1 + 1;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i2);
                    i0 = api.u5.HighLevelEncoder.f(i0);
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i2 = i1 + 2;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i2);
                    o2 = ((api.u5.MinimalEncoder$b) self).a;
                    i2 = ((api.r5.MinimalECIInput) o2).f();
                    i0 = api.u5.MinimalEncoder.k(i0, i2);
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    return i3;
                case 21:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i2 = i1 + 1;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i2);
                    i0 = api.u5.HighLevelEncoder.f(i0);
                    if (i0 == 0) { block = 25; continue; }
                case 22:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i2 = i1 + 2;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i2);
                    i0 = api.u5.HighLevelEncoder.f(i0);
                    if (i0 == 0) { block = 25; continue; }
                case 23:
                    o0 = ((api.u5.MinimalEncoder$b) self).a;
                    i0 = ((api.r5.MinimalECIInput) o0).charAt(i1);
                    o1 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = ((api.r5.MinimalECIInput) o1).f();
                    i0 = api.u5.MinimalEncoder.k(i0, i1);
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    return i3;
                case 25:
                    return i4;
                case 26:
                    o2 = ((api.u5.MinimalEncoder$b) self).a;
                    i2 = ((api.r5.MinimalECIInput) o2).charAt(i1);
                    i2 = api.u5.HighLevelEncoder.f(i2);
                    if (i2 == 0) { block = 31; continue; }
                case 27:
                    o2 = ((api.u5.MinimalEncoder$b) self).a;
                    i5 = i1 + 1;
                    i2 = ((api.r5.MinimalECIInput) o2).charAt(i5);
                    i2 = api.u5.HighLevelEncoder.f(i2);
                    if (i2 == 0) { block = 31; continue; }
                case 28:
                    o2 = ((api.u5.MinimalEncoder$b) self).a;
                    i5 = i1 + 2;
                    i2 = ((api.r5.MinimalECIInput) o2).charAt(i5);
                    i2 = api.u5.HighLevelEncoder.f(i2);
                    if (i2 == 0) { block = 31; continue; }
                case 29:
                    o2 = ((api.u5.MinimalEncoder$b) self).a;
                    i1 = i1 + i0;
                    i0 = ((api.r5.MinimalECIInput) o2).charAt(i1);
                    i0 = api.u5.HighLevelEncoder.f(i0);
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    return i3;
                case 31:
                    return i4;
            }
        }
    }

    /** q()[B */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u5.MinimalEncoder$a.a;
                    o1 = ((api.u5.MinimalEncoder$b) self).t();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o0)[i1];
                    i2 = 231;
                    i3 = 230;
                    i4 = 239;
                    i5 = 238;
                    i6 = 240;
                    switch (i1) {
                        case 1: block = 11; continue;
                        case 2: block = 11; continue;
                        case 3: block = 2; continue;
                        case 4: block = 2; continue;
                        case 5: block = 2; continue;
                        case 6: block = 16; continue;
                    }
                case 1:
                    block = 16; continue;
                case 2:
                    o1 = ((api.u5.MinimalEncoder$b) self).b;
                    o7 = ((api.u5.MinimalEncoder$b) self).t();
                    if (o1 == o7) { block = 16; continue; }
                case 3:
                    o1 = ((api.u5.MinimalEncoder$b) self).b;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 254;
                    switch (i0) {
                        case 1: block = 10; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                    }
                case 4:
                    block = 16; continue;
                case 5:
                    o0 = api.u5.MinimalEncoder$b.i(i1, i6);
                    return o0;
                case 6:
                    o0 = api.u5.MinimalEncoder$b.i(i1, i5);
                    return o0;
                case 7:
                    o0 = api.u5.MinimalEncoder$b.i(i1, i4);
                    return o0;
                case 8:
                    o0 = api.u5.MinimalEncoder$b.i(i1, i3);
                    return o0;
                case 9:
                    o0 = api.u5.MinimalEncoder$b.i(i1, i2);
                    return o0;
                case 10:
                    o0 = api.u5.MinimalEncoder$b.h(i1);
                    return o0;
                case 11:
                    o1 = ((api.u5.MinimalEncoder$b) self).b;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 2;
                    if (i0 == i1) { block = 21; continue; }
                case 12:
                    i1 = 3;
                    if (i0 == i1) { block = 20; continue; }
                case 13:
                    i1 = 4;
                    if (i0 == i1) { block = 19; continue; }
                case 14:
                    i1 = 5;
                    if (i0 == i1) { block = 18; continue; }
                case 15:
                    i1 = 6;
                    if (i0 == i1) { block = 17; continue; }
                case 16:
                    i0 = 0;
                    o0 = null;
                    o0 = new byte[i0];
                    return o0;
                case 17:
                    o0 = api.u5.MinimalEncoder$b.h(i6);
                    return o0;
                case 18:
                    o0 = api.u5.MinimalEncoder$b.h(i5);
                    return o0;
                case 19:
                    o0 = api.u5.MinimalEncoder$b.h(i4);
                    return o0;
                case 20:
                    o0 = api.u5.MinimalEncoder$b.h(i3);
                    return o0;
                case 21:
                    o0 = api.u5.MinimalEncoder$b.h(i2);
                    return o0;
            }
        }
    }

    /** r(I)I */
    public static int r(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u5.MinimalEncoder$a.b;
                    o1 = ((api.u5.MinimalEncoder$b) self).a;
                    o1 = api.u5.MinimalEncoder$c.j(o1);
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 8; continue; }
                case 1:
                    i3 = 2;
                    if (i0 == i3) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    o0 = api.u5.MinimalEncoder$b.i;
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i4 = i1;
                case 4:
                    if (i4 >= i3) { block = 13; continue; }
                case 5:
                    i5 = ((int[]) o0)[i4];
                    if (i5 < arg1) { block = 7; continue; }
                case 6:
                    return i5;
                case 7:
                    i4 = i4 + 1;
                    block = 4; continue;
                case 8:
                    o0 = api.u5.MinimalEncoder$b.h;
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i4 = i1;
                case 9:
                    if (i4 >= i3) { block = 13; continue; }
                case 10:
                    i5 = ((int[]) o0)[i4];
                    if (i5 < arg1) { block = 12; continue; }
                case 11:
                    return i5;
                case 12:
                    i4 = i4 + 1;
                    block = 9; continue;
                case 13:
                    o0 = api.u5.MinimalEncoder$b.g;
                    i3 = java.lang.reflect.Array.getLength(o0);
                case 14:
                    if (i1 >= i3) { block = 18; continue; }
                case 15:
                    i4 = ((int[]) o0)[i1];
                    if (i4 < arg1) { block = 17; continue; }
                case 16:
                    return i4;
                case 17:
                    i1 = i1 + 1;
                    block = 14; continue;
                case 18:
                    oA1 = api.u5.MinimalEncoder$b.g;
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    i0 = i0 - i2;
                    arg1 = ((int[]) oA1)[i0];
                    return arg1;
            }
        }
    }

    /** s()Lu5/k$d; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u5.MinimalEncoder$b) self).b;
        return o0;
    }

    /** t()Lu5/k$d; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.MinimalEncoder$b) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.u5.MinimalEncoder$d.ASCII;
                    block = 3; continue;
                case 2:
                    o0 = ((api.u5.MinimalEncoder$b) o0).o();
                case 3:
                    return o0;
            }
        }
    }

    /** u()Lu5/k$d; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.MinimalEncoder$b) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.u5.MinimalEncoder$d.ASCII;
                    block = 3; continue;
                case 2:
                    o0 = ((api.u5.MinimalEncoder$b) o0).b;
                case 3:
                    return o0;
            }
        }
    }

    /** x()[B */
    public static Object x(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u5.MinimalEncoder$b) self).d;
                    i0 = i0 / 3;
                    i0 = i0 * 2;
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.u5.MinimalEncoder$b) self).a;
                    i4 = ((api.u5.MinimalEncoder$b) self).c;
                    i5 = i2 / 2;
                    i5 = i5 * 3;
                    i4 = i4 + i5;
                    i3 = ((api.r5.MinimalECIInput) o3).charAt(i4);
                    i3 = api.u5.MinimalEncoder$b.w(i3);
                    o4 = ((api.u5.MinimalEncoder$b) self).a;
                    i6 = ((api.u5.MinimalEncoder$b) self).c;
                    i6 = i6 + i5;
                    i6 = i6 + 1;
                    i4 = ((api.r5.MinimalECIInput) o4).charAt(i6);
                    i4 = api.u5.MinimalEncoder$b.w(i4);
                    o6 = ((api.u5.MinimalEncoder$b) self).a;
                    i7 = ((api.u5.MinimalEncoder$b) self).c;
                    i7 = i7 + i5;
                    i7 = i7 + 2;
                    i5 = ((api.r5.MinimalECIInput) o6).charAt(i7);
                    i5 = api.u5.MinimalEncoder$b.w(i5);
                    api.u5.MinimalEncoder$b.y(o1, i2, i3, i4, i5);
                    i2 = i2 + 2;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }
}
