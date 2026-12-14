package lowered.I4;

/** I4.g */
public final class g {
    /** Lm3/e; */
    public Object c;
    /** Lm3/P; */
    public Object d;
    /** LA4/u; */
    public Object e;
    /** Lt7/a; */
    public Object f;

    /** <init>(Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = ((api.m3.N) arg2).getBackground();
        ((api.I4.g) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lm3/e;Lm3/P;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.I4.a) self).$init();
        ((api.I4.g) self).c = arg1;
        ((api.I4.g) self).d = arg2;
        return;
    }

    /** l(LI4/g;)Lm3/e; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.I4.g) arg1).c;
        return arg1;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I4.g) self).n();
        i0 = ((api.A4.u) o0).g();
        return i0;
    }

    /** d()Ly4/d$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I4.g) self).n();
        o0 = ((api.A4.u) o0).k();
        return o0;
    }

    /** e()Ly4/d$d; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I4.g) self).n();
        ((api.A4.u) o0).m();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** f()Ly4/d$e; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I4.g) self).n();
        o0 = ((api.A4.u) o0).n();
        return o0;
    }

    /** g()Ly4/d$f; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I4.g) self).n();
        o0 = ((api.A4.u) o0).o();
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I4.g) self).e;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.I4.g) self).n();
                    i0 = ((api.A4.u) o0).u();
                    if (i0 == 0) { block = 3; continue; }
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

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I4.g) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** m(JLy4/g;Landroid/content/Context;)LI4/f; */
    public static Object m(Object self, long arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I4.g$a.a;
                    iA3 = ((api.java.lang.Enum) arg2).ordinal();
                    iA3 = ((int[]) o0)[iA3];
                    i0 = 1;
                    if (iA3 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA3 != i0) { block = 3; continue; }
                case 2:
                    arg2 = api.A4.C.$allocate();
                    ((api.A4.C) arg2).$init(arg3);
                    ((api.I4.g) self).p(arg2);
                    arg2 = api.I4.f.$allocate();
                    arg3 = api.I4.m.class;
                    arg3 = api.kotlin.jvm.internal.H.b(arg3);
                    o0 = api.I4.n.$allocate();
                    o1 = ((api.I4.g) self).n();
                    o2 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.dsl.dialog.inflater.SingleChoiceDialogInflater";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.A4.C.class);
                    o2 = ((api.I4.g) self).f;
                    ((api.I4.n) o0).$init(arg1, o1, o2);
                    oA1 = api.I4.n.class;
                    oA1 = api.kotlin.jvm.internal.H.b(oA1);
                    ((api.I4.f) arg2).$init(arg3, o0, oA1);
                    block = 5; continue;
                case 3:
                    oA1 = api.e7.l.$allocate();
                    ((api.e7.l) oA1).$init();
                    throw (Throwable) oA1;
                case 4:
                    arg2 = api.A4.t.$allocate();
                    ((api.A4.t) arg2).$init(arg3);
                    ((api.I4.g) self).p(arg2);
                    arg2 = api.I4.f.$allocate();
                    arg3 = api.I4.b.class;
                    arg3 = api.kotlin.jvm.internal.H.b(arg3);
                    o0 = api.I4.c.$allocate();
                    o1 = ((api.I4.g) self).n();
                    o2 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.dsl.dialog.inflater.DefaultDialogInflater";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.A4.t.class);
                    o2 = ((api.I4.g) self).f;
                    ((api.I4.c) o0).$init(arg1, o1, o2);
                    oA1 = api.I4.c.class;
                    oA1 = api.kotlin.jvm.internal.H.b(oA1);
                    ((api.I4.f) arg2).$init(arg3, o0, oA1);
                case 5:
                    return arg2;
            }
        }
    }

    /** n()LA4/u; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I4.g) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "inflater";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** o()Ly4/d$c; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I4.g) self).n();
        o0 = ((api.A4.u) o0).l();
        return o0;
    }

    /** p(LA4/u;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I4.g) self).e = arg1;
        return;
    }

    /** q(JLy4/g;Landroid/content/Context;)V */
    public static void q(Object self, long arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i7 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0;
        long l3 = 0L;
        o0 = self;
        o1 = "dialogType";
        o2 = arg2;
        api.kotlin.jvm.internal.p.g(o2, o1);
        o1 = "context";
        o3 = arg3;
        api.kotlin.jvm.internal.p.g(o3, o1);
        o1 = ((api.I4.g) self).m(arg1, arg2, arg3);
        o2 = ((api.I4.g) o0).c;
        o3 = ((api.I4.f) o1).a();
        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
        o3 = ((api.I4.a) self).a();
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o6 = "Start the \'";
        ((api.java.lang.StringBuilder) o4).append(o6);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o3 = "\' dialog set up";
        ((api.java.lang.StringBuilder) o4).append(o3);
        o6 = ((api.java.lang.StringBuilder) o4).$toString();
        o11 = ((api.I4.g) o0).d;
        o10 = api.I4.g$b.$allocate();
        ((api.I4.g$b) o10).$init(self, o1);
        i12 = 112;
        i13 = 0;
        o13 = null;
        l3 = 100L;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        api.m3.h.d(o2, l3, o5, o6, i7, i8, o9, o10, o11, i12, o13);
        return;
    }

    /** r(Lt7/a;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "processDismiss";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I4.g) self).f = arg1;
        return;
    }
}
