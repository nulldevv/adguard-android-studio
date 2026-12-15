package lowered.u5;

/** MinimalEncoder.java (u5.k) */
public final class MinimalEncoder {
    /** [C */
    public static char[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 27;
        o0 = new char[i0];
        ((char[]) o0)[0] = (char) 33;
        ((char[]) o0)[1] = (char) 34;
        ((char[]) o0)[2] = (char) 35;
        ((char[]) o0)[3] = (char) 36;
        ((char[]) o0)[4] = (char) 37;
        ((char[]) o0)[5] = (char) 38;
        ((char[]) o0)[6] = (char) 39;
        ((char[]) o0)[7] = (char) 40;
        ((char[]) o0)[8] = (char) 41;
        ((char[]) o0)[9] = (char) 42;
        ((char[]) o0)[10] = (char) 43;
        ((char[]) o0)[11] = (char) 44;
        ((char[]) o0)[12] = (char) 45;
        ((char[]) o0)[13] = (char) 46;
        ((char[]) o0)[14] = (char) 47;
        ((char[]) o0)[15] = (char) 58;
        ((char[]) o0)[16] = (char) 59;
        ((char[]) o0)[17] = (char) 60;
        ((char[]) o0)[18] = (char) 61;
        ((char[]) o0)[19] = (char) 62;
        ((char[]) o0)[20] = (char) 63;
        ((char[]) o0)[21] = (char) 64;
        ((char[]) o0)[22] = (char) 91;
        ((char[]) o0)[23] = (char) 92;
        ((char[]) o0)[24] = (char) 93;
        ((char[]) o0)[25] = (char) 94;
        ((char[]) o0)[26] = (char) 95;
        api.u5.MinimalEncoder.a = o0;
        return;
    }

    /** a(C)Z */
    public static int a(int arg1) throws Throwable {
        arg1 = api.u5.MinimalEncoder.l(arg1);
        return arg1;
    }

    /** b(C)Z */
    public static int b(int arg1) throws Throwable {
        arg1 = api.u5.MinimalEncoder.n(arg1);
        return arg1;
    }

    /** c(CI)Z */
    public static int c(int arg1, int arg2) throws Throwable {
        arg1 = api.u5.MinimalEncoder.m(arg1, arg2);
        return arg1;
    }

    /** d(CI)Z */
    public static int d(int arg1, int arg2) throws Throwable {
        arg1 = api.u5.MinimalEncoder.o(arg1, arg2);
        return arg1;
    }

