package lowered.y;

/** y.c */
public final class c {
    /** Ly/c$a; */
    public static Object q;
    public String e;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y.c$a) o0).$init(o1);
        api.y.c.q = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "appLocale";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "systemLocale";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.y.c) self).e = arg1;
        ((api.y.c) self).i = arg2;
        ((api.y.c) self).j = arg3;
        ((api.y.c) self).k = arg4;
        ((api.y.c) self).l = arg5;
        ((api.y.c) self).m = arg6;
        ((api.y.c) self).n = arg7;
        ((api.y.c) self).o = arg8;
        ((api.y.c) self).p = arg9;
        return;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "app_locale";
                    o1 = ((api.y.c) self).e;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = "system_locale";
                    o1 = ((api.y.c) self).i;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = ((api.y.c) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "license_status";
                    ((api.f3.b) arg1).b(o1, o0);
                case 2:
                    o0 = ((api.y.c) self).k;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "subscription_duration";
                    ((api.f3.b) arg1).b(o1, o0);
                case 4:
                    o0 = ((api.y.c) self).l;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "theme";
                    ((api.f3.b) arg1).b(o1, o0);
                case 6:
                    o0 = ((api.y.c) self).m;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "retention_cohort";
                    ((api.f3.b) arg1).b(o1, o0);
                case 8:
                    o0 = ((api.y.c) self).n;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = "experiment_1";
                    ((api.f3.b) arg1).b(o1, o0);
                case 10:
                    o0 = ((api.y.c) self).o;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = "experiment_2";
                    ((api.f3.b) arg1).b(o1, o0);
                case 12:
                    o0 = ((api.y.c) self).p;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = "experiment_3";
                    ((api.f3.b) arg1).b(o1, o0);
                case 14:
                    return;
            }
        }
    }
}
