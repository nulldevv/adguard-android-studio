package lowered.I2;

/** I2.j */
public final class j {
    /** Lj/a; */
    public Object a;
    /** LK0/a; */
    public Object b;
    /** Lh/d; */
    public Object c;
    /** Lp0/a; */
    public Object d;
    /** Ly/c; */
    public Object e;
    /** Lg5/l; */
    public Object f;
    /** Lm3/L; */
    public Object g;
    /** Ljava/util/HashMap; */
    public Object h;
    /** LC5/b; */
    public Object i;

    /** <init>(Lj/a;LK0/a;Lh/d;Lp0/a;Ly/c;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "applySettingsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.j) self).a = arg1;
        ((api.I2.j) self).b = arg2;
        ((api.I2.j) self).c = arg3;
        ((api.I2.j) self).d = arg4;
        ((api.I2.j) self).e = arg5;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.j) self).f = arg1;
        arg1 = "apply-settings-vm";
        arg1 = ((api.m3.N) arg6).b(arg1);
        ((api.I2.j) self).g = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.I2.j) self).h = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.j) self).i = arg1;
        return;
    }

    /** a(LI2/j;Lj/b;LC5/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.I2.j) arg1).h(arg2, arg3);
        return;
    }

    /** b(LI2/j;)Lj/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.j) arg1).a;
        return arg1;
    }

    /** c(LI2/j;)Ljava/util/HashMap; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.j) arg1).h;
        return arg1;
    }

    /** d(LI2/j;)LC5/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.j) arg1).i;
        return arg1;
    }

    /** e(LI2/j;)Ly/c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.j) arg1).e;
        return arg1;
    }

    /** f(LI2/j;LI2/j$f;Lj/b;Ly/c;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I2.j) arg1).m(arg2, arg3, arg4);
        return;
    }

    /** o(LI2/j;Ljava/lang/String;ILjava/lang/Object;)V */
    public static void o(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.I2.j) arg1).n(arg2);
                    return;
            }
        }
    }

    /** g(Lj/b;LC5/b;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dataToApply";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.j) self).g;
        o1 = api.I2.j$h.$allocate();
        ((api.I2.j$h) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h(Lj/b;LC5/b;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.I2.j) self).r(arg1, arg2);
                    ((api.I2.j) self).i(arg1);
                    arg2 = ((api.I2.j) self).a;
                    ((api.j.a) arg2).a(arg1);
                    arg1 = ((api.j.b) arg1).d();
                    arg1 = ((api.K0.c) arg1).a();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.I2.j) self).f;
                    arg2 = api.I2.j$e.a;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(arg2);
                    return;
                case 2:
                    arg1 = ((api.I2.j) self).b;
                    iA2 = 3;
                    i0 = 0;
                    o0 = null;
                    arg1 = api.K0.a$b.a(arg1, o0, o0, iA2, o0);
                    iA2 = (arg1 instanceof api.N0.k$d ? 1 : 0);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    block = 21; continue;
                case 4:
                    iA2 = (arg1 instanceof api.N0.k$f ? 1 : 0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    block = 21; continue;
                case 6:
                    iA2 = (arg1 instanceof api.N0.k$i ? 1 : 0);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    block = 21; continue;
                case 8:
                    iA2 = (arg1 instanceof api.N0.k$k ? 1 : 0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    block = 21; continue;
                case 10:
                    iA2 = (arg1 instanceof api.N0.k$t ? 1 : 0);
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    block = 21; continue;
                case 12:
                    iA2 = (arg1 instanceof api.N0.k$j ? 1 : 0);
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    block = 21; continue;
                case 14:
                    iA2 = (arg1 instanceof api.N0.k$b ? 1 : 0);
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    block = 21; continue;
                case 16:
                    iA2 = (arg1 instanceof api.N0.k$c ? 1 : 0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    iA2 = (arg1 instanceof api.N0.k$a ? 1 : 0);
                    if (iA2 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    iA2 = (arg1 instanceof api.N0.k$s ? 1 : 0);
                    if (iA2 == 0) { block = 22; continue; }
                case 21:
                    arg1 = ((api.I2.j) self).f;
                    arg2 = api.I2.j$d.a;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(arg2);
                    block = 30; continue;
                case 22:
                    iA2 = (arg1 instanceof api.N0.k$e ? 1 : 0);
                    if (iA2 == 0) { block = 24; continue; }
                case 23:
                    block = 29; continue;
                case 24:
                    iA2 = (arg1 instanceof api.N0.k$n ? 1 : 0);
                    if (iA2 == 0) { block = 26; continue; }
                case 25:
                    block = 29; continue;
                case 26:
                    iA2 = (arg1 instanceof api.N0.k$p ? 1 : 0);
                    if (iA2 == 0) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    iA1 = (arg1 instanceof api.N0.k$o ? 1 : 0);
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    arg1 = ((api.I2.j) self).f;
                    arg2 = api.I2.j$e.a;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(arg2);
                case 30:
                    return;
            }
        }
    }

    /** i(Lj/b;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.j) self).h;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 50; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.I2.j$c.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o1).booleanValue();
                    i4 = (o2 instanceof api.I2.j$c$i ? 1 : 0);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    if (i3 != 0) { block = 1; continue; }
                case 4:
                    o1 = ((api.j.b) arg1).d();
                    ((api.K0.c) o1).b(o5);
                    block = 1; continue;
                case 5:
                    i4 = (o2 instanceof api.I2.j$c$e ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    if (i3 != 0) { block = 1; continue; }
                case 7:
                    o1 = ((api.j.b) arg1).c();
                    ((api.D.g) o1).s(o5);
                    block = 1; continue;
                case 8:
                    i4 = (o2 instanceof api.I2.j$c$d ? 1 : 0);
                    if (i4 == 0) { block = 11; continue; }
                case 9:
                    if (i3 != 0) { block = 1; continue; }
                case 10:
                    o1 = ((api.j.b) arg1).c();
                    ((api.D.g) o1).o(o5);
                    block = 1; continue;
                case 11:
                    i4 = (o2 instanceof api.I2.j$c$r ? 1 : 0);
                    if (i4 == 0) { block = 14; continue; }
                case 12:
                    if (i3 != 0) { block = 1; continue; }
                case 13:
                    o1 = ((api.j.b) arg1).c();
                    ((api.D.g) o1).v(o5);
                    block = 1; continue;
                case 14:
                    i4 = (o2 instanceof api.I2.j$c$g ? 1 : 0);
                    if (i4 == 0) { block = 17; continue; }
                case 15:
                    if (i3 != 0) { block = 1; continue; }
                case 16:
                    o1 = ((api.j.b) arg1).b();
                    ((api.y.f) o1).f(o5);
                    block = 1; continue;
                case 17:
                    i4 = (o2 instanceof api.I2.j$c$h ? 1 : 0);
                    if (i4 == 0) { block = 20; continue; }
                case 18:
                    if (i3 != 0) { block = 1; continue; }
                case 19:
                    o1 = ((api.j.b) arg1).b();
                    ((api.y.f) o1).j(o5);
                    block = 1; continue;
                case 20:
                    i4 = (o2 instanceof api.I2.j$c$b ? 1 : 0);
                    if (i4 == 0) { block = 23; continue; }
                case 21:
                    if (i3 != 0) { block = 1; continue; }
                case 22:
                    o1 = ((api.j.b) arg1).c();
                    ((api.D.g) o1).m(o5);
                    block = 1; continue;
                case 23:
                    i4 = (o2 instanceof api.I2.j$c$a ? 1 : 0);
                    if (i4 == 0) { block = 26; continue; }
                case 24:
                    if (i3 != 0) { block = 1; continue; }
                case 25:
                    o1 = ((api.j.b) arg1).c();
                    ((api.D.g) o1).l(o5);
                    block = 1; continue;
                case 26:
                    i4 = (o2 instanceof api.I2.j$c$o ? 1 : 0);
                    if (i4 == 0) { block = 29; continue; }
                case 27:
                    if (i3 != 0) { block = 1; continue; }
                case 28:
                    o1 = ((api.j.b) arg1).b();
                    ((api.y.f) o1).g(o5);
                    block = 1; continue;
                case 29:
                    i4 = (o2 instanceof api.I2.j$c$k ? 1 : 0);
                    if (i4 == 0) { block = 31; continue; }
                case 30:
                    o2 = ((api.j.b) arg1).c();
                    ((api.D.g) o2).q(o1);
                    block = 1; continue;
                case 31:
                    i4 = (o2 instanceof api.I2.j$c$j ? 1 : 0);
                    if (i4 == 0) { block = 33; continue; }
                case 32:
                    o2 = ((api.j.b) arg1).c();
                    ((api.D.g) o2).p(o1);
                    block = 1; continue;
                case 33:
                    i4 = (o2 instanceof api.I2.j$c$n ? 1 : 0);
                    if (i4 == 0) { block = 35; continue; }
                case 34:
                    o2 = ((api.j.b) arg1).c();
                    ((api.D.g) o2).r(o1);
                    block = 1; continue;
                case 35:
                    i4 = (o2 instanceof api.I2.j$c$l ? 1 : 0);
                    if (i4 == 0) { block = 37; continue; }
                case 36:
                    o2 = ((api.j.b) arg1).b();
                    ((api.y.f) o2).h(o1);
                    block = 1; continue;
                case 37:
                    i4 = (o2 instanceof api.I2.j$c$m ? 1 : 0);
                    if (i4 == 0) { block = 39; continue; }
                case 38:
                    o2 = ((api.j.b) arg1).b();
                    ((api.y.f) o2).i(o1);
                    block = 1; continue;
                case 39:
                    i4 = (o2 instanceof api.I2.j$c$q ? 1 : 0);
                    if (i4 == 0) { block = 44; continue; }
                case 40:
                    o1 = ((api.j.b) arg1).c();
                    if (i3 != 0) { block = 42; continue; }
                case 41:
                    o2 = api.C5.b.$allocate();
                    ((api.C5.b) o2).$init(o5);
                    block = 43; continue;
                case 42:
                    o3 = api.C5.b.$allocate();
                    o2 = bridge.Runtime.cast(o2, api.I2.j$c$q.class);
                    o2 = ((api.I2.j$c$q) o2).b();
                    ((api.C5.b) o3).$init(o2);
                    o2 = o3;
                case 43:
                    ((api.D.g) o1).u(o2);
                    block = 1; continue;
                case 44:
                    i3 = (o2 instanceof api.I2.j$c$c ? 1 : 0);
                    if (i3 == 0) { block = 46; continue; }
                case 45:
                    o2 = ((api.j.b) arg1).c();
                    ((api.D.g) o2).n(o1);
                    block = 1; continue;
                case 46:
                    i3 = (o2 instanceof api.I2.j$c$f ? 1 : 0);
                    if (i3 == 0) { block = 48; continue; }
                case 47:
                    o2 = ((api.j.b) arg1).a();
                    ((api.x.c) o2).i(o1);
                    block = 1; continue;
                case 48:
                    i2 = (o2 instanceof api.I2.j$c$p ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 49:
                    o2 = ((api.j.b) arg1).a();
                    ((api.x.c) o2).j(o1);
                    block = 1; continue;
                case 50:
                    return;
            }
        }
    }

    /** j(Ljava/util/List;)Ljava/util/List; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.j) self).c;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.d) o0).a(i1);
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h.d$d.class);
                    o3 = ((api.h.d$d) o1).b();
                    o1 = ((api.h.d$d) o1).a();
                    o1 = api.e7.t.a(o3, o1);
                    o3 = ((api.e7.n) o1).c();
                    o1 = ((api.e7.n) o1).d();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = ((api.java.util.Map) o2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 4; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** k(Ljava/util/Collection;)Ljava/util/List; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.d.class);
                    o2 = ((api.I2.j) self).d;
                    i3 = ((api.p1.d) o1).b();
                    o2 = ((api.p0.a) o2).P0(i3);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o2 = ((api.q1.a) o2).b();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = ((api.p1.d) o1).a();
                    o2 = ((api.p1.a) o1).h();
                case 6:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** l()Lg5/l; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.j) self).f;
        return o0;
    }

    /** m(LI2/j$f;Lj/b;Ly/c;)V */
    public static void m(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j.b) arg2).d();
                    o0 = ((api.K0.c) o0).a();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = api.I2.j$c$i.$allocate();
                    ((api.I2.j$c$i) o2).$init(o0);
                    o0 = ((api.I2.j) self).h;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    ((api.I2.j$f) arg1).C(o2);
                    o0 = ((api.j.b) arg2).c();
                    o0 = ((api.D.g) o0).h();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = api.I2.j$c$e.$allocate();
                    o3 = ((api.java.util.Map) o0).keySet();
                    o3 = ((api.I2.j) self).k(o3);
                    ((api.I2.j$c$e) o2).$init(o0, o3);
                    o0 = ((api.I2.j) self).h;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    ((api.I2.j$f) arg1).x(o2);
                    o0 = ((api.j.b) arg2).c();
                    o0 = ((api.D.g) o0).f();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.j$c$k.$allocate();
                    ((api.I2.j$c$k) o2).$init(i0);
                    o0 = ((api.I2.j) self).h;
                    o3 = ((api.I2.j$c) o2).a();
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    ((api.I2.j$f) arg1).E(o2);
                    o0 = ((api.j.b) arg2).c();
                    o0 = ((api.D.g) o0).d();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o2 = api.I2.j$c$d.$allocate();
                    ((api.I2.j$c$d) o2).$init(o0);
                    o0 = ((api.I2.j) self).h;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 12; continue;
                case 11:
                    o2 = o1;
                case 12:
                    ((api.I2.j$f) arg1).w(o2);
                    o0 = ((api.j.b) arg2).c();
                    o0 = ((api.D.g) o0).e();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.j$c$j.$allocate();
                    ((api.I2.j$c$j) o2).$init(i0);
                    o0 = ((api.I2.j) self).h;
                    o3 = ((api.I2.j$c) o2).a();
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 15; continue;
                case 14:
                    o2 = o1;
                case 15:
                    ((api.I2.j$f) arg1).D(o2);
                    o0 = ((api.j.b) arg2).c();
                    o0 = ((api.D.g) o0).k();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o2 = api.I2.j$c$r.$allocate();
                    ((api.I2.j$c$r) o2).$init(o0);
                    o0 = ((api.I2.j) self).h;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 18; continue;
                case 17:
                    o2 = o1;
                case 18:
                    ((api.I2.j$f) arg1).K(o2);
                    o0 = ((api.j.b) arg2).c();
                    o0 = ((api.D.g) o0).g();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.j$c$n.$allocate();
                    ((api.I2.j$c$n) o2).$init(i0);
                    o0 = ((api.I2.j) self).h;
                    o3 = ((api.I2.j$c) o2).a();
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 21; continue;
                case 20:
                    o2 = o1;
                case 21:
                    ((api.I2.j$f) arg1).H(o2);
                    o0 = ((api.j.b) arg2).c();
                    o0 = ((api.D.g) o0).j();
                    if (o0 == null) { block = 26; continue; }
                case 22:
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.StealthModeLevel.class);
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o2 = api.I2.j$c$q.$allocate();
                    ((api.I2.j$c$q) o2).$init(o0);
                    block = 25; continue;
                case 24:
                    o2 = api.I2.j$c$q.$allocate();
                    ((api.I2.j$c$q) o2).$init(o1);
                case 25:
                    o0 = ((api.I2.j) self).h;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 27; continue;
                case 26:
                    o2 = o1;
                case 27:
                    ((api.I2.j$f) arg1).J(o2);
                    o0 = ((api.j.b) arg2).b();
                    o0 = ((api.y.f) o0).b();
                    if (o0 == null) { block = 35; continue; }
                case 28:
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I3.b.class);
                    if (o0 == null) { block = 32; continue; }
                case 29:
                    arg3 = ((api.y.c) arg3).P9(o0);
                    if (arg3 == null) { block = 31; continue; }
                case 30:
                    o2 = api.I2.j$c$o.$allocate();
                    ((api.I2.j$c$o) o2).$init(o0, arg3);
                    block = 33; continue;
                case 31:
                    o2 = o1;
                    block = 33; continue;
                case 32:
                    o2 = api.I2.j$c$o.$allocate();
                    ((api.I2.j$c$o) o2).$init(o1, o1);
                case 33:
                    if (o2 == null) { block = 35; continue; }
                case 34:
                    arg3 = ((api.I2.j) self).h;
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg3).put(o2, o0);
                    block = 36; continue;
                case 35:
                    o2 = o1;
                case 36:
                    ((api.I2.j$f) arg1).A(o2);
                    arg3 = ((api.j.b) arg2).b();
                    arg3 = ((api.y.f) arg3).a();
                    if (arg3 == null) { block = 38; continue; }
                case 37:
                    o0 = api.I2.j$c$g.$allocate();
                    ((api.I2.j$c$g) o0).$init(arg3);
                    arg3 = ((api.I2.j) self).h;
                    o2 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 39; continue;
                case 38:
                    o0 = o1;
                case 39:
                    ((api.I2.j$f) arg1).z(o0);
                    arg3 = ((api.j.b) arg2).b();
                    arg3 = ((api.y.f) arg3).c();
                    if (arg3 == null) { block = 41; continue; }
                case 40:
                    iA3 = ((api.java.lang.Boolean) arg3).booleanValue();
                    o0 = api.I2.j$c$l.$allocate();
                    ((api.I2.j$c$l) o0).$init(iA3);
                    arg3 = ((api.I2.j) self).h;
                    o2 = ((api.I2.j$c) o0).a();
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 42; continue;
                case 41:
                    o0 = o1;
                case 42:
                    ((api.I2.j$f) arg1).F(o0);
                    arg3 = ((api.j.b) arg2).b();
                    arg3 = ((api.y.f) arg3).e();
                    if (arg3 == null) { block = 44; continue; }
                case 43:
                    o0 = api.I2.j$c$h.$allocate();
                    ((api.I2.j$c$h) o0).$init(arg3);
                    arg3 = ((api.I2.j) self).h;
                    o2 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 45; continue;
                case 44:
                    o0 = o1;
                case 45:
                    ((api.I2.j$f) arg1).B(o0);
                    arg3 = ((api.j.b) arg2).b();
                    arg3 = ((api.y.f) arg3).d();
                    if (arg3 == null) { block = 47; continue; }
                case 46:
                    iA3 = ((api.java.lang.Boolean) arg3).booleanValue();
                    o0 = api.I2.j$c$m.$allocate();
                    ((api.I2.j$c$m) o0).$init(iA3);
                    arg3 = ((api.I2.j) self).h;
                    o2 = ((api.I2.j$c) o0).a();
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 48; continue;
                case 47:
                    o0 = o1;
                case 48:
                    ((api.I2.j$f) arg1).G(o0);
                    arg3 = ((api.j.b) arg2).c();
                    arg3 = ((api.D.g) arg3).b();
                    if (arg3 == null) { block = 50; continue; }
                case 49:
                    o0 = api.I2.j$c$b.$allocate();
                    o2 = ((api.I2.j) self).j(arg3);
                    ((api.I2.j$c$b) o0).$init(arg3, o2);
                    arg3 = ((api.I2.j) self).h;
                    o2 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 51; continue;
                case 50:
                    o0 = o1;
                case 51:
                    ((api.I2.j$f) arg1).u(o0);
                    arg3 = ((api.j.b) arg2).c();
                    arg3 = ((api.D.g) arg3).a();
                    if (arg3 == null) { block = 53; continue; }
                case 52:
                    o0 = api.I2.j$c$a.$allocate();
                    ((api.I2.j$c$a) o0).$init(arg3);
                    arg3 = ((api.I2.j) self).h;
                    o2 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 54; continue;
                case 53:
                    o0 = o1;
                case 54:
                    ((api.I2.j$f) arg1).t(o0);
                    arg3 = ((api.j.b) arg2).c();
                    arg3 = ((api.D.g) arg3).c();
                    if (arg3 == null) { block = 56; continue; }
                case 55:
                    iA3 = ((api.java.lang.Boolean) arg3).booleanValue();
                    o0 = api.I2.j$c$c.$allocate();
                    ((api.I2.j$c$c) o0).$init(iA3);
                    arg3 = ((api.I2.j) self).h;
                    o2 = ((api.I2.j$c) o0).a();
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 57; continue;
                case 56:
                    o0 = o1;
                case 57:
                    ((api.I2.j$f) arg1).v(o0);
                    arg3 = ((api.j.b) arg2).a();
                    arg3 = ((api.x.c) arg3).d();
                    if (arg3 == null) { block = 59; continue; }
                case 58:
                    iA3 = ((api.java.lang.Boolean) arg3).booleanValue();
                    o0 = api.I2.j$c$f.$allocate();
                    ((api.I2.j$c$f) o0).$init(iA3);
                    arg3 = ((api.I2.j) self).h;
                    o2 = ((api.I2.j$c) o0).a();
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 60; continue;
                case 59:
                    o0 = o1;
                case 60:
                    ((api.I2.j$f) arg1).y(o0);
                    arg2 = ((api.j.b) arg2).a();
                    arg2 = ((api.x.c) arg2).e();
                    if (arg2 == null) { block = 62; continue; }
                case 61:
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    o1 = api.I2.j$c$p.$allocate();
                    ((api.I2.j$c$p) o1).$init(iA2);
                    arg2 = ((api.I2.j) self).h;
                    arg3 = ((api.I2.j$c) o1).a();
                    ((api.java.util.Map) arg2).put(o1, arg3);
                case 62:
                    ((api.I2.j$f) arg1).I(o1);
                    return;
            }
        }
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.j) self).g;
        o1 = api.I2.j$i.$allocate();
        ((api.I2.j$i) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p(LI2/j$c;)Z */
    public static int p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "setting";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.j) self).g;
        o1 = api.I2.j$j.$allocate();
        ((api.I2.j$j) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** q(LI2/j$c;Z)V */
    public static void q(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "setting";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        oA2 = api.java.lang.Boolean.valueOf(arg2);
        o0 = ((api.I2.j) self).h;
        ((api.java.util.Map) o0).put(arg1, oA2);
        return;
    }

    /** r(Lj/b;LC5/b;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.C5.b) arg2).a();
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.android.management.filtering.StealthModeLevel.class);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.I2.j$g.a;
                    i1 = ((api.java.lang.Enum) arg2).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = -1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    arg1 = ((api.j.b) arg1).c();
                    o0 = api.java.lang.Boolean.FALSE;
                    ((api.D.g) arg1).t(o0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.j.b) arg1).c();
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.D.g) arg1).t(o0);
                case 7:
                    arg1 = ((api.I2.j) self).h;
                    o0 = api.I2.j$k.e;
                    arg1 = api.x3.o.a(arg1, o0);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Map$Entry) arg1).getKey();
                    o1 = "null cannot be cast to non-null type com.adguard.android.ui.viewmodel.ApplySettingsViewModel.Setting.TrackingProtectionLevel";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.I2.j$c$q.class);
                    ((api.I2.j$c$q) o0).c(arg2);
                    arg2 = ((api.I2.j) self).h;
                    arg1 = ((api.java.util.Map$Entry) arg1).getKey();
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg2).put(arg1, o0);
                case 9:
                    return;
            }
        }
    }
}
