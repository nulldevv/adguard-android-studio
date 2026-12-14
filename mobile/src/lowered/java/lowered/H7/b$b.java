package lowered.H7;

/** H7.b$b */
public final class b$b {
    /** LH7/b; */
    public Object d;

    /** <init>(LH7/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.H7.b$b) self).d = arg1;
        arg1 = api.H7.b.M0(arg1);
        ((api.A8.b) self).$init(arg1);
        return;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.b$b) self).d;
        o0 = api.H7.b.L0(o0);
        return o0;
    }

    /** h()Ljava/util/Collection; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H7.b$b) self).d;
                    o0 = ((api.H7.b) o0).R0();
                    o1 = api.H7.f$a.e;
                    i2 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.H7.b.J0();
                    o0 = api.f7.q.e(o0);
                    block = 8; continue;
                case 2:
                    o2 = api.H7.f$b.e;
                    i2 = api.kotlin.jvm.internal.p.b(o0, o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.H7.b.K0();
                    o2 = api.i8.b.$allocate();
                    o3 = api.G7.k.y;
                    o4 = ((api.H7.b$b) self).d;
                    i4 = ((api.H7.b) o4).N0();
                    o1 = ((api.H7.f) o1).c(i4);
                    ((api.i8.b) o2).$init(o3, o1);
                    o0 = new api.i8.b[] {(api.i8.b) o0, (api.i8.b) o2};
                    o0 = api.f7.q.p(o0);
                    block = 8; continue;
                case 4:
                    o1 = api.H7.f$d.e;
                    i2 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.H7.b.J0();
                    o0 = api.f7.q.e(o0);
                    block = 8; continue;
                case 6:
                    o2 = api.H7.f$c.e;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o2);
                    if (i0 == 0) { block = 17; continue; }
                case 7:
                    o0 = api.H7.b.K0();
                    o2 = api.i8.b.$allocate();
                    o3 = api.G7.k.q;
                    o4 = ((api.H7.b$b) self).d;
                    i4 = ((api.H7.b) o4).N0();
                    o1 = ((api.H7.f) o1).c(i4);
                    ((api.i8.b) o2).$init(o3, o1);
                    o0 = new api.i8.b[] {(api.i8.b) o0, (api.i8.b) o2};
                    o0 = api.f7.q.p(o0);
                case 8:
                    o1 = ((api.H7.b$b) self).d;
                    o1 = api.H7.b.I0(o1);
                    o1 = ((api.J7.L) o1).b();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 16; continue; }
                case 10:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.i8.b.class);
                    o5 = api.J7.x.a(o1, o4);
                    if (o5 == null) { block = 15; continue; }
                case 11:
                    o4 = ((api.H7.b$b) self).getParameters();
                    o6 = ((api.J7.h) o5).h();
                    o6 = ((api.A8.h0) o6).getParameters();
                    i6 = ((api.java.util.List) o6).size();
                    o4 = api.f7.q.V0(o4, i6);
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o4, i3);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 12:
                    i7 = ((api.java.util.Iterator) o4).hasNext();
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    o7 = ((api.java.util.Iterator) o4).next();
                    o7 = bridge.Runtime.cast(o7, api.J7.g0.class);
                    o8 = api.A8.n0.$allocate();
                    o7 = ((api.J7.h) o7).r();
                    ((api.A8.n0) o8).$init(o7);
                    ((api.java.util.Collection) o6).add(o8);
                    block = 12; continue;
                case 14:
                    o4 = api.A8.d0.i;
                    o4 = ((api.A8.d0$a) o4).i();
                    o4 = api.A8.H.g(o4, o5, o6);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 9; continue;
                case 15:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Built-in class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o4);
                    o2 = " not found";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 16:
                    o0 = api.f7.q.Z0(o2);
                    return o0;
                case 17:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    api.L8.a.b(o1, i0, o1);
                    throw (Throwable) o1;
            }
        }
    }

    /** l()LJ7/e0; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.J7.e0$a.a;
        return o0;
    }

    /** r()LJ7/h; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.b$b) self).x();
        return o0;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.b$b) self).x();
        o0 = ((api.H7.b) o0).$toString();
        return o0;
    }

    /** w()LJ7/e; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.b$b) self).x();
        return o0;
    }

    /** x()LH7/b; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.b$b) self).d;
        return o0;
    }
}
