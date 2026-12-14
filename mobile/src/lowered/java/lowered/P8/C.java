package lowered.P8;

/** P8.C */
public final class C {

    /** a(Lj7/g;Lj7/g;Z)Lj7/g; */
    public static Object a(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.P8.C.c(arg1);
                    i1 = api.P8.C.c(arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.j7.g) arg1).plus(arg2);
                    return arg1;
                case 3:
                    o0 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o0).$init();
                    ((api.kotlin.jvm.internal.G) o0).e = arg2;
                    arg2 = api.j7.h.e;
                    o2 = api.P8.C$b.$allocate();
                    ((api.P8.C$b) o2).$init(o0, arg3);
                    arg1 = ((api.j7.g) arg1).fold(arg2, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.j7.g.class);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.kotlin.jvm.internal.G) o0).e;
                    oA2 = bridge.Runtime.cast(oA2, api.j7.g.class);
                    o1 = api.P8.C$a.e;
                    arg2 = ((api.j7.g) oA2).fold(arg2, o1);
                    ((api.kotlin.jvm.internal.G) o0).e = arg2;
                case 5:
                    arg2 = ((api.kotlin.jvm.internal.G) o0).e;
                    arg2 = bridge.Runtime.cast(arg2, api.j7.g.class);
                    arg1 = ((api.j7.g) arg1).plus(arg2);
                    return arg1;
            }
        }
    }

    /** b(Lj7/g;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = 0;
        arg1 = null;
        return arg1;
    }

    /** c(Lj7/g;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.P8.C$c.e;
        arg1 = ((api.j7.g) arg1).fold(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA0;
    }

    /** d(LP8/G;Lj7/g;)Lj7/g; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.P8.G) arg1).getCoroutineContext();
                    i0 = 1;
                    arg1 = api.P8.C.a(arg1, arg2, i0);
                    arg2 = api.P8.T.a();
                    if (arg1 == arg2) { block = 3; continue; }
                case 1:
                    arg2 = api.j7.e.h;
                    arg2 = ((api.j7.g) arg1).get(arg2);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = api.P8.T.a();
                    arg1 = ((api.j7.g) arg1).plus(arg2);
                case 3:
                    return arg1;
            }
        }
    }

    /** e(Lj7/g;Lj7/g;)Lj7/g; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.P8.C.c(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.j7.g) arg1).plus(arg2);
                    return arg1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.P8.C.a(arg1, arg2, i0);
                    return arg1;
            }
        }
    }

    /** f(Ll7/e;)LP8/K0; */
    public static Object f(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.P8.O ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.l7.e) arg1).getCallerFrame();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = (arg1 instanceof api.P8.K0 ? 1 : 0);
                    if (i0 == 0) { block = 0; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.P8.K0.class);
                    return arg1;
            }
        }
    }

    /** g(Lj7/d;Lj7/g;Ljava/lang/Object;)LP8/K0; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.l7.e ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = api.P8.L0.e;
                    o0 = ((api.j7.g) arg2).get(o0);
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.l7.e.class);
                    arg1 = api.P8.C.f(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.P8.K0) arg1).K0(arg2, arg3);
                case 5:
                    return arg1;
                case 6:
                    return o1;
            }
        }
    }
}
