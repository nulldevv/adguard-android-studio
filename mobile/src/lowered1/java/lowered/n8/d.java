package lowered.n8;

/** n8.d */
public final class d {

    /** a(LA8/l0;LJ7/g0;)LA8/l0; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.n8.d.b(arg1, arg2);
        return arg1;
    }

    /** b(LA8/l0;LJ7/g0;)LA8/l0; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.A8.l0) arg1).a();
                    o1 = api.A8.x0.INVARIANT;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    arg2 = ((api.J7.g0) arg2).n();
                    o0 = ((api.A8.l0) arg1).a();
                    if (arg2 != o0) { block = 8; continue; }
                case 4:
                    iA1 = ((api.A8.l0) arg1).b();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg2 = api.A8.n0.$allocate();
                    o0 = api.A8.J.$allocate();
                    o1 = api.z8.f.e;
                    o2 = "NO_LOCKS";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o2 = api.n8.d$a.$allocate();
                    ((api.n8.d$a) o2).$init(arg1);
                    ((api.A8.J) o0).$init(o1, o2);
                    ((api.A8.n0) arg2).$init(o0);
                    block = 7; continue;
                case 6:
                    arg2 = api.A8.n0.$allocate();
                    arg1 = ((api.A8.l0) arg1).getType();
                    ((api.A8.n0) arg2).$init(arg1);
                case 7:
                    return arg2;
                case 8:
                    arg2 = api.A8.n0.$allocate();
                    arg1 = api.n8.d.c(arg1);
                    ((api.A8.n0) arg2).$init(arg1);
                    return arg2;
                case 9:
                    return arg1;
            }
        }
    }

    /** c(LA8/l0;)LA8/G; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "typeProjection";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.n8.a.$allocate();
        i6 = 14;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = o0;
        o2 = arg1;
        ((api.n8.a) o1).$init(o2, o3, i4, o5, i6, o7);
        return o0;
    }

    /** d(LA8/G;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.A8.G) arg1).J0();
        iA0 = (arg1 instanceof api.n8.b ? 1 : 0);
        return iA0;
    }

    /** e(LA8/o0;Z)LA8/o0; */
    public static Object e(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.A8.E ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.E.class);
                    o0 = ((api.A8.E) arg1).j();
                    o1 = ((api.A8.E) arg1).i();
                    arg1 = ((api.A8.E) arg1).j();
                    arg1 = api.f7.i.O0(o1, arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.n.class);
                    o3 = ((api.e7.n) o2).c();
                    o3 = bridge.Runtime.cast(o3, api.A8.l0.class);
                    o2 = ((api.e7.n) o2).d();
                    o2 = bridge.Runtime.cast(o2, api.J7.g0.class);
                    o2 = api.n8.d.b(o3, o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 2; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = new api.A8.l0[iA0];
                    arg1 = ((api.java.util.Collection) o1).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.l0[].class);
                    o1 = api.A8.E.$allocate();
                    ((api.A8.E) o1).$init(o0, arg1, arg2);
                    block = 6; continue;
                case 5:
                    o1 = api.n8.d$b.$allocate();
                    ((api.n8.d$b) o1).$init(arg1, arg2);
                case 6:
                    return o1;
            }
        }
    }

    /** f(LA8/o0;ZILjava/lang/Object;)LA8/o0; */
    public static Object f(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = 1;
                    arg3 = arg3 & iA3;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = iA3;
                case 2:
                    arg1 = api.n8.d.e(arg1, arg2);
                    return arg1;
            }
        }
    }
}
