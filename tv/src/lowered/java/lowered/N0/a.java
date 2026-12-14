package lowered.N0;

/** N0.a */
public final class a {
    public boolean a;
    /** Lw/b$d; */
    public Object b;
    /** Lcom/adguard/android/management/filtering/a$c; */
    public Object c;
    /** LS0/a$b; */
    public Object d;
    /** Lf1/a$a; */
    public Object e;
    /** LA/f$a; */
    public Object f;
    /** LC0/d$b; */
    public Object g;
    /** LH/g$c; */
    public Object h;
    /** Lc1/h$b; */
    public Object i;
    /** Li0/e; */
    public Object j;
    public boolean k;
    /** LN0/f; */
    public Object l;
    /** LW2/a; */
    public Object m;
    /** LW2/a; */
    public Object n;
    /** Lr/c; */
    public Object o;
    /** LC0/c; */
    public Object p;
    /** Ljava/util/List; */
    public Object q;
    /** Ljava/lang/Integer; */
    public Object r;
    /** Ljava/lang/Integer; */
    public Object s;
    /** Ljava/lang/Integer; */
    public Object t;

    /** <init>(ZLw/b$d;Lcom/adguard/android/management/filtering/a$c;LS0/a$b;Lf1/a$a;LA/f$a;LC0/d$b;LH/g$c;Lc1/h$b;Li0/e;ZLN0/f;LW2/a;LW2/a;Lr/c;LC0/c;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, int arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i9 = 0;
        o0 = self;
        o1 = arg3;
        o2 = arg4;
        o3 = arg7;
        o4 = arg9;
        o5 = arg12;
        o6 = arg13;
        o7 = arg14;
        o8 = arg15;
        o9 = "paramsFromFiltering";
        api.kotlin.jvm.internal.p.f(arg3, o9);
        o9 = "paramsFromProtectionSettings";
        api.kotlin.jvm.internal.p.f(arg4, o9);
        o9 = "paramsFromOutboundProxy";
        api.kotlin.jvm.internal.p.f(o3, o9);
        o9 = "paramsFromRouting";
        api.kotlin.jvm.internal.p.f(o4, o9);
        o9 = "permissionsChecker";
        api.kotlin.jvm.internal.p.f(o5, o9);
        o9 = "excludedApps";
        api.kotlin.jvm.internal.p.f(o6, o9);
        o9 = "bypassQuicPackageExclusions";
        api.kotlin.jvm.internal.p.f(o7, o9);
        o9 = "connectionsManager";
        api.kotlin.jvm.internal.p.f(o8, o9);
        ((api.java.lang.Object) self).$init();
        i9 = arg1;
        ((api.N0.a) o0).a = i9;
        o9 = arg2;
        ((api.N0.a) o0).b = o9;
        ((api.N0.a) o0).c = o1;
        ((api.N0.a) o0).d = o2;
        o1 = arg5;
        ((api.N0.a) o0).e = o1;
        o1 = arg6;
        ((api.N0.a) o0).f = o1;
        ((api.N0.a) o0).g = o3;
        o1 = arg8;
        ((api.N0.a) o0).h = o1;
        ((api.N0.a) o0).i = o4;
        o1 = arg10;
        ((api.N0.a) o0).j = o1;
        i1 = arg11;
        ((api.N0.a) o0).k = i1;
        ((api.N0.a) o0).l = o5;
        ((api.N0.a) o0).m = o6;
        ((api.N0.a) o0).n = o7;
        ((api.N0.a) o0).o = o8;
        o1 = arg16;
        ((api.N0.a) o0).p = o1;
        o1 = api.n6.q.m();
        ((api.N0.a) o0).q = o1;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N0.a) self).a;
        return i0;
    }

    /** b()LW2/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).n;
        return o0;
    }

    /** c()Lr/c; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).o;
        return o0;
    }

    /** d()LW2/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).m;
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N0.a) self).k;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o2 = api.N0.a.class;
                    i1 = api.kotlin.jvm.internal.p.a(o2, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.protection.Configuration";
                    api.kotlin.jvm.internal.p.d(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.N0.a.class);
                    i1 = ((api.N0.a) self).a;
                    i3 = ((api.N0.a) arg1).a;
                    if (i1 == i3) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    o1 = ((api.N0.a) self).b;
                    o3 = ((api.N0.a) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    o1 = ((api.N0.a) self).c;
                    o3 = ((api.N0.a) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    o1 = ((api.N0.a) self).d;
                    o3 = ((api.N0.a) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 15; continue; }
                case 14:
                    return i2;
                case 15:
                    o1 = ((api.N0.a) self).e;
                    o3 = ((api.N0.a) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    return i2;
                case 17:
                    o1 = ((api.N0.a) self).f;
                    o3 = ((api.N0.a) arg1).f;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    return i2;
                case 19:
                    o1 = ((api.N0.a) self).g;
                    o3 = ((api.N0.a) arg1).g;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    o1 = ((api.N0.a) self).h;
                    o3 = ((api.N0.a) arg1).h;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    return i2;
                case 23:
                    o1 = ((api.N0.a) self).i;
                    o3 = ((api.N0.a) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 25; continue; }
                case 24:
                    return i2;
                case 25:
                    o1 = ((api.N0.a) self).j;
                    o3 = ((api.N0.a) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    return i2;
                case 27:
                    i1 = ((api.N0.a) self).k;
                    i3 = ((api.N0.a) arg1).k;
                    if (i1 == i3) { block = 29; continue; }
                case 28:
                    return i2;
                case 29:
                    o1 = ((api.N0.a) self).l;
                    o3 = ((api.N0.a) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 31; continue; }
                case 30:
                    return i2;
                case 31:
                    o1 = ((api.N0.a) self).m;
                    o3 = ((api.N0.a) arg1).m;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    return i2;
                case 33:
                    o1 = ((api.N0.a) self).n;
                    o3 = ((api.N0.a) arg1).n;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 35; continue; }
                case 34:
                    return i2;
                case 35:
                    o1 = ((api.N0.a) self).q;
                    arg1 = ((api.N0.a) arg1).q;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    return i2;
                case 37:
                    return i0;
            }
        }
    }

    /** f()Li0/e; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).j;
        return o0;
    }

    /** g()Ljava/lang/Integer; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).r;
        return o0;
    }

    /** h()Ljava/lang/Integer; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).t;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.a) self).b;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i0 = i0 * 31;
                    i2 = ((api.N0.a) self).a;
                    i2 = api.java.lang.Boolean.$hashCode(i2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.a) self).c;
                    i2 = ((api.com.adguard.android.management.filtering.a$c) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.a) self).d;
                    i2 = ((api.S0.a$b) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.a) self).e;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.a) self).f;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 9; continue;
                case 8:
                    i2 = i1;
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.a) self).g;
                    i2 = ((api.C0.d$b) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.a) self).h;
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 12; continue;
                case 11:
                    i2 = i1;
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.a) self).i;
                    i2 = ((api.c1.h$b) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.a) self).j;
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 14:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.N0.a) self).k;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.N0.a) self).l;
                    i1 = ((api.N0.f) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.N0.a) self).m;
                    i1 = ((api.W2.a) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.N0.a) self).n;
                    i1 = ((api.W2.a) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.N0.a) self).q;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/Integer; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).s;
        return o0;
    }

    /** j()Ljava/util/List; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).q;
        return o0;
    }

    /** k()LC0/c; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).p;
        return o0;
    }

    /** l()Lw/b$d; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).b;
        return o0;
    }

    /** m()LA/f$a; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).f;
        return o0;
    }

    /** n()Lcom/adguard/android/management/filtering/a$c; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).c;
        return o0;
    }

    /** o()LH/g$c; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).h;
        return o0;
    }

    /** p()LC0/d$b; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).g;
        return o0;
    }

    /** q()LS0/a$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).d;
        return o0;
    }

    /** r()Lc1/h$b; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).i;
        return o0;
    }

    /** s()Lf1/a$a; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).e;
        return o0;
    }

    /** t()LN0/f; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.a) self).l;
        return o0;
    }

    /** u(Z)V */
    public static void u(Object self, int arg1) throws Throwable {
        ((api.N0.a) self).a = arg1;
        return;
    }

    /** v(Ljava/lang/Integer;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        ((api.N0.a) self).r = arg1;
        return;
    }

    /** w(Ljava/lang/Integer;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        ((api.N0.a) self).t = arg1;
        return;
    }

    /** x(Ljava/lang/Integer;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        ((api.N0.a) self).s = arg1;
        return;
    }

    /** y(Ljava/util/List;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.N0.a) self).q = arg1;
        return;
    }

    /** z(Lw/b$d;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        ((api.N0.a) self).b = arg1;
        return;
    }
}
