package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) */
public final class ProxyServerFragment$b$a {
    /** LI0/c; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment; */
    public Object i;
    /** LX4/a; */
    public Object j;
    public boolean k;

    /** <init>(LI0/c;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LX4/a;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).k = arg4;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI0/c;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(LI0/c;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "$proxy";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    arg1 = ((api.I0.OutboundProxy) arg1).getId();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.Number) arg1).intValue();
                    iA2 = api.e.f.u0;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "current_proxy_id";
                    ((api.android.os.BaseBundle) o0).putInt(o1, iA0);
                    arg1 = api.e7.Unit.a;
                    api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.G(arg2, iA2, o0);
                case 2:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "assistant";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).e;
        arg1 = ((api.I0.OutboundProxy) arg1).getName();
        arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).e;
        o0 = ((api.I0.OutboundProxy) o0).getSettings();
        o0 = ((api.I0.OutboundProxy$a) o0).getProxyMode();
        arg3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.K(arg3, o0);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).e;
        o0 = ((api.I0.OutboundProxy) o0).getSettings();
        o0 = ((api.I0.OutboundProxy$a) o0).getProxyHost();
        o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).e;
        o1 = ((api.I0.OutboundProxy) o1).getSettings();
        i1 = ((api.I0.OutboundProxy$a) o1).getProxyPort();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        ((api.java.lang.StringBuilder) o2).append(arg3);
        arg3 = " ";
        ((api.java.lang.StringBuilder) o2).append(arg3);
        ((api.java.lang.StringBuilder) o2).append(o0);
        arg3 = ":";
        ((api.java.lang.StringBuilder) o2).append(arg3);
        ((api.java.lang.StringBuilder) o2).append(i1);
        arg3 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).u(arg1, arg3);
        iA1 = api.e.e.j0;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.EndImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).j;
        api.X4.ViewColorStrategyExtensions.e(arg2, arg1);
        iA1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).k;
        arg3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a$a.$allocate();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).i;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).e;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a$a) arg3).$init(o0, o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).v(iA1, arg3);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).i;
        o0 = api.a2.k.$allocate();
        ((api.a2.k) o0).$init(arg1, arg3);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
