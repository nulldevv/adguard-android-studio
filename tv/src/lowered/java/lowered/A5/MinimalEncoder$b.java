package lowered.A5;

/** MinimalEncoder.java (A5.f$b) */
public final class MinimalEncoder$b {
    /** Lz5/b; */
    public Object a;
    public int b;
    public int c;
    public int d;
    /** LA5/f$b; */
    public Object e;
    public int f;
    /** LA5/f; */
    public Object g;

    /** <init>(LA5/f;Lz5/b;IIILA5/f$b;Lz5/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0, iA6 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.A5.MinimalEncoder$b) self).g = arg1;
                    ((api.java.lang.Object) self).$init();
                    ((api.A5.MinimalEncoder$b) self).a = arg2;
                    ((api.A5.MinimalEncoder$b) self).b = arg3;
                    o0 = api.z5.Mode.BYTE;
                    if (arg2 == o0) { block = 4; continue; }
                case 1:
                    if (arg6 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = ((api.A5.MinimalEncoder$b) arg6).c;
                    block = 5; continue;
                case 4:
                    i1 = arg4;
                case 5:
                    ((api.A5.MinimalEncoder$b) self).c = i1;
                    ((api.A5.MinimalEncoder$b) self).d = arg5;
                    ((api.A5.MinimalEncoder$b) self).e = arg6;
                    i2 = 0;
                    o2 = null;
                    if (arg6 == null) { block = 7; continue; }
                case 6:
                    i3 = ((api.A5.MinimalEncoder$b) arg6).f;
                    block = 8; continue;
                case 7:
                    i3 = i2;
                case 8:
                    i4 = 1;
                    if (arg2 != o0) { block = 11; continue; }
                case 9:
                    if (arg6 != null) { block = 11; continue; }
                case 10:
                    if (i1 != 0) { block = 13; continue; }
                case 11:
                    if (arg6 == null) { block = 14; continue; }
                case 12:
                    i0 = ((api.A5.MinimalEncoder$b) arg6).c;
                    if (i1 == i0) { block = 14; continue; }
                case 13:
                    i2 = i4;
                case 14:
                    i0 = 4;
                    if (arg6 == null) { block = 17; continue; }
                case 15:
                    arg6 = ((api.A5.MinimalEncoder$b) arg6).a;
                    if (arg2 != arg6) { block = 17; continue; }
                case 16:
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    iA6 = ((api.z5.Mode) arg2).getCharacterCountBits(arg7);
                    iA6 = iA6 + i0;
                    i3 = i3 + iA6;
                case 18:
                    arg6 = api.A5.MinimalEncoder$a.b;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) arg6)[iA2];
                    if (iA2 == i4) { block = 35; continue; }
                case 19:
                    iA6 = 2;
                    if (iA2 == iA6) { block = 31; continue; }
                case 20:
                    iA7 = 3;
                    if (iA2 == iA7) { block = 25; continue; }
                case 21:
                    if (iA2 == i0) { block = 23; continue; }
                case 22:
                    block = 36; continue;
                case 23:
                    arg2 = api.A5.MinimalEncoder.c(arg1);
                    arg1 = api.A5.MinimalEncoder.b(arg1);
                    arg5 = arg5 + arg3;
                    arg1 = ((api.java.lang.String) arg1).substring(arg3, arg5);
                    arg1 = ((api.r5.ECIEncoderSet) arg2).c(arg1, arg4);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    iA1 = iA1 * 8;
                    i3 = i3 + iA1;
                    if (i2 == 0) { block = 36; continue; }
                case 24:
                    i3 = i3 + 12;
                    block = 36; continue;
                case 25:
                    if (arg5 != i4) { block = 27; continue; }
                case 26:
                    block = 30; continue;
                case 27:
                    if (arg5 != iA6) { block = 29; continue; }
                case 28:
                    i0 = 7;
                    block = 30; continue;
                case 29:
                    i0 = 10;
                case 30:
                    i3 = i3 + i0;
                    block = 36; continue;
                case 31:
                    if (arg5 != i4) { block = 33; continue; }
                case 32:
                    iA1 = 6;
                    block = 34; continue;
                case 33:
                    iA1 = 11;
                case 34:
                    i3 = i3 + iA1;
                    block = 36; continue;
                case 35:
                    i3 = i3 + 13;
                case 36:
                    ((api.A5.MinimalEncoder$b) self).f = i3;
                    return;
            }
        }
    }

    /** <init>(LA5/f;Lz5/b;IIILA5/f$b;Lz5/c;LA5/f$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        ((api.A5.MinimalEncoder$b) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** a(LA5/f$b;)I */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.A5.MinimalEncoder$b) arg1).d;
        return iA0;
    }

    /** b(LA5/f$b;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.A5.MinimalEncoder$b) arg1).c;
        return iA0;
    }

    /** c(LA5/f$b;)Lz5/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.A5.MinimalEncoder$b) arg1).a;
        return arg1;
    }

    /** d(LA5/f$b;)I */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.A5.MinimalEncoder$b) arg1).f;
        return iA0;
    }

    /** e(LA5/f$b;)LA5/f$b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.A5.MinimalEncoder$b) arg1).e;
        return arg1;
    }

    /** f(LA5/f$b;)I */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.A5.MinimalEncoder$b) arg1).b;
        return iA0;
    }
}
