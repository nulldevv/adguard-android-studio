package lowered.C2;

/** C2.g */
public final class g {
    public boolean a;
    public boolean b;
    public boolean c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 7;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        ((api.C2.g) o0).$init(i1, i2, i3, i4, o5);
        return;
    }

    /** <init>(ZZZ)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.C2.g) self).a = arg1;
        ((api.C2.g) self).b = arg2;
        ((api.C2.g) self).c = arg3;
        return;
    }

    /** <init>(ZZZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 1;
                    i0 = 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                case 2:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg2 = i0;
                case 4:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    arg3 = i0;
                case 6:
                    ((api.C2.g) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.C2.g) self).b;
        return i0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.C2.g) self).c;
        return i0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.C2.g) self).a;
        return i0;
    }
}
