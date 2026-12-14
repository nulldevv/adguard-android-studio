package lowered.f7;

/** f7.b */
public final class b {

    /** a(LI7/s0;ZZLR6/g0;)Lf7/a; */
    public static Object a(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg4 == null) { block = 3; continue; }
                case 1:
                    arg4 = api.n6.V.c(arg4);
                case 2:
                    o5 = arg4;
                    block = 4; continue;
                case 3:
                    iA3 = 0;
                    arg4 = null;
                    block = 2; continue;
                case 4:
                    arg4 = api.f7.a.$allocate();
                    i2 = 0;
                    o2 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 34;
                    i8 = 0;
                    o8 = null;
                    o0 = arg4;
                    o1 = arg1;
                    i3 = arg3;
                    i4 = arg2;
                    ((api.f7.a) o0).$init(o1, o2, i3, i4, o5, o6, i7, o8);
                    return arg4;
            }
        }
    }

    /** b(LI7/s0;ZZLR6/g0;ILjava/lang/Object;)Lf7/a; */
    public static Object b(Object arg1, int arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = i0;
                case 2:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg3 = i0;
                case 4:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    iA3 = 0;
                    arg4 = null;
                case 6:
                    arg1 = api.f7.b.a(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }
}
