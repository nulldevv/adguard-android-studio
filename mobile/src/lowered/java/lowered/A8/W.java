package lowered.A8;

/** A8.W */
public final class W {

    /** a(Ljava/util/List;Ljava/util/List;LG7/h;)LA8/G; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A8.W$a.$allocate();
                    ((api.A8.W$a) o0).$init(arg1);
                    arg1 = api.A8.q0.g(o0);
                    arg2 = api.f7.q.l0(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.A8.G.class);
                    o0 = api.A8.x0.OUT_VARIANCE;
                    arg1 = ((api.A8.q0) arg1).p(arg2, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.G7.h) arg3).y();
                case 2:
                    api.kotlin.jvm.internal.p.d(arg1);
                    return arg1;
            }
        }
    }

    /** b(LJ7/g0;)LA8/G; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.J7.n) arg1).b();
                    o1 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i1 = (o0 instanceof api.J7.i ? 1 : 0);
                    o2 = "getUpperBounds(...)";
                    o3 = "getTypeConstructor(...)";
                    i4 = 10;
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.J7.i.class);
                    o0 = ((api.J7.h) o0).h();
                    o0 = ((api.A8.h0) o0).getParameters();
                    o1 = "getParameters(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o1).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.J7.g0.class);
                    o4 = ((api.J7.g0) o4).h();
                    api.kotlin.jvm.internal.p.f(o4, o3);
                    ((api.java.util.Collection) o1).add(o4);
                    block = 2; continue;
                case 4:
                    o0 = ((api.J7.g0) arg1).getUpperBounds();
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    arg1 = api.q8.c.j(arg1);
                    arg1 = api.A8.W.a(o1, o0, arg1);
                    block = 10; continue;
                case 5:
                    i1 = (o0 instanceof api.J7.y ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.J7.y.class);
                    o0 = ((api.J7.a) o0).getTypeParameters();
                    o1 = "getTypeParameters(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o1).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.J7.g0.class);
                    o4 = ((api.J7.g0) o4).h();
                    api.kotlin.jvm.internal.p.f(o4, o3);
                    ((api.java.util.Collection) o1).add(o4);
                    block = 7; continue;
                case 9:
                    o0 = ((api.J7.g0) arg1).getUpperBounds();
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    arg1 = api.q8.c.j(arg1);
                    arg1 = api.A8.W.a(o1, o0, arg1);
                case 10:
                    return arg1;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Unsupported descriptor type to build star projection type based on type parameters of it";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
