package lowered.I3;

/** I3.k */
public final class k {
    /** Lp2/e; */
    public Object c;
    /** Lt4/t; */
    public Object d;
    /** Lp2/O; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object f;
    /** LB6/a; */
    public Object g;
    /** LB3/t; */
    public Object h;
    /** LF3/c; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;
    /** Lz3/k; */
    public Object k;
    /** Lz3/j; */
    public Object l;

    /** <init>(Lp2/e;Lt4/t;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = ((api.p2.M) arg3).getBackground();
        o1 = api.I3.k$a.$allocate();
        ((api.I3.k$a) o1).$init(arg3);
        ((api.I3.k) self).$init(arg1, arg2, o0, o1);
        return;
    }

    /** <init>(Lp2/e;Lt4/t;Lp2/O;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I3.a) self).$init();
        ((api.I3.k) self).c = arg1;
        ((api.I3.k) self).d = arg2;
        ((api.I3.k) self).e = arg3;
        ((api.I3.k) self).f = arg4;
        arg1 = api.B3.t.$allocate();
        ((api.B3.t) arg1).$init();
        ((api.I3.k) self).h = arg1;
        return;
    }

    /** B(Landroid/view/ViewGroup;LI3/k;Lz3/n;I)V */
    public static void B(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i8 = 0;
        long l1 = 0L;
        o0 = "$rootView";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "$dialog";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.d4.a.a;
        l1 = 200L;
        o0 = ((api.d4.a) o0).q(arg1, l1);
        o1 = api.I3.k$d.$allocate();
        o3 = o1;
        o4 = arg2;
        o5 = o0;
        o6 = arg1;
        o7 = arg3;
        i8 = arg4;
        ((api.I3.k$d) o3).$init(o4, o5, o6, o7, i8);
        ((api.android.animation.Animator) o0).addListener(o1);
        ((api.android.animation.Animator) o0).start();
        return;
    }

    /** l(Landroid/view/ViewGroup;LI3/k;Lz3/n;I)V */
    public static void l(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        api.I3.k.B(arg1, arg2, arg3, arg4);
        return;
    }

