package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a) */
public final class AppsOperatingThroughOutboundProxyFragment$d$a {
    public String e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment; */
    public Object i;
    public String j;
    /** LX4/a; */
    public Object k;

    /** <init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;Ljava/lang/String;LX4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a) self).k = arg4;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.D(arg1);
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a) self).j;
                    arg1 = ((api.x5.MemCache) arg1).i(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.E5.Icon.class);
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.E5.Icon) arg1).a();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a) self).k;
                    arg1 = api.X4.ViewColorStrategyExtensions.f(arg1, o0);
                    block = 4; continue;
                case 3:
                    arg1 = arg3;
                case 4:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    api.p5.StartImage$a.b(arg2, arg1, i0, i1, arg3);
                    arg1 = ((api.android.view.View) arg2).getContext();
                    arg3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
                    iA3 = api.e.b.g;
                    iA1 = api.y3.ColorExtensions.a(arg1, iA3);
                    ((api.android.view.View) arg2).setBackgroundColor(iA1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
