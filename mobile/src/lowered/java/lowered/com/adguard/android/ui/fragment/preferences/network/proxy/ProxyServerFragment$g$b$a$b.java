package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b) */
public final class ProxyServerFragment$g$b$a$b {
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment; */
    public Object e;
    /** Lkotlin/jvm/internal/E; */
    public Object i;
    /** LC5/b; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Lkotlin/jvm/internal/E;LC5/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$undo";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 10; continue; }
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b) arg1).j();
                    if (arg1 == null) { block = 10; continue; }
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b) self).i;
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.F(o0);
                    i2 = ((api.kotlin.jvm.internal.Ref$E) o2).e;
                    ((api.I2.ProxyServerViewModel) o0).g(arg1, i2);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b) self).j;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.ProxyServerViewModel$a.class);
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o0 = ((api.I2.ProxyServerViewModel$a) o0).d();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.I0.OutboundProxy) o0).getId();
                case 8:
                    o0 = ((api.I0.OutboundProxy) arg1).getId();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.F(o2);
                    ((api.I2.ProxyServerViewModel) o0).h(arg1);
                case 10:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
