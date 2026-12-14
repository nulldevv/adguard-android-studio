package lowered.T8;

/** T8.g */
public final class g {

    /** <init>(LS8/e;Lj7/g;ILR8/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.T8.f) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** <init>(LS8/e;Lj7/g;ILR8/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.j7.h.e;
                case 2:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = -3;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.R8.a.SUSPEND;
                case 6:
                    ((api.T8.g) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** f(Lj7/g;ILR8/a;)LT8/d; */
    public static Object f(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.T8.g.$allocate();
        o1 = ((api.T8.f) self).k;
        ((api.T8.g) o0).$init(o1, arg1, arg2, arg3);
        return o0;
    }

    /** m(LS8/f;Lj7/d;)Ljava/lang/Object; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T8.f) self).k;
                    arg1 = ((api.S8.e) o0).collect(arg1, arg2);
                    arg2 = api.k7.b.d();
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.e7.E.a;
                    return arg1;
            }
        }
    }
}
