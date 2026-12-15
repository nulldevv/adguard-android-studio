package lowered.P3;

/** HttpBuilder.kt (P3.r$a) */
public final class HttpBuilder$a {
    /** LP3/r$a; */
    public static Object a;
    public static String appName;
    public static String appVersion;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.P3.HttpBuilder$a.$allocate();
        ((api.P3.HttpBuilder$a) o0).$init();
        api.P3.HttpBuilder$a.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object getAppName(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P3.HttpBuilder$a.appName;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getAppVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P3.HttpBuilder$a.appVersion;
        return o0;
    }

    /** c(Ljava/lang/String;Ljava/lang/String;)V */
    public static void c(Object self, Object appName, Object appVersion) throws Throwable {
        Object o0 = null;
        o0 = "appName";
        api.kotlin.jvm.internal.Intrinsics.g(appName, o0);
        o0 = "appVersion";
        api.kotlin.jvm.internal.Intrinsics.g(appVersion, o0);
        api.P3.HttpBuilder$a.appName = appName;
        api.P3.HttpBuilder$a.appVersion = appVersion;
        return;
    }
}
