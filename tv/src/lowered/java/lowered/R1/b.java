package lowered.R1;

/** R1.b */
public final class b {
    /** LR1/b$c; */
    public static Object f;
    /** LF2/a; */
    public static Object g;
    /** Landroid/content/Context; */
    public Object a;
    /** LU0/a; */
    public Object b;
    /** Ls1/a; */
    public Object c;
    /** LB4/f; */
    public Object d;
    /** LT1/a; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.R1.b$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.R1.b$c) o0).$init(o1);
        api.R1.b.f = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.R1.b.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.R1.b.g = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LU0/a;Ls1/a;LB4/f;LT1/a;Lp2/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "perAppLanguageManager";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.R1.b) self).a = arg1;
        ((api.R1.b) self).b = arg2;
        ((api.R1.b) self).c = arg3;
        ((api.R1.b) self).d = arg4;
        ((api.R1.b) self).e = arg5;
        o6 = api.R1.b$a.$allocate();
        ((api.R1.b$a) o6).$init(self);
        arg1 = api.l1.f$b.class;
        o2 = api.kotlin.jvm.internal.G.b(arg1);
        i3 = 1;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = arg6;
        ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
        o0 = api.R1.b$b.$allocate();
        ((api.R1.b$b) o0).$init(self);
        arg1 = api.h3.b.class;
        arg2 = api.kotlin.jvm.internal.G.b(arg1);
        iA3 = 1;
        iA4 = 0;
        arg4 = null;
        iA5 = 1;
        arg1 = arg6;
        arg6 = o0;
        ((api.p2.e) arg1).c(arg2, iA3, iA4, iA5, arg6);
        return;
    }

    /** c(LR1/b;Lh3/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.R1.b) arg1).l(arg2);
        return;
    }

    /** d(LR1/b;Ll1/f$b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.R1.b) arg1).m(arg2);
        return;
    }

    /** a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Context; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "base";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "language";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.R1.b.f;
                    arg2 = ((api.R1.b$c) o0).a(arg2);
                    o0 = ((api.android.content.Context) arg1).getResources();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.content.res.Configuration) o0).setLocale(arg2);
                    ((api.android.content.res.Configuration) o0).setLayoutDirection(arg2);
                    arg2 = ((api.android.content.Context) arg1).createConfigurationContext(o0);
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    arg2 = null;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = arg2;
                case 7:
                    return arg1;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R1.b) self).b;
        o0 = ((api.U0.a) o0).a0();
        o0 = ((api.R1.b) self).f(o0);
        return o0;
    }

    /** e(LU0/a;)Ljava/lang/String; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.U0.a) arg1).a0();
                    o0 = "system";
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "system";
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.R1.b) self).j();
                case 2:
                    return arg1;
            }
        }
    }

    /** g(Landroid/content/Context;)Landroid/content/Context; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.R1.b) self).b();
        arg1 = ((api.R1.b) self).a(arg1, o0);
        return arg1;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.R1.b.g;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "The language \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = "\' has been cleared through the system settings, following it";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.a) o0).info(arg1);
        arg1 = ((api.R1.b) self).b;
        ((api.U0.a) arg1).P0();
        arg1 = ((api.R1.b) self).b;
        i0 = 0;
        o0 = null;
        ((api.U0.a) arg1).x(o0);
        return;
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.R1.b.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Both sides are on the system language, dropping the agreement on \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.a) o0).debug(arg1);
                    arg1 = ((api.R1.b) self).b;
                    i0 = 0;
                    o0 = null;
                    ((api.U0.a) arg1).x(o0);
                    return;
            }
        }
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R1.b) self).d;
                    o0 = ((api.B4.f) o0).b();
                    o0 = ((api.B4.e) o0).a();
                    o1 = ((api.R1.b) self).d;
                    o1 = ((api.B4.f) o1).b();
                    o1 = ((api.B4.e) o1).c();
                    o2 = ((api.R1.b) self).c;
                    o2 = ((api.s1.a) o2).m();
                    o2 = ((api.java.util.Map) o2).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = api.kotlin.jvm.internal.p.a(o3, o1);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    i4 = api.kotlin.jvm.internal.p.a(o3, o0);
                    if (i4 == 0) { block = 1; continue; }
                case 4:
                    return o3;
                case 5:
                    o0 = ((api.R1.b) self).c;
                    o0 = ((api.s1.a) o0).h();
                    return o0;
            }
        }
    }

    /** k(Ljava/lang/String;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.R1.b) self).e;
        ((api.B4.h) o0).e(arg1);
        ((api.R1.b) self).q();
        return;
    }

    /** l(Lh3/b;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.h3.b) arg1).a();
                    i0 = (arg1 instanceof api.o1.p ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o1.p.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = api.R1.b$d.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    ((api.R1.b) self).q();
                case 7:
                    return;
            }
        }
    }

    /** m(Ll1/f$b;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.R1.b) self).o();
        ((api.R1.b) self).q();
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        ((api.R1.b) self).o();
        ((api.R1.b) self).q();
        return;
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R1.b) self).e;
                    o0 = ((api.B4.h) o0).b();
                    o1 = ((api.R1.b) self).b;
                    o1 = ((api.R1.b) self).e(o1);
                    o2 = ((api.R1.b) self).b;
                    o2 = ((api.U0.a) o2).Y();
                    o3 = api.R1.b.g;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Sync locale with per-app: perAppCode=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = ", stored=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o5 = ", agreed=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.a) o3).debug(o4);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o4 = ((api.R1.b) self).e;
                    i4 = ((api.T1.a) o4).g();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o0 = "The per-app language does not match any supported one, leaving the language alone";
                    ((api.F2.a) o3).warn(o0);
                    block = 15; continue;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i4 = api.kotlin.jvm.internal.p.a(o0, o2);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    ((api.R1.b) self).p(o0, o1);
                    block = 15; continue;
                case 6:
                    if (o0 != null) { block = 13; continue; }
                case 7:
                    o0 = api.R1.b.f;
                    o0 = ((api.R1.b$c) o0).b(o1, o2);
                    o1 = api.R1.a$c.a;
                    i1 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.R1.b) self).i(o2);
                    block = 15; continue;
                case 9:
                    i1 = (o0 instanceof api.R1.a$a ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.R1.a$a.class);
                    o0 = ((api.R1.a$a) o0).a();
                    ((api.R1.b) self).h(o0);
                    block = 15; continue;
                case 11:
                    i1 = (o0 instanceof api.R1.a$b ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.R1.a$b.class);
                    o0 = ((api.R1.a$b) o0).a();
                    ((api.R1.b) self).k(o0);
                    block = 15; continue;
                case 13:
                    i0 = api.kotlin.jvm.internal.p.a(o1, o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Handing the language \'";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o2 = "\' over to the per-app language API";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.a) o3).info(o0);
                    ((api.R1.b) self).k(o1);
                case 15:
                    return;
            }
        }
    }

    /** p(Ljava/lang/String;Ljava/lang/String;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R1.b.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Taking the language \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o2 = "\' the system holds";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.a) o0).info(o1);
                    iA2 = api.kotlin.jvm.internal.p.a(arg2, arg1);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.R1.b) self).b;
                    ((api.U0.a) arg2).n0(arg1);
                case 2:
                    arg2 = ((api.R1.b) self).b;
                    ((api.U0.a) arg2).x(arg1);
                    return;
            }
        }
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n2.a.a;
                    i0 = ((api.n2.a) o0).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.R1.b) self).b;
                    o0 = ((api.U0.a) o0).a0();
                    o0 = ((api.R1.b) self).f(o0);
                    o1 = api.R1.b.f;
                    o0 = ((api.R1.b$c) o1).a(o0);
                    api.java.util.Locale.setDefault(o0);
                    o1 = ((api.R1.b) self).a;
                    o1 = ((api.android.content.Context) o1).getApplicationContext();
                    o2 = ((api.android.content.Context) o1).getResources();
                    o2 = ((api.android.content.res.Resources) o2).getConfiguration();
                    ((api.android.content.res.Configuration) o2).setLocale(o0);
                    o0 = ((api.android.content.Context) o1).getResources();
                    o1 = ((api.android.content.Context) o1).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getDisplayMetrics();
                    ((api.android.content.res.Resources) o0).updateConfiguration(o2, o1);
                    return;
            }
        }
    }
}
