package lowered.X7;

/** X7.i */
public final class i {

    /** a(LX7/G;Lr6/g;LX7/I;Lkotlin/jvm/functions/Function2;)LX7/n0; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.X7.C.d(arg1, arg2);
                    iA1 = ((api.X7.I) arg3).isLazy();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.X7.w0.$allocate();
                    ((api.X7.w0) arg2).$init(arg1, arg4);
                    block = 3; continue;
                case 2:
                    arg2 = api.X7.D0.$allocate();
                    i0 = 1;
                    ((api.X7.D0) arg2).$init(arg1, i0);
                case 3:
                    ((api.X7.a) arg2).I0(arg3, arg2, arg4);
                    return arg2;
            }
        }
    }

    /** b(LX7/G;Lr6/g;LX7/I;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LX7/n0; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.r6.h.e;
                case 2:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.X7.I.DEFAULT;
                case 4:
                    arg1 = api.X7.g.a(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** c(Lr6/g;Lkotlin/jvm/functions/Function2;Lr6/d;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r6.d) arg3).getContext();
                    arg1 = api.X7.C.e(o0, arg1);
                    api.X7.r0.f(arg1);
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = api.c8.B.$allocate();
                    ((api.c8.B) o0).$init(arg1, arg3);
                    arg1 = api.d8.b.c(o0, o0, arg2);
                    block = 8; continue;
                case 2:
                    o1 = api.r6.e.h;
                    o2 = ((api.r6.g) arg1).get(o1);
                    o0 = ((api.r6.g) o0).get(o1);
                    i0 = api.kotlin.jvm.internal.p.a(o2, o0);
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = api.X7.K0.$allocate();
                    ((api.X7.K0) o0).$init(arg1, arg3);
                    arg1 = ((api.X7.a) o0).getContext();
                    i1 = 0;
                    o1 = null;
                    o1 = api.c8.J.c(arg1, o1);
                case 4:
                    try {
                        arg2 = api.d8.b.c(o0, o0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    api.c8.J.a(arg1, o1);
                    arg1 = arg2;
                    block = 8; continue;
                case 6:
                    arg2 = caughtError;
                    api.c8.J.a(arg1, o1);
                    throw (Throwable) arg2;
                case 7:
                    o0 = api.X7.O.$allocate();
                    ((api.X7.O) o0).$init(arg1, arg3);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg2;
                    o3 = o0;
                    o4 = o0;
                    api.d8.a.e(o2, o3, o4, o5, i6, o7);
                    arg1 = ((api.X7.O) o0).J0();
                case 8:
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 10; continue; }
                case 9:
                    api.t6.h.c(arg3);
                case 10:
                    return arg1;
            }
        }
    }
}
