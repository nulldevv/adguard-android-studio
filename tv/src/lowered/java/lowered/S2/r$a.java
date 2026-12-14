package lowered.S2;

/** S2.r$a */
public final class r$a {
    /** LS2/r$a; */
    public static Object a;
    public static String b;
    public static String c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.S2.r$a.$allocate();
        ((api.S2.r$a) o0).$init();
        api.S2.r$a.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.S2.r$a.b;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.S2.r$a.c;
        return o0;
    }

    /** c(Ljava/lang/String;Ljava/lang/String;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "appName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "appVersion";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        api.S2.r$a.b = arg1;
        api.S2.r$a.c = arg2;
        return;
    }
}