    /** m(LI3/k;LE3/a;Landroid/content/Context;)LC3/a; */
    public static Object m(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.I3.k) arg1).y(arg2, arg3);
        return arg1;
    }

    /** n(LI3/k;)Lp2/e; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.I3.k) arg1).c;
        return arg1;
    }

    /** o(LI3/k;)LB6/a; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.I3.k) arg1).g;
        return arg1;
    }

    /** p(LI3/k;)Ljava/util/List; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.I3.k) arg1).j;
        return arg1;
    }

    /** q(LI3/k;)LB3/t; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.I3.k) arg1).h;
        return arg1;
    }

    /** r(LI3/k;)Lt4/t; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.I3.k) arg1).d;
        return arg1;
    }

    /** s(LI3/k;LC3/a;Landroid/view/ViewGroup;Lz3/n;)V */
    public static void s(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I3.k) arg1).D(arg2, arg3, arg4);
        return;
    }

    /** t(LI3/k;Ljava/util/List;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        ((api.I3.k) arg1).j = arg2;
        return;
    }

    /** u(LI3/k;Lz3/j;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        ((api.I3.k) arg1).l = arg2;
        return;
    }

    /** v(LI3/k;Lz3/k;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.I3.k) arg1).k = arg2;
        return;
    }

    /** w(LI3/k;LF3/c;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        ((api.I3.k) arg1).i = arg2;
        return;
    }

    /** A(Landroid/view/ViewGroup;Lz3/n;I)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "rootView";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.I3.j.$allocate();
        ((api.I3.j) o0).$init(arg1, self, arg2, arg3);
        ((api.android.view.View) arg1).post(o0);
        return;
    }

    /** C(Landroid/view/ViewGroup;Lz3/n;LB6/a;)V */
    public static void C(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rootView";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "dismissImmediately";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = ((api.I3.k) self).h;
                    ((api.B3.t) o0).h(arg1, arg3);
                    arg3 = ((api.I3.k) self).i;
                    i0 = 0;
                    o0 = null;
                    ((api.I3.k) self).i = o0;
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.view.View) arg1).getContext();
                    o0 = api.android.view.LayoutInflater.from(o0);
                    i1 = api.l2.f.m;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, arg1, i2);
                    i1 = ((api.F3.c) arg3).b();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = api.l2.e.Q;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    i2 = 4;
                    ((api.android.view.View) o1).setVisibility(i2);
                case 3:
                    ((api.android.view.ViewGroup) arg1).addView(o0);
                    o0 = ((api.I3.k) self).f;
                    o1 = api.I3.k$e.$allocate();
                    ((api.I3.k$e) o1).$init(arg3, arg1, self, arg2);
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    block = 19; continue;
                case 4:
                    arg3 = ((api.I3.k) self).k;
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg3 = "navigationBackStack";
                    api.kotlin.jvm.internal.p.w(arg3);
                    arg3 = o0;
                case 6:
                    ((api.z3.k) arg3).b();
                    arg3 = ((api.I3.k) self).j;
                    if (arg3 != null) { block = 8; continue; }
                case 7:
                    arg3 = "inflaters";
                    api.kotlin.jvm.internal.p.w(arg3);
                    arg3 = o0;
                case 8:
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                    i1 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    block = 16; continue;
                case 10:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    i1 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.C3.a.class);
                    i1 = ((api.C3.a) o1).b();
                case 13:
                    o2 = ((api.java.util.Iterator) arg3).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.C3.a.class);
                    i3 = ((api.C3.a) o3).b();
                    if (i1 <= i3) { block = 15; continue; }
                case 14:
                    o0 = o2;
                    i1 = i3;
                case 15:
                    i2 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i2 != 0) { block = 13; continue; }
                case 16:
                    o0 = bridge.Runtime.cast(o0, api.C3.a.class);
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.I3.k) self).D(o0, arg1, arg2);
                    block = 19; continue;
                case 18:
                    ((api.z3.c) arg2).dismiss();
                case 19:
                    return;
            }
        }
    }

    /** D(LC3/a;Landroid/view/ViewGroup;Lz3/n;)V */
    public static void D(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I3.k) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "navigationBackStack";
                    api.kotlin.jvm.internal.p.w(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    i1 = ((api.C3.a) arg1).b();
                    ((api.z3.k) o0).c(i1);
                    o0 = ((api.I3.k) self).h;
                    i0 = ((api.B3.t) o0).b(arg2);
                    ((api.C3.a) arg1).e(arg2, arg3, i0);
                    arg1 = ((api.I3.k) self).h;
                    ((api.B3.t) arg1).k(arg2);
                    return;
            }
        }
    }

    /** E(JLE3/b;Landroid/content/Context;)V */
    public static void E(Object self, long arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i12 = 0, i13 = 0, i14 = 0, i17 = 0, i18 = 0;
        long l4 = 0L, l8 = 0L;
        o6 = self;
        o0 = "acts";
        o1 = arg2;
        api.kotlin.jvm.internal.p.f(o1, o0);
        o0 = "context";
        o3 = arg3;
        api.kotlin.jvm.internal.p.f(o3, o0);
        o7 = ((api.I3.k) o6).c;
        o0 = api.I3.h.class;
        o0 = api.kotlin.jvm.internal.G.b(o0);
        o10 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
        o0 = ((api.I3.a) self).a();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o4 = "Start the \'";
        ((api.java.lang.StringBuilder) o2).append(o4);
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = "\' scene dialog set up";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o11 = ((api.java.lang.StringBuilder) o2).$toString();
        o15 = ((api.I3.k) o6).e;
        o16 = api.I3.k$f.$allocate();
        o0 = o16;
        o2 = self;
        l4 = arg1;
        ((api.I3.k$f) o0).$init(o1, o2, o3, l4);
        i17 = 112;
        i18 = 0;
        o18 = null;
        l8 = 100L;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        o0 = o15;
        o15 = o16;
        o16 = o0;
        api.p2.g.d(o7, l8, o10, o11, i12, i13, o14, o15, o16, i17, o18);
        return;
    }

    /** F(LB6/a;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "dismiss";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.I3.k) self).g = arg1;
        o0 = ((api.I3.k) self).h;
        ((api.B3.t) o0).j(arg1);
        return;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.k) self).h;
        i0 = ((api.B3.t) o0).a();
        return i0;
    }

    /** d()Lz3/c$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.k) self).h;
        ((api.B3.t) o0).c();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** e()Lz3/c$c; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.k) self).h;
        ((api.B3.t) o0).e();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** f()Lz3/c$d; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.k) self).h;
        ((api.B3.t) o0).f();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** g()Lz3/c$e; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.k) self).h;
        ((api.B3.t) o0).g();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.k) self).h;
        i0 = ((api.B3.t) o0).i();
        return i0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I3.k) self).j;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.I3.k) self).k;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** x(Landroid/view/ViewGroup;Lz3/n;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rootView";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.I3.k) self).l;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "navigationBackPolicy";
                    api.kotlin.jvm.internal.p.w(o0);
                    o0 = o1;
                case 2:
                    o2 = api.I3.k$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                    i2 = 2;
                    if (i0 == i2) { block = 10; continue; }
                case 3:
                    i2 = 3;
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    o0 = ((api.I3.k) self).k;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = "navigationBackStack";
                    api.kotlin.jvm.internal.p.w(o0);
                    block = 8; continue;
                case 7:
                    o1 = o0;
                case 8:
                    o0 = ((api.z3.k) o1).a();
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    ((api.I3.k) self).A(arg1, arg2, i0);
                    block = 12; continue;
                case 10:
                    arg1 = ((api.I3.k) self).g;
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    ((api.B6.a) arg1).invoke();
                case 12:
                    return;
            }
        }
    }

    /** y(LE3/a;Landroid/content/Context;)LC3/a; */
    public static Object y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E3.a) arg1).b();
                    o1 = api.I3.k$b.b;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    iA2 = 2;
                    if (i0 != iA2) { block = 3; continue; }
                case 2:
                    arg2 = api.C3.b.$allocate();
                    iA1 = ((api.E3.a) arg1).a();
                    ((api.C3.b) arg2).$init(iA1);
                    block = 5; continue;
                case 3:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    o0 = api.C3.c.$allocate();
                    iA1 = ((api.E3.a) arg1).a();
                    ((api.C3.c) o0).$init(iA1, arg2);
                    arg2 = o0;
                case 5:
                    return arg2;
            }
        }
    }

    /** z()Lz3/c$b; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.k) self).h;
        ((api.B3.t) o0).d();
        i0 = 0;
        o0 = null;
        return o0;
    }
}
