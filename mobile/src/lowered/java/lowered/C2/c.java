package lowered.C2;

/** C2.c */
public final class c {
    /** LC2/c$c; */
    public static Object f;
    /** LC3/a; */
    public static Object g;
    /** Landroid/content/Context; */
    public Object a;
    /** La1/a; */
    public Object b;
    /** LD1/a; */
    public Object c;
    /** LF5/f; */
    public Object d;
    /** LE2/b; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.C2.c$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C2.c$c) o0).$init(o1);
        api.C2.c.f = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.C2.c.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.C2.c.g = o0;
        return;
    }

    /** <init>(Landroid/content/Context;La1/a;LD1/a;LF5/f;LE2/b;Lm3/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "perAppLanguageManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.C2.c) self).a = arg1;
        ((api.C2.c) self).b = arg2;
        ((api.C2.c) self).c = arg3;
        ((api.C2.c) self).d = arg4;
        ((api.C2.c) self).e = arg5;
        o6 = api.C2.c$a.$allocate();
        ((api.C2.c$a) o6).$init(self);
        arg1 = api.u1.f$b.class;
        o2 = api.kotlin.jvm.internal.H.b(arg1);
        i3 = 1;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = arg6;
        ((api.m3.e) o1).b(o2, i3, i4, i5, o6);
        o0 = api.C2.c$b.$allocate();
        ((api.C2.c$b) o0).$init(self);
        arg1 = api.e4.b.class;
        arg2 = api.kotlin.jvm.internal.H.b(arg1);
        iA3 = 1;
        iA4 = 0;
        arg4 = null;
        iA5 = 1;
        arg1 = arg6;
        arg6 = o0;
        ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
        return;
    }

    /** d(LC2/c;Le4/b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.C2.c) arg1).n(arg2);
        return;
    }

    /** e(LC2/c;Lu1/f$b;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.C2.c) arg1).o(arg2);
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "language";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.C2.c.f;
                    arg2 = ((api.C2.c$c) o0).a(arg2);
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

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C2.c) self).e;
                    o0 = ((api.F5.h) o0).b();
                    o1 = ((api.C2.c) self).b;
                    o1 = ((api.C2.c) self).g(o1);
                    i2 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    o2 = api.C2.c.g;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Writing settingsCode=";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o4 = " to per-app (was ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.a) o2).debug(o0);
                    ((api.C2.c) self).m(o1);
                case 2:
                    return;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C2.c) self).b;
        o0 = ((api.a1.a) o0).C2();
        o0 = ((api.C2.c) self).h(o0);
        return o0;
    }

    /** f(Ljava/lang/String;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.C2.c) self).b;
                    ((api.a1.a) o0).k6();
                    block = 3; continue;
                case 2:
                    o0 = ((api.C2.c) self).b;
                    ((api.a1.a) o0).l3(arg1);
                case 3:
                    ((api.C2.c) self).m(arg1);
                    return;
            }
        }
    }

    /** g(La1/a;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.a1.a) arg1).C2();
                    o0 = "system";
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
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

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "system";
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.C2.c) self).l();
                case 2:
                    return arg1;
            }
        }
    }

    /** i(Landroid/content/Context;)Landroid/content/Context; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.C2.c) self).c();
        arg1 = ((api.C2.c) self).a(arg1, o0);
        return arg1;
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.C2.c.g;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "The language \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = "\' has been cleared through the system settings, following it";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.a) o0).info(arg1);
        arg1 = ((api.C2.c) self).b;
        ((api.a1.a) arg1).k6();
        arg1 = ((api.C2.c) self).b;
        i0 = 0;
        o0 = null;
        ((api.a1.a) arg1).I0(o0);
        return;
    }

    /** k(Ljava/lang/String;)V */
    public static void k(Object self, Object arg1) throws Throwable {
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
                    o0 = api.C2.c.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Both sides are on the system language, dropping the agreement on \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).debug(arg1);
                    arg1 = ((api.C2.c) self).b;
                    i0 = 0;
                    o0 = null;
                    ((api.a1.a) arg1).I0(o0);
                    return;
            }
        }
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C2.c) self).d;
                    o0 = ((api.F5.f) o0).b();
                    o0 = ((api.F5.e) o0).a();
                    o1 = ((api.C2.c) self).d;
                    o1 = ((api.F5.f) o1).b();
                    o1 = ((api.F5.e) o1).c();
                    o2 = ((api.C2.c) self).c;
                    o2 = ((api.D1.a) o2).q();
                    o2 = ((api.java.util.Map) o2).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = api.kotlin.jvm.internal.p.b(o3, o1);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    i4 = api.kotlin.jvm.internal.p.b(o3, o0);
                    if (i4 == 0) { block = 1; continue; }
                case 4:
                    return o3;
                case 5:
                    o0 = ((api.C2.c) self).c;
                    o0 = ((api.D1.a) o0).h();
                    return o0;
            }
        }
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.C2.c) self).e;
        ((api.F5.h) o0).e(arg1);
        ((api.C2.c) self).s();
        return;
    }

    /** n(Le4/b;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.e4.b) arg1).a();
                    i0 = (arg1 instanceof api.z1.p ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.p.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = api.C2.c$d.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    ((api.C2.c) self).s();
                case 7:
                    return;
            }
        }
    }

    /** o(Lu1/f$b;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.C2.c) self).q();
        ((api.C2.c) self).s();
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        ((api.C2.c) self).q();
        ((api.C2.c) self).s();
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C2.c) self).e;
                    o0 = ((api.F5.h) o0).b();
                    o1 = ((api.C2.c) self).b;
                    o1 = ((api.C2.c) self).g(o1);
                    o2 = ((api.C2.c) self).b;
                    o2 = ((api.a1.a) o2).y2();
                    o3 = api.C2.c.g;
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
                    ((api.C3.a) o3).debug(o4);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o4 = ((api.C2.c) self).e;
                    i4 = ((api.E2.b) o4).g();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o0 = "The per-app language does not match any supported one, leaving the language alone";
                    ((api.C3.a) o3).warn(o0);
                    block = 15; continue;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i4 = api.kotlin.jvm.internal.p.b(o0, o2);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    ((api.C2.c) self).r(o0, o1);
                    block = 15; continue;
                case 6:
                    if (o0 != null) { block = 13; continue; }
                case 7:
                    o0 = api.C2.c.f;
                    o0 = ((api.C2.c$c) o0).b(o1, o2);
                    o1 = api.C2.b$c.a;
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.C2.c) self).k(o2);
                    block = 15; continue;
                case 9:
                    i1 = (o0 instanceof api.C2.b$a ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.C2.b$a.class);
                    o0 = ((api.C2.b$a) o0).a();
                    ((api.C2.c) self).j(o0);
                    block = 15; continue;
                case 11:
                    i1 = (o0 instanceof api.C2.b$b ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.C2.b$b.class);
                    o0 = ((api.C2.b$b) o0).a();
                    ((api.C2.c) self).m(o0);
                    block = 15; continue;
                case 13:
                    i0 = api.kotlin.jvm.internal.p.b(o1, o0);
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
                    ((api.C3.a) o3).info(o0);
                    ((api.C2.c) self).m(o1);
                case 15:
                    return;
            }
        }
    }

    /** r(Ljava/lang/String;Ljava/lang/String;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C2.c.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Taking the language \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o2 = "\' the system holds";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).info(o1);
                    iA2 = api.kotlin.jvm.internal.p.b(arg2, arg1);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.C2.c) self).b;
                    ((api.a1.a) arg2).l3(arg1);
                case 2:
                    arg2 = ((api.C2.c) self).b;
                    ((api.a1.a) arg2).I0(arg1);
                    return;
            }
        }
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.C2.c) self).b;
                    o0 = ((api.a1.a) o0).C2();
                    o0 = ((api.C2.c) self).h(o0);
                    o1 = api.C2.c.f;
                    o0 = ((api.C2.c$c) o1).a(o0);
                    api.java.util.Locale.setDefault(o0);
                    o1 = ((api.C2.c) self).a;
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
