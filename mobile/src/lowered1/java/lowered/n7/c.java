package lowered.n7;

/** n7.c */
public final class c {

    /** a(III)I */
    public static int a(int arg1, int arg2, int arg3) throws Throwable {
        arg1 = api.n7.c.e(arg1, arg3);
        arg2 = api.n7.c.e(arg2, arg3);
        arg1 = arg1 - arg2;
        arg1 = api.n7.c.e(arg1, arg3);
        return arg1;
    }

    /** b(JJJ)J */
    public static long b(long arg1, long arg2, long arg3) throws Throwable {
        arg1 = api.n7.c.f(arg1, arg3);
        arg2 = api.n7.c.f(arg2, arg3);
        arg1 = arg1 - arg2;
        arg1 = api.n7.c.f(arg1, arg3);
        return arg1;
    }

    /** c(III)I */
    public static int c(int arg1, int arg2, int arg3) throws Throwable {
        Object oA0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 <= 0) { block = 4; continue; }
                case 1:
                    if (arg1 < arg2) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg1 = api.n7.c.a(arg2, arg1, arg3);
                    arg2 = arg2 - arg1;
                    block = 8; continue;
                case 4:
                    if (arg3 >= 0) { block = 9; continue; }
                case 5:
                    if (arg1 > arg2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg3 = -arg3;
                    arg1 = api.n7.c.a(arg1, arg2, arg3);
                    arg2 = arg2 + arg1;
                case 8:
                    return arg2;
                case 9:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "Step is zero.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** d(JJJ)J */
    public static long d(long arg1, long arg2, long arg3) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg3, l0);
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    i0 = Long.compare(arg1, arg2);
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    l0 = arg2;
                    l2 = arg1;
                    l4 = arg3;
                    arg1 = api.n7.c.b(l0, l2, l4);
                    arg2 = arg2 - arg1;
                    block = 8; continue;
                case 4:
                    if (i0 >= 0) { block = 9; continue; }
                case 5:
                    i0 = Long.compare(arg1, arg2);
                    if (i0 > 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    l5 = -arg3;
                    l1 = arg1;
                    l3 = arg2;
                    arg1 = api.n7.c.b(l1, l3, l5);
                    arg2 = arg2 + arg1;
                case 8:
                    return arg2;
                case 9:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "Step is zero.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** e(II)I */
    public static int e(int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 % arg2;
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = arg1 + arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** f(JJ)J */
    public static long f(long arg1, long arg2) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 % arg2;
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = arg1 + arg2;
                case 3:
                    return arg1;
            }
        }
    }
}
