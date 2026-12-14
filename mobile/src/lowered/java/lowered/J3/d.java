package lowered.J3;

/** J3.d */
public final class d {
    public String e;
    public String i;
    /** Ljava/lang/Boolean; */
    public Object j;
    /** LJ3/f; */
    public Object k;
    /** LJ3/m; */
    public Object l;
    /** LJ3/n; */
    public Object m;
    /** LJ3/a; */
    public Object n;
    /** LJ3/r; */
    public Object o;
    /** LJ3/e; */
    public Object p;
    /** LJ3/l; */
    public Object q;
    public String r;
    public String s;
    public String t;
    public String u;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LJ3/f;LJ3/m;LJ3/n;LJ3/a;LJ3/r;LJ3/e;LJ3/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14) throws Throwable {
        Object o0 = null;
        o0 = "appLocale";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "systemLocale";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.J3.d) self).e = arg1;
        ((api.J3.d) self).i = arg2;
        ((api.J3.d) self).j = arg3;
        ((api.J3.d) self).k = arg4;
        ((api.J3.d) self).l = arg5;
        ((api.J3.d) self).m = arg6;
        ((api.J3.d) self).n = arg7;
        ((api.J3.d) self).o = arg8;
        ((api.J3.d) self).p = arg9;
        ((api.J3.d) self).q = arg10;
        ((api.J3.d) self).r = arg11;
        ((api.J3.d) self).s = arg12;
        ((api.J3.d) self).t = arg13;
        ((api.J3.d) self).u = arg14;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.d) self).e;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.d) self).s;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.d) self).t;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.d) self).u;
        return o0;
    }

    /** e()LJ3/f; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.d) self).k;
        return o0;
    }

    /** f()LJ3/l; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.d) self).q;
        return o0;
    }

    /** g()LJ3/m; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.d) self).l;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.d) self).i;
        return o0;
    }

    /** i()LJ3/n; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.d) self).m;
        return o0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "app_locale";
                    o1 = ((api.J3.d) self).e;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "system_locale";
                    o1 = ((api.J3.d) self).i;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = ((api.J3.d) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "logged_in";
                    ((api.c4.b) arg1).o(o1, o0);
                case 2:
                    o0 = ((api.J3.d) self).k;
                    o1 = "toUpperCase(...)";
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.Enum) o0).name();
                    o2 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o2);
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o2 = "license_status";
                    ((api.c4.b) arg1).e(o2, o0);
                case 4:
                    o0 = ((api.J3.d) self).l;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.lang.Enum) o0).name();
                    o2 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o2);
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o2 = "subscription_duration";
                    ((api.c4.b) arg1).e(o2, o0);
                case 6:
                    o0 = ((api.J3.d) self).m;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.java.lang.Enum) o0).name();
                    o2 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o2);
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o2 = "theme";
                    ((api.c4.b) arg1).e(o2, o0);
                case 8:
                    o0 = ((api.J3.d) self).n;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.lang.Enum) o0).name();
                    o2 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o2);
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o2 = "app_exclusions";
                    ((api.c4.b) arg1).e(o2, o0);
                case 10:
                    o0 = ((api.J3.d) self).o;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.java.lang.Enum) o0).name();
                    o2 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o2);
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o2 = "website_exclusions";
                    ((api.c4.b) arg1).e(o2, o0);
                case 12:
                    o0 = ((api.J3.d) self).p;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = ((api.java.lang.Enum) o0).name();
                    o2 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o2);
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o2 = "kill_switch";
                    ((api.c4.b) arg1).e(o2, o0);
                case 14:
                    o0 = ((api.J3.d) self).q;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = ((api.java.lang.Enum) o0).name();
                    o2 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o2);
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = "retention_cohort";
                    ((api.c4.b) arg1).e(o1, o0);
                case 16:
                    o0 = ((api.J3.d) self).r;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o1 = "operating_mode";
                    ((api.c4.b) arg1).e(o1, o0);
                case 18:
                    o0 = ((api.J3.d) self).s;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o1 = "experiment_1";
                    ((api.c4.b) arg1).e(o1, o0);
                case 20:
                    o0 = ((api.J3.d) self).t;
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    o1 = "experiment_2";
                    ((api.c4.b) arg1).e(o1, o0);
                case 22:
                    o0 = ((api.J3.d) self).u;
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o1 = "experiment_3";
                    ((api.c4.b) arg1).e(o1, o0);
                case 24:
                    return;
            }
        }
    }
}
