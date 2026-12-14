package lowered.com.adguard.android.service.vpn;

/** com.adguard.android.service.vpn.LocalVpnService$a */
public final class LocalVpnService$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService.class;
        o0 = api.kotlin.jvm.internal.H.b(o0);
        ((api.d4.a) self).$init(o0);
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.service.vpn.LocalVpnService$a) self).$init();
        return;
    }

    /** l(Lcom/adguard/android/service/vpn/LocalVpnService$a;)Ljava/lang/String; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.d4.a) arg1).a();
        return arg1;
    }

    /** m(Lcom/adguard/android/service/vpn/LocalVpnService$a;)Ljava/lang/String; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.d4.a) arg1).b();
        return arg1;
    }

    /** n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.d4.a) arg1).d();
        return arg1;
    }

    /** k(Landroid/content/Context;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.d4.a) self).b();
        ((api.d4.a) self).g(arg1, o0);
        return;
    }

    /** o(Landroid/content/Context;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.S3.b$a.a(self, arg1);
        return iA1;
    }
}
