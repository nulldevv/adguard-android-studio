package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$a */
public final class ProxyServerFragment$g$b$a$a {
    /** Lkotlin/jvm/internal/E; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment; */
    public Object i;

    /** <init>(Lkotlin/jvm/internal/E;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$action";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b) arg1).j();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$a) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$a) self).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.F(o1);
                    iA1 = ((api.I2.V) o1).f(arg1);
                    ((api.kotlin.jvm.internal.E) o0).e = iA1;
                case 6:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.S.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$a) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
