package lowered.A5;

/** MatrixUtil.java (A5.e) */
public final class MatrixUtil {
    /** [[I */
    public static int[][] a;
    /** [[I */
    public static int[][] b;
    /** [[I */
    public static int[][] c;
    /** [[I */
    public static int[][] d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0;
        i0 = 1;
        i1 = 7;
        o2 = new int[i1];
        ((int[]) o2)[0] = 1;
        ((int[]) o2)[1] = 1;
        ((int[]) o2)[2] = 1;
        ((int[]) o2)[3] = 1;
        ((int[]) o2)[4] = 1;
        ((int[]) o2)[5] = 1;
        ((int[]) o2)[6] = 1;
        i9 = 0;
        o9 = null;
        o3 = new int[i1];
        ((int[]) o3)[0] = 1;
        ((int[]) o3)[1] = 0;
        ((int[]) o3)[2] = 0;
        ((int[]) o3)[3] = 0;
        ((int[]) o3)[4] = 0;
        ((int[]) o3)[5] = 0;
        ((int[]) o3)[6] = 1;
        o4 = new int[i1];
        ((int[]) o4)[0] = 1;
        ((int[]) o4)[1] = 0;
        ((int[]) o4)[2] = 1;
        ((int[]) o4)[3] = 1;
        ((int[]) o4)[4] = 1;
        ((int[]) o4)[5] = 0;
        ((int[]) o4)[6] = 1;
        o5 = new int[i1];
        ((int[]) o5)[0] = 1;
        ((int[]) o5)[1] = 0;
        ((int[]) o5)[2] = 1;
        ((int[]) o5)[3] = 1;
        ((int[]) o5)[4] = 1;
        ((int[]) o5)[5] = 0;
        ((int[]) o5)[6] = 1;
        o6 = new int[i1];
        ((int[]) o6)[0] = 1;
        ((int[]) o6)[1] = 0;
        ((int[]) o6)[2] = 1;
        ((int[]) o6)[3] = 1;
        ((int[]) o6)[4] = 1;
        ((int[]) o6)[5] = 0;
        ((int[]) o6)[6] = 1;
        o7 = new int[i1];
        ((int[]) o7)[0] = 1;
        ((int[]) o7)[1] = 0;
        ((int[]) o7)[2] = 0;
        ((int[]) o7)[3] = 0;
        ((int[]) o7)[4] = 0;
        ((int[]) o7)[5] = 0;
        ((int[]) o7)[6] = 1;
        o8 = new int[i1];
        ((int[]) o8)[0] = 1;
        ((int[]) o8)[1] = 1;
        ((int[]) o8)[2] = 1;
        ((int[]) o8)[3] = 1;
        ((int[]) o8)[4] = 1;
        ((int[]) o8)[5] = 1;
        ((int[]) o8)[6] = 1;
        o2 = new int[][] {(int[]) o2, (int[]) o3, (int[]) o4, (int[]) o5, (int[]) o6, (int[]) o7, (int[]) o8};
        api.A5.MatrixUtil.a = o2;
        o2 = new int[] {i0, i0, i0, i0, i0};
        o3 = new int[] {i0, i9, i9, i9, i0};
        o4 = new int[] {i0, i9, i0, i9, i0};
        o5 = new int[] {i0, i9, i9, i9, i0};
        o6 = new int[] {i0, i0, i0, i0, i0};
        o2 = new int[][] {(int[]) o2, (int[]) o3, (int[]) o4, (int[]) o5, (int[]) o6};
        api.A5.MatrixUtil.b = o2;
        o2 = new int[i1];
        o10 = o2;
        ((int[]) o2)[0] = -1;
        ((int[]) o2)[1] = -1;
        ((int[]) o2)[2] = -1;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o11 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 18;
        ((int[]) o2)[2] = -1;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o12 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 22;
        ((int[]) o2)[2] = -1;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o13 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 26;
        ((int[]) o2)[2] = -1;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o14 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = -1;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o15 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 34;
        ((int[]) o2)[2] = -1;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o16 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 22;
        ((int[]) o2)[2] = 38;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o17 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 24;
        ((int[]) o2)[2] = 42;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o18 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 26;
        ((int[]) o2)[2] = 46;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o19 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 28;
        ((int[]) o2)[2] = 50;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o20 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 54;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o21 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 32;
        ((int[]) o2)[2] = 58;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o22 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 34;
        ((int[]) o2)[2] = 62;
        ((int[]) o2)[3] = -1;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o23 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 26;
        ((int[]) o2)[2] = 46;
        ((int[]) o2)[3] = 66;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o24 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 26;
        ((int[]) o2)[2] = 48;
        ((int[]) o2)[3] = 70;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o25 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 26;
        ((int[]) o2)[2] = 50;
        ((int[]) o2)[3] = 74;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o26 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 54;
        ((int[]) o2)[3] = 78;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o27 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 56;
        ((int[]) o2)[3] = 82;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o28 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 58;
        ((int[]) o2)[3] = 86;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o29 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 34;
        ((int[]) o2)[2] = 62;
        ((int[]) o2)[3] = 90;
        ((int[]) o2)[4] = -1;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o30 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 28;
        ((int[]) o2)[2] = 50;
        ((int[]) o2)[3] = 72;
        ((int[]) o2)[4] = 94;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o31 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 26;
        ((int[]) o2)[2] = 50;
        ((int[]) o2)[3] = 74;
        ((int[]) o2)[4] = 98;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o32 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 54;
        ((int[]) o2)[3] = 78;
        ((int[]) o2)[4] = 102;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o33 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 28;
        ((int[]) o2)[2] = 54;
        ((int[]) o2)[3] = 80;
        ((int[]) o2)[4] = 106;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o34 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 32;
        ((int[]) o2)[2] = 58;
        ((int[]) o2)[3] = 84;
        ((int[]) o2)[4] = 110;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o35 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 58;
        ((int[]) o2)[3] = 86;
        ((int[]) o2)[4] = 114;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o36 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 34;
        ((int[]) o2)[2] = 62;
        ((int[]) o2)[3] = 90;
        ((int[]) o2)[4] = 118;
        ((int[]) o2)[5] = -1;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o37 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 26;
        ((int[]) o2)[2] = 50;
        ((int[]) o2)[3] = 74;
        ((int[]) o2)[4] = 98;
        ((int[]) o2)[5] = 122;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o38 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 54;
        ((int[]) o2)[3] = 78;
        ((int[]) o2)[4] = 102;
        ((int[]) o2)[5] = 126;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o39 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 26;
        ((int[]) o2)[2] = 52;
        ((int[]) o2)[3] = 78;
        ((int[]) o2)[4] = 104;
        ((int[]) o2)[5] = 130;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o40 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 56;
        ((int[]) o2)[3] = 82;
        ((int[]) o2)[4] = 108;
        ((int[]) o2)[5] = 134;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o41 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 34;
        ((int[]) o2)[2] = 60;
        ((int[]) o2)[3] = 86;
        ((int[]) o2)[4] = 112;
        ((int[]) o2)[5] = 138;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o42 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 58;
        ((int[]) o2)[3] = 86;
        ((int[]) o2)[4] = 114;
        ((int[]) o2)[5] = 142;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o43 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 34;
        ((int[]) o2)[2] = 62;
        ((int[]) o2)[3] = 90;
        ((int[]) o2)[4] = 118;
        ((int[]) o2)[5] = 146;
        ((int[]) o2)[6] = -1;
        o2 = new int[i1];
        o44 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 54;
        ((int[]) o2)[3] = 78;
        ((int[]) o2)[4] = 102;
        ((int[]) o2)[5] = 126;
        ((int[]) o2)[6] = 150;
        o2 = new int[i1];
        o45 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 24;
        ((int[]) o2)[2] = 50;
        ((int[]) o2)[3] = 76;
        ((int[]) o2)[4] = 102;
        ((int[]) o2)[5] = 128;
        ((int[]) o2)[6] = 154;
        o2 = new int[i1];
        o46 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 28;
        ((int[]) o2)[2] = 54;
        ((int[]) o2)[3] = 80;
        ((int[]) o2)[4] = 106;
        ((int[]) o2)[5] = 132;
        ((int[]) o2)[6] = 158;
        o2 = new int[i1];
        o47 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 32;
        ((int[]) o2)[2] = 58;
        ((int[]) o2)[3] = 84;
        ((int[]) o2)[4] = 110;
        ((int[]) o2)[5] = 136;
        ((int[]) o2)[6] = 162;
        o2 = new int[i1];
        o48 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 26;
        ((int[]) o2)[2] = 54;
        ((int[]) o2)[3] = 82;
        ((int[]) o2)[4] = 110;
        ((int[]) o2)[5] = 138;
        ((int[]) o2)[6] = 166;
        o2 = new int[i1];
        o49 = o2;
        ((int[]) o2)[0] = 6;
        ((int[]) o2)[1] = 30;
        ((int[]) o2)[2] = 58;
        ((int[]) o2)[3] = 86;
        ((int[]) o2)[4] = 114;
        ((int[]) o2)[5] = 142;
        ((int[]) o2)[6] = 170;
        o2 = new int[][] {(int[]) o10, (int[]) o11, (int[]) o12, (int[]) o13, (int[]) o14, (int[]) o15, (int[]) o16, (int[]) o17, (int[]) o18, (int[]) o19, (int[]) o20, (int[]) o21, (int[]) o22, (int[]) o23, (int[]) o24, (int[]) o25, (int[]) o26, (int[]) o27, (int[]) o28, (int[]) o29, (int[]) o30, (int[]) o31, (int[]) o32, (int[]) o33, (int[]) o34, (int[]) o35, (int[]) o36, (int[]) o37, (int[]) o38, (int[]) o39, (int[]) o40, (int[]) o41, (int[]) o42, (int[]) o43, (int[]) o44, (int[]) o45, (int[]) o46, (int[]) o47, (int[]) o48, (int[]) o49};
        api.A5.MatrixUtil.c = o2;
        i2 = 8;
        o10 = new int[] {i2, i9};
        o11 = new int[] {i2, i0};
        i3 = 2;
        o12 = new int[] {i2, i3};
        i4 = 3;
        o13 = new int[] {i2, i4};
        i5 = 4;
        o14 = new int[] {i2, i5};
        i6 = 5;
        o15 = new int[] {i2, i6};
        o16 = new int[] {i2, i1};
        o17 = new int[] {i2, i2};
        o18 = new int[] {i1, i2};
        o19 = new int[] {i6, i2};
        o20 = new int[] {i5, i2};
        o21 = new int[] {i4, i2};
        o22 = new int[] {i3, i2};
        o23 = new int[] {i0, i2};
        o24 = new int[] {i9, i2};
        o0 = new int[][] {(int[]) o10, (int[]) o11, (int[]) o12, (int[]) o13, (int[]) o14, (int[]) o15, (int[]) o16, (int[]) o17, (int[]) o18, (int[]) o19, (int[]) o20, (int[]) o21, (int[]) o22, (int[]) o23, (int[]) o24};
        api.A5.MatrixUtil.d = o0;
        return;
    }

    /** a(Lr5/a;Lz5/a;Lz5/c;ILA5/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        api.A5.MatrixUtil.c(arg5);
        api.A5.MatrixUtil.d(arg3, arg5);
        api.A5.MatrixUtil.l(arg2, arg4, arg5);
        api.A5.MatrixUtil.s(arg3, arg5);
        api.A5.MatrixUtil.f(arg1, arg4, arg5);
        return;
    }

    /** b(II)I */
    public static int b(int arg1, int arg2) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 5; continue; }
                case 1:
                    i0 = api.A5.MatrixUtil.n(arg2);
                    i1 = i0 + -1;
                    arg1 = arg1 << i1;
                case 2:
                    i1 = api.A5.MatrixUtil.n(arg1);
                    if (i1 < i0) { block = 4; continue; }
                case 3:
                    i1 = api.A5.MatrixUtil.n(arg1);
                    i1 = i1 - i0;
                    i1 = arg2 << i1;
                    arg1 = arg1 ^ i1;
                    block = 2; continue;
                case 4:
                    return arg1;
                case 5:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "0 polynomial";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** c(LA5/b;)V */
    public static void c(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.A5.ByteMatrix) arg1).a(i0);
        return;
    }

    /** d(Lz5/c;LA5/b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        api.A5.MatrixUtil.j(arg2);
        api.A5.MatrixUtil.e(arg2);
        api.A5.MatrixUtil.r(arg1, arg2);
        api.A5.MatrixUtil.k(arg2);
        return;
    }

    /** e(LA5/b;)V */
    public static void e(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.A5.ByteMatrix) arg1).d();
                    i1 = 8;
                    i0 = i0 - i1;
                    i0 = ((api.A5.ByteMatrix) arg1).b(i1, i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.A5.ByteMatrix) arg1).d();
                    i0 = i0 - i1;
                    i2 = 1;
                    ((api.A5.ByteMatrix) arg1).f(i1, i0, i2);
                    return;
                case 2:
                    arg1 = api.o5.WriterException.$allocate();
                    ((api.o5.WriterException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Lr5/a;ILA5/b;)V */
    public static void f(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.A5.ByteMatrix) arg3).e();
                    i0 = i0 + -1;
                    i1 = ((api.A5.ByteMatrix) arg3).d();
                    i1 = i1 + -1;
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    i4 = i2;
                    i5 = i3;
                case 1:
                    if (i0 <= 0) { block = 20; continue; }
                case 2:
                    i6 = 6;
                    if (i0 != i6) { block = 4; continue; }
                case 3:
                    i0 = i0 + -1;
                case 4:
                    if (i1 < 0) { block = 19; continue; }
                case 5:
                    i6 = ((api.A5.ByteMatrix) arg3).d();
                    if (i1 >= i6) { block = 19; continue; }
                case 6:
                    i6 = i2;
                case 7:
                    i7 = 2;
                    if (i6 >= i7) { block = 18; continue; }
                case 8:
                    i7 = i0 - i6;
                    i8 = ((api.A5.ByteMatrix) arg3).b(i7, i1);
                    i8 = api.A5.MatrixUtil.o(i8);
                    if (i8 != 0) { block = 10; continue; }
                case 9:
                    block = 17; continue;
                case 10:
                    i8 = ((api.r5.BitArray) arg1).g();
                    if (i4 >= i8) { block = 12; continue; }
                case 11:
                    i8 = ((api.r5.BitArray) arg1).f(i4);
                    i4 = i4 + 1;
                    block = 13; continue;
                case 12:
                    i8 = i2;
                case 13:
                    if (arg2 == i3) { block = 16; continue; }
                case 14:
                    i9 = api.A5.MaskUtil.f(arg2, i7, i1);
                    if (i9 == 0) { block = 16; continue; }
                case 15:
                    i8 = i8 ^ 1;
                case 16:
                    ((api.A5.ByteMatrix) arg3).g(i7, i1, i8);
                case 17:
                    i6 = i6 + 1;
                    block = 7; continue;
                case 18:
                    i1 = i1 + i5;
                    block = 4; continue;
                case 19:
                    i5 = -i5;
                    i1 = i1 + i5;
                    i0 = i0 + -2;
                    block = 1; continue;
                case 20:
                    arg2 = ((api.r5.BitArray) arg1).g();
                    if (i4 != arg2) { block = 22; continue; }
                case 21:
                    return;
                case 22:
                    oA1 = api.o5.WriterException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Not all bits consumed: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(i4);
                    i0 = 47;
                    ((api.java.lang.StringBuilder) arg3).append$2(i0);
                    iA0 = ((api.r5.BitArray) arg1).g();
                    ((api.java.lang.StringBuilder) arg3).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.o5.WriterException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** g(IILA5/b;)V */
    public static void g(int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 8;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    i2 = arg1 + i1;
                    i3 = ((api.A5.ByteMatrix) arg3).b(i2, arg2);
                    i3 = api.A5.MatrixUtil.o(i3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    ((api.A5.ByteMatrix) arg3).f(i2, arg2, i0);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    oA0 = api.o5.WriterException.$allocate();
                    ((api.o5.WriterException) oA0).$init();
                    throw (Throwable) oA0;
                case 5:
                    return;
            }
        }
    }

    /** h(IILA5/b;)V */
    public static void h(int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 5;
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o3 = api.A5.MatrixUtil.b;
                    o3 = ((Object[]) o3)[i1];
                    i4 = i0;
                case 3:
                    if (i4 >= i2) { block = 5; continue; }
                case 4:
                    i5 = arg1 + i4;
                    i6 = arg2 + i1;
                    i7 = ((int[]) o3)[i4];
                    ((api.A5.ByteMatrix) arg3).f(i5, i6, i7);
                    i4 = i4 + 1;
                    block = 3; continue;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** i(IILA5/b;)V */
    public static void i(int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 7;
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o3 = api.A5.MatrixUtil.a;
                    o3 = ((Object[]) o3)[i1];
                    i4 = i0;
                case 3:
                    if (i4 >= i2) { block = 5; continue; }
                case 4:
                    i5 = arg1 + i4;
                    i6 = arg2 + i1;
                    i7 = ((int[]) o3)[i4];
                    ((api.A5.ByteMatrix) arg3).f(i5, i6, i7);
                    i4 = i4 + 1;
                    block = 3; continue;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** j(LA5/b;)V */
    public static void j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = api.A5.MatrixUtil.a;
        i1 = 0;
        o1 = null;
        o0 = ((Object[]) o0)[i1];
        i0 = java.lang.reflect.Array.getLength(o0);
        api.A5.MatrixUtil.i(i1, i1, arg1);
        i2 = ((api.A5.ByteMatrix) arg1).e();
        i2 = i2 - i0;
        api.A5.MatrixUtil.i(i2, i1, arg1);
        i2 = ((api.A5.ByteMatrix) arg1).e();
        i2 = i2 - i0;
        api.A5.MatrixUtil.i(i1, i2, arg1);
        i0 = 7;
        api.A5.MatrixUtil.g(i1, i0, arg1);
        i2 = ((api.A5.ByteMatrix) arg1).e();
        i2 = i2 + -8;
        api.A5.MatrixUtil.g(i2, i0, arg1);
        i2 = ((api.A5.ByteMatrix) arg1).e();
        i2 = i2 + -8;
        api.A5.MatrixUtil.g(i1, i2, arg1);
        api.A5.MatrixUtil.m(i0, i1, arg1);
        i2 = ((api.A5.ByteMatrix) arg1).d();
        i2 = i2 + -8;
        api.A5.MatrixUtil.m(i2, i1, arg1);
        i1 = ((api.A5.ByteMatrix) arg1).d();
        i1 = i1 - i0;
        api.A5.MatrixUtil.m(i0, i1, arg1);
        return;
    }

    /** k(LA5/b;)V */
    public static void k(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    i1 = i0;
                case 1:
                    i2 = ((api.A5.ByteMatrix) arg1).e();
                    i2 = i2 - i0;
                    if (i1 >= i2) { block = 7; continue; }
                case 2:
                    i2 = i1 + 1;
                    i3 = i2 % 2;
                    i4 = 6;
                    i5 = ((api.A5.ByteMatrix) arg1).b(i1, i4);
                    i5 = api.A5.MatrixUtil.o(i5);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    ((api.A5.ByteMatrix) arg1).f(i1, i4, i3);
                case 4:
                    i5 = ((api.A5.ByteMatrix) arg1).b(i4, i1);
                    i5 = api.A5.MatrixUtil.o(i5);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    ((api.A5.ByteMatrix) arg1).f(i4, i1, i3);
                case 6:
                    i1 = i2;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** l(Lz5/a;ILA5/b;)V */
    public static void l(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o0).$init();
                    api.A5.MatrixUtil.p(arg1, arg2, o0);
                    iA0 = 0;
                    arg1 = null;
                    arg2 = iA0;
                case 1:
                    i1 = ((api.r5.BitArray) o0).g();
                    if (arg2 >= i1) { block = 6; continue; }
                case 2:
                    i1 = ((api.r5.BitArray) o0).g();
                    i2 = 1;
                    i1 = i1 - i2;
                    i1 = i1 - arg2;
                    i1 = ((api.r5.BitArray) o0).f(i1);
                    o3 = api.A5.MatrixUtil.d;
                    o3 = ((Object[]) o3)[arg2];
                    i4 = ((int[]) o3)[iA0];
                    i3 = ((int[]) o3)[i2];
                    ((api.A5.ByteMatrix) arg3).g(i4, i3, i1);
                    i3 = 8;
                    if (arg2 >= i3) { block = 4; continue; }
                case 3:
                    i4 = ((api.A5.ByteMatrix) arg3).e();
                    i4 = i4 - arg2;
                    i4 = i4 - i2;
                    i2 = i3;
                    i3 = i4;
                    block = 5; continue;
                case 4:
                    i2 = ((api.A5.ByteMatrix) arg3).d();
                    i2 = i2 + -7;
                    i4 = arg2 + -8;
                    i2 = i2 + i4;
                case 5:
                    ((api.A5.ByteMatrix) arg3).g(i3, i2, i1);
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** m(IILA5/b;)V */
    public static void m(int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 7;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    i2 = arg2 + i1;
                    i3 = ((api.A5.ByteMatrix) arg3).b(arg1, i2);
                    i3 = api.A5.MatrixUtil.o(i3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    ((api.A5.ByteMatrix) arg3).f(arg1, i2, i0);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    oA0 = api.o5.WriterException.$allocate();
                    ((api.o5.WriterException) oA0).$init();
                    throw (Throwable) oA0;
                case 5:
                    return;
            }
        }
    }

    /** n(I)I */
    public static int n(int arg1) throws Throwable {
        arg1 = api.java.lang.Integer.numberOfLeadingZeros(arg1);
        arg1 = 32 - arg1;
        return arg1;
    }

    /** o(I)Z */
    public static int o(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != i0) { block = 2; continue; }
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

    /** p(Lz5/a;ILr5/a;)V */
    public static void p(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.A5.QRCode.b(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA0 = ((api.z5.ErrorCorrectionLevel) arg1).getBits();
                    iA0 = iA0 << 3;
                    iA0 = iA0 | arg2;
                    arg2 = 5;
                    ((api.r5.BitArray) arg3).c(iA0, arg2);
                    arg2 = 1335;
                    iA0 = api.A5.MatrixUtil.b(iA0, arg2);
                    arg2 = 10;
                    ((api.r5.BitArray) arg3).c(iA0, arg2);
                    arg1 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) arg1).$init();
                    arg2 = 21522;
                    i0 = 15;
                    ((api.r5.BitArray) arg1).c(arg2, i0);
                    ((api.r5.BitArray) arg3).k(arg1);
                    iA0 = ((api.r5.BitArray) arg3).g();
                    if (iA0 != i0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.o5.WriterException.$allocate();
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "should not happen but we got: ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    iA2 = ((api.r5.BitArray) arg3).g();
                    ((api.java.lang.StringBuilder) oA1).append(iA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.o5.WriterException) arg1).$init(oA1);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.o5.WriterException.$allocate();
                    oA1 = "Invalid mask pattern";
                    ((api.o5.WriterException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** q(Lz5/c;Lr5/a;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z5.Version) arg1).f();
                    i1 = 6;
                    ((api.r5.BitArray) arg2).c(i0, i1);
                    iA0 = ((api.z5.Version) arg1).f();
                    i0 = 7973;
                    iA0 = api.A5.MatrixUtil.b(iA0, i0);
                    i0 = 12;
                    ((api.r5.BitArray) arg2).c(iA0, i0);
                    iA0 = ((api.r5.BitArray) arg2).g();
                    i0 = 18;
                    if (iA0 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.o5.WriterException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "should not happen but we got: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    iA1 = ((api.r5.BitArray) arg2).g();
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.o5.WriterException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** r(Lz5/c;LA5/b;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z5.Version) arg1).f();
                    i1 = 2;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA0 = ((api.z5.Version) arg1).f();
                    iA0 = iA0 + -1;
                    o0 = api.A5.MatrixUtil.c;
                    arg1 = ((Object[]) o0)[iA0];
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    if (i2 >= i0) { block = 12; continue; }
                case 4:
                    i3 = ((int[]) arg1)[i2];
                    if (i3 < 0) { block = 11; continue; }
                case 5:
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i5 = i1;
                case 6:
                    if (i5 >= i4) { block = 11; continue; }
                case 7:
                    i6 = ((int[]) arg1)[i5];
                    if (i6 < 0) { block = 10; continue; }
                case 8:
                    i7 = ((api.A5.ByteMatrix) arg2).b(i6, i3);
                    i7 = api.A5.MatrixUtil.o(i7);
                    if (i7 == 0) { block = 10; continue; }
                case 9:
                    i6 = i6 + -2;
                    i7 = i3 + -2;
                    api.A5.MatrixUtil.h(i6, i7, arg2);
                case 10:
                    i5 = i5 + 1;
                    block = 6; continue;
                case 11:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 12:
                    return;
            }
        }
    }

    /** s(Lz5/c;LA5/b;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z5.Version) arg1).f();
                    i1 = 7;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o0).$init();
                    api.A5.MatrixUtil.q(arg1, o0);
                    iA0 = 0;
                    arg1 = null;
                    i1 = 17;
                    i2 = iA0;
                case 3:
                    i3 = 6;
                    if (i2 >= i3) { block = 8; continue; }
                case 4:
                    i3 = iA0;
                case 5:
                    i4 = 3;
                    if (i3 >= i4) { block = 7; continue; }
                case 6:
                    i4 = ((api.r5.BitArray) o0).f(i1);
                    i1 = i1 + -1;
                    i5 = ((api.A5.ByteMatrix) arg2).d();
                    i5 = i5 + -11;
                    i5 = i5 + i3;
                    ((api.A5.ByteMatrix) arg2).g(i2, i5, i4);
                    i5 = ((api.A5.ByteMatrix) arg2).d();
                    i5 = i5 + -11;
                    i5 = i5 + i3;
                    ((api.A5.ByteMatrix) arg2).g(i5, i2, i4);
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 8:
                    return;
            }
        }
    }
}
