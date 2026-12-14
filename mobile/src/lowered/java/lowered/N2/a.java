package lowered.N2;

/** N2.a */
public final class a {
    /** LL/q; */
    public Object e;
    /** Lm3/N; */
    public Object f;

    /** <init>(LL/q;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "storageImpExManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "export-dialog";
        ((api.M5.b) self).$init(arg2, o0, arg3);
        ((api.N2.a) self).e = arg1;
        ((api.N2.a) self).f = arg3;
        return;
    }

    /** l(LN2/a;LL/d;Ljava/util/List;)Ljava/util/List; */
    public static Object l(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.N2.a) arg1).t(arg2, arg3);
        return arg1;
    }

    /** m(LN2/a;)Lf5/a; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.M5.b) arg1).g();
        return arg1;
    }

    /** n(LN2/a;)LL/q; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.N2.a) arg1).e;
        return arg1;
    }

    /** o(LN2/a;)V */
    public static void o(Object arg1) throws Throwable {
        ((api.N2.a) arg1).u();
        return;
    }

    /** p(LN2/a;)V */
    public static void p(Object arg1) throws Throwable {
        ((api.N2.a) arg1).v();
        return;
    }

    /** q(LN2/a;)V */
    public static void q(Object arg1) throws Throwable {
        ((api.N2.a) arg1).w();
        return;
    }

    /** r(LN2/a;LO2/d$d;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        ((api.N2.a) arg1).x(arg2);
        return;
    }

    /** s(LN2/a;LO2/d$e;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        ((api.N2.a) arg1).y(arg2);
        return;
    }

    /** d()LM5/b$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N2.a) self).k();
        return o0;
    }

    /** k()LO2/e; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.O2.e.$allocate();
        i1 = 0;
        o1 = null;
        o2 = api.O2.f$c.a;
        ((api.O2.e) o0).$init(o1, o2);
        return o0;
    }

    /** t(LL/d;Ljava/util/List;)Ljava/util/List; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L.a.AdBlocking;
                    o1 = api.L.a.Annoyances;
                    o2 = api.L.a.Dns;
                    o3 = api.L.a.Tracking;
                    o0 = new api.L.a[] {(api.L.a) o0, (api.L.a) o1, (api.L.a) o2, (api.L.a) o3};
                    o0 = api.f7.q.p(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg2, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.L.a.class);
                    o2 = api.L.a.Extensions;
                    i3 = 0;
                    o3 = null;
                    if (o4 != o2) { block = 5; continue; }
                case 3:
                    o2 = ((api.L.d) arg1).d();
                    o2 = ((api.U.c) o2).b();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.util.List) o2).size();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o7 = o2;
                    block = 6; continue;
                case 5:
                    o7 = o3;
                case 6:
                    o2 = api.L.a.Firewall;
                    if (o4 != o2) { block = 13; continue; }
                case 7:
                    o2 = ((api.L.d) arg1).g();
                    o3 = ((api.X.a) o2).f();
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    i3 = 1;
                    block = 10; continue;
                case 9:
                    i3 = 0;
                    o3 = null;
                case 10:
                    o2 = ((api.X.a) o2).b();
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    i2 = ((api.java.util.List) o2).size();
                    i3 = i3 + i2;
                case 12:
                    o2 = api.e7.E.a;
                    o2 = api.java.lang.Integer.valueOf(i3);
                    o8 = o2;
                    block = 14; continue;
                case 13:
                    o8 = o3;
                case 14:
                    i9 = ((api.java.util.List) o0).contains(o4);
                    o2 = api.O2.a.$allocate();
                    i5 = 1;
                    i6 = 1;
                    o3 = o2;
                    ((api.O2.a) o3).$init(o4, i5, i6, o7, o8, i9);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 15:
                    return o1;
            }
        }
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.b) self).g();
                    o1 = api.N2.a$a.e;
                    ((api.f5.a) o0).d(o1);
                    o0 = ((api.M5.b) self).f();
                    o0 = ((api.Y4.a) o0).b();
                    o0 = ((api.m3.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.O2.e.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.O2.e) o0).d();
                    i1 = (o1 instanceof api.O2.f$a ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.O2.e) o0).d();
                    o1 = bridge.Runtime.cast(o1, api.O2.f$a.class);
                    o1 = ((api.O2.f$a) o1).d();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.O2.a.class);
                    i4 = ((api.O2.a) o4).d();
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 5; continue;
                case 8:
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o2, i3);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.O2.a.class);
                    o3 = ((api.O2.a) o3).c();
                    ((api.java.util.Collection) o1).add(o3);
                    block = 9; continue;
                case 11:
                    i2 = ((api.java.util.List) o1).isEmpty();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.M5.b) self).g();
                    o2 = api.N2.a$b.$allocate();
                    ((api.N2.a$b) o2).$init(o0);
                    ((api.f5.a) o1).d(o2);
                    return;
                case 13:
                    o0 = ((api.O2.e) o0).c();
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    o2 = ((api.O2.b) o0).a();
                    o2 = ((api.j0.d) o2).a();
                    ((api.java.util.List) o2).clear();
                    ((api.java.util.List) o2).addAll(o1);
                    o1 = ((api.N2.a) self).f;
                    o1 = ((api.m3.N) o1).getBackground();
                    o2 = api.N2.a$c.$allocate();
                    ((api.N2.a$c) o2).$init(self, o0);
                    ((api.m3.P) o1).d(o2);
                    return;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.b) self).f();
                    o0 = ((api.Y4.a) o0).b();
                    o0 = ((api.m3.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.O2.e.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.O2.e) o0).d();
                    i1 = (o1 instanceof api.O2.f$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.O2.e) o0).d();
                    i1 = (o1 instanceof api.O2.f$a ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.O2.e) o0).d();
                    o1 = bridge.Runtime.cast(o1, api.O2.f$a.class);
                    i1 = ((api.O2.f$a) o1).c();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o0 = ((api.O2.e) o0).c();
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.O2.b) o0).b();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.N2.a) self).e;
                    ((api.L.q) o1).e(o0);
                case 10:
                    return;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).g();
        o1 = api.N2.a$d.e;
        ((api.f5.a) o0).d(o1);
        return;
    }

    /** x(LO2/d$d;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).g();
        o1 = api.N2.a$e.$allocate();
        ((api.N2.a$e) o1).$init(self, arg1);
        ((api.f5.a) o0).d(o1);
        return;
    }

    /** y(LO2/d$e;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).g();
        o1 = api.N2.a$f.$allocate();
        ((api.N2.a$f) o1).$init(arg1);
        ((api.f5.a) o0).d(o1);
        return;
    }

    /** z(LO2/d;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "action";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.N2.a$g.$allocate();
        ((api.N2.a$g) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
