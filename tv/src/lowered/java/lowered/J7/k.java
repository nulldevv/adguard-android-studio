package lowered.J7;

/** J7.k */
public final class k {

    /** a(LI7/w0;LM7/b;)Ljava/util/List; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.G) arg1).H0();
                    i0 = ((api.java.util.List) o0).size();
                    o1 = ((api.I7.G) arg1).J0();
                    o1 = ((api.I7.h0) o1).getParameters();
                    i1 = ((api.java.util.List) o1).size();
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o0 = ((api.I7.G) arg1).H0();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 31; continue;
                case 5:
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 31; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.I7.l0.class);
                    o3 = ((api.I7.l0) o3).a();
                    o4 = api.I7.x0.INVARIANT;
                    if (o3 != o4) { block = 9; continue; }
                case 8:
                    block = 6; continue;
                case 9:
                    o1 = ((api.I7.G) arg1).J0();
                    o1 = ((api.I7.h0) o1).getParameters();
                    o3 = "getParameters(...)";
                    api.kotlin.jvm.internal.p.e(o1, o3);
                    o1 = api.n6.q.h1(o0, o1);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 10:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 19; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.m6.n.class);
                    o5 = ((api.m6.n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.I7.l0.class);
                    o4 = ((api.m6.n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.R6.g0.class);
                    o6 = ((api.I7.l0) o5).a();
                    o7 = api.I7.x0.INVARIANT;
                    if (o6 != o7) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    i6 = ((api.I7.l0) o5).b();
                    if (i6 != 0) { block = 16; continue; }
                case 14:
                    o6 = ((api.I7.l0) o5).a();
                    o7 = api.I7.x0.IN_VARIANCE;
                    if (o6 != o7) { block = 16; continue; }
                case 15:
                    o6 = ((api.I7.l0) o5).getType();
                    o6 = ((api.I7.G) o6).M0();
                    block = 17; continue;
                case 16:
                    o6 = o2;
                case 17:
                    o7 = api.J7.i.$allocate();
                    api.kotlin.jvm.internal.p.c(o4);
                    ((api.J7.i) o7).$init(arg2, o6, o5, o4);
                    o5 = api.N7.a.a(o7);
                case 18:
                    ((api.java.util.Collection) o3).add(o5);
                    block = 10; continue;
                case 19:
                    arg2 = api.I7.i0.c;
                    o1 = ((api.I7.G) arg1).J0();
                    arg2 = ((api.I7.i0$a) arg2).b(o1, o3);
                    arg2 = ((api.I7.o0) arg2).c();
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                case 20:
                    if (i2 >= i1) { block = 30; continue; }
                case 21:
                    o4 = ((api.java.util.List) o0).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.I7.l0.class);
                    o5 = ((api.java.util.List) o3).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.I7.l0.class);
                    o6 = ((api.I7.l0) o4).a();
                    o7 = api.I7.x0.INVARIANT;
                    if (o6 == o7) { block = 29; continue; }
                case 22:
                    o6 = ((api.I7.G) arg1).J0();
                    o6 = ((api.I7.h0) o6).getParameters();
                    o6 = ((api.java.util.List) o6).get(i2);
                    o6 = bridge.Runtime.cast(o6, api.R6.g0.class);
                    o6 = ((api.R6.g0) o6).getUpperBounds();
                    o7 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.p.e(o6, o7);
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 23:
                    i8 = ((api.java.util.Iterator) o6).hasNext();
                    if (i8 == 0) { block = 25; continue; }
                case 24:
                    o8 = ((api.java.util.Iterator) o6).next();
                    o8 = bridge.Runtime.cast(o8, api.I7.G.class);
                    o9 = api.J7.f$a.a;
                    o10 = api.I7.x0.INVARIANT;
                    o8 = ((api.I7.q0) arg2).n(o8, o10);
                    o8 = ((api.I7.G) o8).M0();
                    o8 = ((api.J7.f) o9).b(o8);
                    ((api.java.util.Collection) o7).add(o8);
                    block = 23; continue;
                case 25:
                    i6 = ((api.I7.l0) o4).b();
                    if (i6 != 0) { block = 28; continue; }
                case 26:
                    o6 = ((api.I7.l0) o4).a();
                    o8 = api.I7.x0.OUT_VARIANCE;
                    if (o6 != o8) { block = 28; continue; }
                case 27:
                    o6 = api.J7.f$a.a;
                    o4 = ((api.I7.l0) o4).getType();
                    o4 = ((api.I7.G) o4).M0();
                    o4 = ((api.J7.f) o6).b(o4);
                    ((api.java.util.Collection) o7).add(o4);
                case 28:
                    o4 = ((api.I7.l0) o5).getType();
                    o5 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType";
                    api.kotlin.jvm.internal.p.d(o4, o5);
                    o4 = bridge.Runtime.cast(o4, api.J7.i.class);
                    o4 = ((api.J7.i) o4).T0();
                    ((api.J7.j) o4).f(o7);
                case 29:
                    i2 = i2 + 1;
                    block = 20; continue;
                case 30:
                    return o3;
                case 31:
                    return o2;
            }
        }
    }

    /** b(LI7/O;LM7/b;)LI7/O; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "status";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg2 = api.J7.k.a(arg1, arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.J7.k.c(arg1, arg2);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** c(LI7/w0;Ljava/util/List;)LI7/O; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.I7.G) arg1).I0();
        o1 = ((api.I7.G) arg1).J0();
        i3 = ((api.I7.G) arg1).K0();
        i5 = 16;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o2 = arg2;
        arg1 = api.I7.H.j(o0, o1, o2, i3, o4, i5, o6);
        return arg1;
    }
}
