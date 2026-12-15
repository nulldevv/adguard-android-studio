package lowered.r5;

/** MinimalECIInput.java (r5.f$b) */
public final class MinimalECIInput$b {
    public char a;
    public int b;
    /** Lr5/f$b; */
    public Object c;
    public int d;

    /** <init>(CLr5/d;ILr5/f$b;I)V */
    public static void initialize(Object self, int arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 1000;
                    if (arg1 != arg5) { block = 2; continue; }
                case 1:
                    arg5 = i0;
                    block = 3; continue;
                case 2:
                    arg5 = arg1;
                case 3:
                    ((api.r5.MinimalECIInput$b) self).a = arg5;
                    ((api.r5.MinimalECIInput$b) self).b = arg3;
                    ((api.r5.MinimalECIInput$b) self).c = arg4;
                    if (arg5 != i0) { block = 5; continue; }
                case 4:
                    arg1 = 1;
                    block = 6; continue;
                case 5:
                    oA1 = ((api.r5.ECIEncoderSet) arg2).b(arg1, arg3);
                    arg1 = java.lang.reflect.Array.getLength(oA1);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    iA2 = 0;
                    arg2 = null;
                    block = 9; continue;
                case 8:
                    iA2 = ((api.r5.MinimalECIInput$b) arg4).b;
                case 9:
                    if (iA2 == arg3) { block = 11; continue; }
                case 10:
                    arg1 = arg1 + 3;
                case 11:
                    if (arg4 == null) { block = 13; continue; }
                case 12:
                    iA2 = ((api.r5.MinimalECIInput$b) arg4).d;
                    arg1 = arg1 + iA2;
                case 13:
                    ((api.r5.MinimalECIInput$b) self).d = arg1;
                    return;
            }
        }
    }

    /** <init>(CLr5/d;ILr5/f$b;ILr5/f$a;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        ((api.r5.MinimalECIInput$b) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** a(Lr5/f$b;)I */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.r5.MinimalECIInput$b) arg1).b;
        return iA0;
    }

    /** b(Lr5/f$b;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.r5.MinimalECIInput$b) arg1).d;
        return iA0;
    }

    /** c(Lr5/f$b;)C */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.r5.MinimalECIInput$b) arg1).a;
        return iA0;
    }

    /** d(Lr5/f$b;)Lr5/f$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.r5.MinimalECIInput$b) arg1).c;
        return arg1;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.r5.MinimalECIInput$b) self).a;
                    i1 = 1000;
                    if (i0 != i1) { block = 2; continue; }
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
}
