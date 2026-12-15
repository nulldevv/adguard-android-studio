package lowered.o2;

/** ProxySettingsCatalog.kt (o2.i0$g$a) */
public final class ProxySettingsCatalog$g$a {
    /** Lo2/i0; */
    public Object e;
    /** Lo2/z0; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;

    /** <init>(Lo2/i0;Lo2/z0;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.o2.ProxySettingsCatalog$g$a) self).e = arg1;
        ((api.o2.ProxySettingsCatalog$g$a) self).i = arg2;
        ((api.o2.ProxySettingsCatalog$g$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.ProxySettingsCatalog$g$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        o0 = ((api.o2.ProxySettingsCatalog$g$a) self).e;
        o0 = api.o2.ProxySettingsCatalog.d(o0);
        i0 = ((api.I0.OutboundProxyManager) o0).F4();
        o1 = ((api.o2.ProxySettingsCatalog$g$a) self).e;
        o1 = api.o2.ProxySettingsCatalog.e(o1);
        o1 = ((api.m3.Threading) o1).getMain();
        o2 = api.o2.ProxySettingsCatalog$g$a$a.$allocate();
        o3 = ((api.o2.ProxySettingsCatalog$g$a) self).i;
        o4 = ((api.o2.ProxySettingsCatalog$g$a) self).j;
        ((api.o2.ProxySettingsCatalog$g$a$a) o2).$init(o3, i0, o4);
        api.m3.SerialWorkExecutor$M.a(o1, o2);
        return;
    }
}