    /** e([[Lu5/k$b;Lu5/k$b;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.u5.MinimalEncoder$b.a(arg2);
                    i1 = api.u5.MinimalEncoder$b.e(arg2);
                    i0 = i0 + i1;
                    o1 = ((Object[]) arg1)[i0];
                    o2 = ((api.u5.MinimalEncoder$b) arg2).o();
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    o1 = ((Object[]) o1)[i2];
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((Object[]) arg1)[i0];
                    o2 = ((api.u5.MinimalEncoder$b) arg2).o();
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    o1 = ((Object[]) o1)[i2];
                    i1 = api.u5.MinimalEncoder$b.f(o1);
                    i2 = api.u5.MinimalEncoder$b.f(arg2);
                    if (i1 <= i2) { block = 3; continue; }
                case 2:
                    arg1 = ((Object[]) arg1)[i0];
                    o0 = ((api.u5.MinimalEncoder$b) arg2).o();
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    ((Object[]) arg1)[i0] = arg2;
                case 3:
                    return;
            }
        }
    }

    /** f(Lu5/k$c;[[Lu5/k$b;ILu5/k$b;)V */
    public static void f(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o13 = null, o14 = null, o16 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = arg1;
                    o8 = arg2;
                    i9 = arg3;
                    i0 = ((api.r5.MinimalECIInput) o7).b(i9);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o10 = api.u5.MinimalEncoder$b.$allocate();
                    o2 = api.u5.MinimalEncoder$d.ASCII;
                    i4 = 1;
                    i6 = 0;
                    o6 = null;
                    o0 = o10;
                    o1 = arg1;
                    i3 = arg3;
                    o5 = arg4;
                    ((api.u5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, o5, o6);
                    api.u5.MinimalEncoder.e(o8, o10);
                    return;
                case 2:
                    i0 = ((api.r5.MinimalECIInput) o7).charAt(i9);
                    i10 = 3;
                    i11 = 0;
                    o11 = null;
                    i12 = 1;
                    if (arg4 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.u5.MinimalEncoder$b) arg4).o();
                    o2 = api.u5.MinimalEncoder$d.EDF;
                    if (o1 == o2) { block = 23; continue; }
                case 4:
                    i0 = api.u5.HighLevelEncoder.f(i0);
                    i13 = 2;
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    i0 = ((api.r5.MinimalECIInput) o7).g(i9, i13);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    i0 = i9 + 1;
                    i0 = ((api.r5.MinimalECIInput) o7).charAt(i0);
                    i0 = api.u5.HighLevelEncoder.f(i0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o14 = api.u5.MinimalEncoder$b.$allocate();
                    o2 = api.u5.MinimalEncoder$d.ASCII;
                    i4 = 2;
                    i6 = 0;
                    o6 = null;
                    o0 = o14;
                    o1 = arg1;
                    i3 = arg3;
                    o5 = arg4;
                    ((api.u5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, o5, o6);
                    api.u5.MinimalEncoder.e(o8, o14);
                    block = 9; continue;
                case 8:
                    o14 = api.u5.MinimalEncoder$b.$allocate();
                    o2 = api.u5.MinimalEncoder$d.ASCII;
                    i4 = 1;
                    i6 = 0;
                    o6 = null;
                    o0 = o14;
                    o1 = arg1;
                    i3 = arg3;
                    o5 = arg4;
                    ((api.u5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, o5, o6);
                    api.u5.MinimalEncoder.e(o8, o14);
                case 9:
                    o0 = api.u5.MinimalEncoder$d.C40;
                    o1 = api.u5.MinimalEncoder$d.TEXT;
                    o14 = new api.u5.MinimalEncoder$d[] {(api.u5.MinimalEncoder$d) o0, (api.u5.MinimalEncoder$d) o1};
                    i15 = i11;
                case 10:
                    if (i15 >= i13) { block = 17; continue; }
                case 11:
                    o2 = ((Object[]) o14)[i15];
                    o0 = new int[i12];
                    o1 = api.u5.MinimalEncoder$d.C40;
                    if (o2 != o1) { block = 13; continue; }
                case 12:
                    i1 = i12;
                    block = 14; continue;
                case 13:
                    i1 = i11;
                case 14:
                    i1 = api.u5.MinimalEncoder.j(o7, i9, i1, o0);
                    if (i1 <= 0) { block = 16; continue; }
                case 15:
                    o6 = api.u5.MinimalEncoder$b.$allocate();
                    i4 = ((int[]) o0)[i11];
                    i16 = 0;
                    o16 = null;
                    o0 = o6;
                    o1 = arg1;
                    i3 = arg3;
                    o5 = arg4;
                    o11 = o6;
                    o6 = o16;
                    ((api.u5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, o5, o6);
                    api.u5.MinimalEncoder.e(o8, o11);
                case 16:
                    i15 = i15 + 1;
                    i11 = 0;
                    o11 = null;
                    block = 10; continue;
                case 17:
                    i0 = ((api.r5.MinimalECIInput) o7).g(i9, i10);
                    if (i0 == 0) { block = 22; continue; }
                case 18:
                    i0 = ((api.r5.MinimalECIInput) o7).charAt(i9);
                    i0 = api.u5.HighLevelEncoder.k(i0);
                    if (i0 == 0) { block = 22; continue; }
                case 19:
                    i0 = i9 + 1;
                    i0 = ((api.r5.MinimalECIInput) o7).charAt(i0);
                    i0 = api.u5.HighLevelEncoder.k(i0);
                    if (i0 == 0) { block = 22; continue; }
                case 20:
                    i0 = i9 + 2;
                    i0 = ((api.r5.MinimalECIInput) o7).charAt(i0);
                    i0 = api.u5.HighLevelEncoder.k(i0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o11 = api.u5.MinimalEncoder$b.$allocate();
                    o2 = api.u5.MinimalEncoder$d.X12;
                    i4 = 3;
                    i6 = 0;
                    o6 = null;
                    o0 = o11;
                    o1 = arg1;
                    i3 = arg3;
                    o5 = arg4;
                    ((api.u5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, o5, o6);
                    api.u5.MinimalEncoder.e(o8, o11);
                case 22:
                    o11 = api.u5.MinimalEncoder$b.$allocate();
                    o2 = api.u5.MinimalEncoder$d.B256;
                    i4 = 1;
                    i6 = 0;
                    o6 = null;
                    o0 = o11;
                    o1 = arg1;
                    i3 = arg3;
                    o5 = arg4;
                    ((api.u5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, o5, o6);
                    api.u5.MinimalEncoder.e(o8, o11);
                case 23:
                    i11 = 0;
                    o11 = null;
                case 24:
                    if (i11 >= i10) { block = 28; continue; }
                case 25:
                    i0 = i9 + i11;
                    i1 = ((api.r5.MinimalECIInput) o7).g(i0, i12);
                    if (i1 == 0) { block = 28; continue; }
                case 26:
                    i0 = ((api.r5.MinimalECIInput) o7).charAt(i0);
                    i0 = api.u5.HighLevelEncoder.i(i0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o13 = api.u5.MinimalEncoder$b.$allocate();
                    o2 = api.u5.MinimalEncoder$d.EDF;
                    i11 = i11 + 1;
                    i6 = 0;
                    o6 = null;
                    o0 = o13;
                    o1 = arg1;
                    i3 = arg3;
                    i4 = i11;
                    o5 = arg4;
                    ((api.u5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, o5, o6);
                    api.u5.MinimalEncoder.e(o8, o13);
                    block = 24; continue;
                case 28:
                    if (i11 != i10) { block = 32; continue; }
                case 29:
                    i0 = 4;
                    i0 = ((api.r5.MinimalECIInput) o7).g(i9, i0);
                    if (i0 == 0) { block = 32; continue; }
                case 30:
                    i0 = i9 + 3;
                    i0 = ((api.r5.MinimalECIInput) o7).charAt(i0);
                    i0 = api.u5.HighLevelEncoder.i(i0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    o10 = api.u5.MinimalEncoder$b.$allocate();
                    o2 = api.u5.MinimalEncoder$d.EDF;
                    i4 = 4;
                    i6 = 0;
                    o6 = null;
                    o0 = o10;
                    o1 = arg1;
                    i3 = arg3;
                    o5 = arg4;
                    ((api.u5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, o5, o6);
                    api.u5.MinimalEncoder.e(o8, o10);
                case 32:
                    return;
            }
        }
    }

    /** g(Ljava/lang/String;Ljava/nio/charset/Charset;ILu5/m;I)[B */
    public static Object g(Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null;
        int i3 = 0, i5 = 0, i6 = 0;
        o7 = api.u5.MinimalEncoder$c.$allocate();
        i6 = 0;
        o6 = null;
        o0 = o7;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        o4 = arg4;
        i5 = arg5;
        ((api.u5.MinimalEncoder$c) o0).$init(o1, o2, i3, o4, i5, o6);
        arg1 = api.u5.MinimalEncoder.i(o7);
        arg1 = ((api.u5.MinimalEncoder$e) arg1).b();
        return arg1;
    }

    /** h(Ljava/lang/String;Ljava/nio/charset/Charset;ILu5/m;)Ljava/lang/String; */
    public static Object h(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "[)>\u001e05\u001d";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    i1 = 7;
                    o2 = "\u001e\u0004";
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).endsWith(o2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + -2;
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i0);
                    i0 = 5;
                    block = 7; continue;
                case 3:
                    o0 = "[)>\u001e06\u001d";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.String) arg1).endsWith(o2);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + -2;
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i0);
                    i0 = 6;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    o1 = api.java.lang.String.$allocate();
                    arg1 = api.u5.MinimalEncoder.g(arg1, arg2, arg3, arg4, i0);
                    arg2 = api.java.nio.charset.StandardCharsets.ISO_8859_1;
                    ((api.java.lang.String) o1).$init(arg1, arg2);
                    return o1;
            }
        }
    }

    /** i(Lu5/k$c;)Lu5/k$e; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.r5.MinimalECIInput) arg1).length();
                    i1 = i0 + 1;
                    i2 = 2;
                    o2 = new int[i2];
                    i3 = 1;
                    i4 = 6;
                    ((int[]) o2)[i3] = i4;
                    i5 = 0;
                    o5 = null;
                    ((int[]) o2)[i5] = i1;
                    o1 = api.u5.MinimalEncoder$b.class;
                    o1 = api.java.lang.reflect.Array.newInstance(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.u5.MinimalEncoder$b[][].class);
                    i2 = 0;
                    o2 = null;
                    api.u5.MinimalEncoder.f(arg1, o1, i5, o2);
                    i6 = i3;
                case 1:
                    if (i6 > i0) { block = 12; continue; }
                case 2:
                    i7 = i5;
                case 3:
                    if (i7 >= i4) { block = 8; continue; }
                case 4:
                    o8 = ((Object[]) o1)[i6];
                    o8 = ((Object[]) o8)[i7];
                    if (o8 == null) { block = 7; continue; }
                case 5:
                    if (i6 >= i0) { block = 7; continue; }
                case 6:
                    api.u5.MinimalEncoder.f(arg1, o1, i6, o8);
                case 7:
                    i7 = i7 + 1;
                    block = 3; continue;
                case 8:
                    i7 = i5;
                case 9:
                    if (i7 >= i4) { block = 11; continue; }
                case 10:
                    i8 = i6 + -1;
                    o8 = ((Object[]) o1)[i8];
                    ((Object[]) o8)[i7] = o2;
                    i7 = i7 + 1;
                    block = 9; continue;
                case 11:
                    i6 = i6 + 1;
                    block = 1; continue;
                case 12:
                    i2 = -1;
                    i6 = 0x7fffffff;
                case 13:
                    if (i5 >= i4) { block = 22; continue; }
                case 14:
                    o7 = ((Object[]) o1)[i0];
                    o7 = ((Object[]) o7)[i5];
                    if (o7 == null) { block = 21; continue; }
                case 15:
                    if (i5 < i3) { block = 18; continue; }
                case 16:
                    i8 = 3;
                    if (i5 > i8) { block = 18; continue; }
                case 17:
                    i7 = api.u5.MinimalEncoder$b.f(o7);
                    i7 = i7 + i3;
                    block = 19; continue;
                case 18:
                    i7 = api.u5.MinimalEncoder$b.f(o7);
                case 19:
                    if (i7 >= i6) { block = 21; continue; }
                case 20:
                    i2 = i5;
                    i6 = i7;
                case 21:
                    i5 = i5 + 1;
                    block = 13; continue;
                case 22:
                    if (i2 < 0) { block = 24; continue; }
                case 23:
                    arg1 = api.u5.MinimalEncoder$e.$allocate();
                    o0 = ((Object[]) o1)[i0];
                    o0 = ((Object[]) o0)[i2];
                    ((api.u5.MinimalEncoder$e) arg1).$init(o0);
                    return arg1;
                case 24:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to encode \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = "\"";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** j(Lu5/k$c;IZ[I)I */
    public static int j(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        long lA0 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = arg2;
                    i2 = i0;
                case 1:
                    i3 = ((api.r5.MinimalECIInput) arg1).length();
                    if (i1 >= i3) { block = 24; continue; }
                case 2:
                    i3 = ((api.r5.MinimalECIInput) arg1).b(i1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    ((int[]) arg4)[i0] = i0;
                    return i0;
                case 4:
                    i3 = ((api.r5.MinimalECIInput) arg1).charAt(i1);
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    i4 = api.u5.HighLevelEncoder.h(i3);
                    if (i4 != 0) { block = 8; continue; }
                case 6:
                    if (arg3 != 0) { block = 9; continue; }
                case 7:
                    i4 = api.u5.HighLevelEncoder.j(i3);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    i2 = i2 + 1;
                    block = 18; continue;
                case 9:
                    i4 = ((api.r5.MinimalECIInput) arg1).f();
                    i4 = api.u5.MinimalEncoder.k(i3, i4);
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    i2 = i2 + 2;
                    block = 18; continue;
                case 11:
                    i3 = i3 & 255;
                    i4 = 128;
                    if (i3 < i4) { block = 17; continue; }
                case 12:
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    i4 = i3 + -128;
                    i4 = (char) i4;
                    i4 = api.u5.HighLevelEncoder.h(i4);
                    if (i4 != 0) { block = 16; continue; }
                case 14:
                    if (arg3 != 0) { block = 17; continue; }
                case 15:
                    i3 = i3 + -128;
                    i3 = (char) i3;
                    i3 = api.u5.HighLevelEncoder.j(i3);
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    i2 = i2 + 3;
                    block = 18; continue;
                case 17:
                    i2 = i2 + 4;
                case 18:
                    i3 = i2 % 3;
                    if (i3 == 0) { block = 23; continue; }
                case 19:
                    i3 = i2 + -2;
                    i3 = i3 % 3;
                    if (i3 != 0) { block = 22; continue; }
                case 20:
                    i3 = i1 + 1;
                    i4 = ((api.r5.MinimalECIInput) arg1).length();
                    if (i3 != i4) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 23:
                    i1 = i1 - arg2;
                    i1 = i1 + 1;
                    ((int[]) arg4)[i0] = i1;
                    lA0 = Double.doubleToRawLongBits((double) i2);
                    lA2 = 4613937818241073152L;
                    lA0 = Double.doubleToRawLongBits(Double.longBitsToDouble(lA0) / Double.longBitsToDouble(lA2));
                    lA0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(lA0)));
                    iA0 = (int) Double.longBitsToDouble(lA0);
                    return iA0;
                case 24:
                    ((int[]) arg4)[i0] = i0;
                    return i0;
            }
        }
    }

    /** k(CI)Z */
    public static int k(int arg1, int arg2) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == arg2) { block = 4; continue; }
                case 1:
                    arg2 = 128;
                    if (arg1 < arg2) { block = 4; continue; }
                case 2:
                    arg2 = 255;
                    if (arg1 > arg2) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA0 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** l(C)Z */
    public static int l(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 31;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** m(CI)Z */
    public static int m(int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u5.MinimalEncoder.a;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    i4 = 1;
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    i5 = ((char[]) o0)[i3];
                    if (i5 != arg1) { block = 4; continue; }
                case 3:
                    return i4;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    if (arg1 != arg2) { block = 7; continue; }
                case 6:
                    i2 = i4;
                case 7:
                    return i2;
            }
        }
    }

    /** n(C)Z */
    public static int n(int arg1) throws Throwable {
        arg1 = api.u5.MinimalEncoder.l(arg1);
        return arg1;
    }

    /** o(CI)Z */
    public static int o(int arg1, int arg2) throws Throwable {
        arg1 = api.u5.MinimalEncoder.m(arg1, arg2);
        return arg1;
    }
}
