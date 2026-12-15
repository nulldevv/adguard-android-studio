package lowered.o2;

/** ProxySettingActions.kt (o2.f0$a$a) */
public final class ProxySettingActions$a$a {
    /** Lo2/f0$a$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.o2.ProxySettingActions$a$a.$allocate();
        ((api.o2.ProxySettingActions$a$a) o0).$init();
        api.o2.ProxySettingActions$a$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.ProxySettingActions$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.ProxySettingActions$f0.a;
        o0 = api.o2.ProxySettingActions$f0.b(o0);
        ((api.I0.OutboundProxyManager) o0).Va();
        return;
    }
}
