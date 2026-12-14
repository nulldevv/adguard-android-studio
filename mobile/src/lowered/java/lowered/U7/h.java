package lowered.U7;

/** U7.h */
public final class h {

    /** a(Ljava/util/Collection;Ljava/util/Collection;LJ7/a;)Ljava/util/List; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newValueParameterTypes";
                    o1 = arg1;
                    api.kotlin.jvm.internal.p.g(o1, o0);
                    o0 = "oldValueParameters";
                    o2 = arg2;
                    api.kotlin.jvm.internal.p.g(o2, o0);
                    o0 = "newOwner";
                    o13 = arg3;
                    api.kotlin.jvm.internal.p.g(o13, o0);
                    ((api.java.util.Collection) arg1).size();
                    ((api.java.util.Collection) arg2).size();
                    o0 = api.f7.q.h1(arg1, arg2);
                    o14 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) o14).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    o2 = ((api.e7.n) o1).a();
                    o7 = o2;
                    o7 = bridge.Runtime.cast(o7, api.A8.G.class);
                    o1 = ((api.e7.n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.J7.k0.class);
                    o15 = api.M7.L.$allocate();
                    i4 = ((api.J7.k0) o1).f();
                    o5 = ((api.K7.a) o1).getAnnotations();
                    o6 = ((api.J7.J) o1).getName();
                    o2 = "getName(...)";
                    api.kotlin.jvm.internal.p.f(o6, o2);
                    i8 = ((api.J7.k0) o1).m0();
                    i9 = ((api.J7.k0) o1).W();
                    i10 = ((api.J7.k0) o1).U();
                    o2 = ((api.J7.k0) o1).d0();
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o2 = api.q8.c.p(arg3);
                    o2 = ((api.J7.H) o2).o();
                    o2 = ((api.G7.h) o2).k(o7);
                case 4:
                    o11 = o2;
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                    block = 4; continue;
                case 6:
                    o12 = ((api.J7.p) o1).getSource();
                    o1 = "getSource(...)";
                    api.kotlin.jvm.internal.p.f(o12, o1);
                    i3 = 0;
                    o3 = null;
                    o1 = o15;
                    o2 = arg3;
                    ((api.M7.L) o1).$init(o2, o3, i4, o5, o6, o7, i8, i9, i10, o11, o12);
                    ((api.java.util.Collection) o14).add(o15);
                    block = 1; continue;
                case 7:
                    return o14;
            }
        }
    }

    /** b(LJ7/e;)LW7/l; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = api.q8.c.u(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.J7.e) arg1).O();
                    i2 = (o1 instanceof api.W7.l ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = o1;
                    o0 = bridge.Runtime.cast(o0, api.W7.l.class);
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.U7.h.b(arg1);
                case 6:
                    return o0;
            }
        }
    }
}
