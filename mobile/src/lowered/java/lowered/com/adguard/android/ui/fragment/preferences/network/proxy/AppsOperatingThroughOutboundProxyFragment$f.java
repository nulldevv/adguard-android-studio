package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) */
public final class AppsOperatingThroughOutboundProxyFragment$f {
    /** Landroid/widget/ImageView; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment; */
    public Object i;
    /** Landroid/view/ViewGroup; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object l;
    /** Landroid/view/View; */
    public Object m;
    /** Landroid/os/Parcelable; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object o;

    /** <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;Landroid/view/ViewGroup;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/view/View;Landroid/os/Parcelable;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).o = arg8;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "configurationHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    o1 = ((api.C5.OptionalHolder) arg1).a();
                    o1 = bridge.Runtime.cast(o1, api.I2.AppsOperatingThroughOutboundProxyViewModel$e.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).e;
                    o1 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o1).c();
                    api.X4.ViewColorStrategyExtensions.g(o2, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).i;
                    api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.P(o1, arg1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.G(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.N4.RecyclerAssistant) o1).a();
                    return;
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.O(o1, arg1);
                    api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.N(o1, arg1);
                    arg1 = api.h5.Animation.a;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.F(o1);
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = "progress";
                    api.kotlin.jvm.internal.Intrinsics.x(o1);
                    o1 = o2;
                case 6:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).j;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).k;
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).l;
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).i;
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.H(o6);
                    o7 = "recyclerView";
                    if (o6 != null) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.x(o7);
                    o6 = o2;
                case 8:
                    i8 = 4;
                    o8 = new api.android.view.View[i8];
                    ((Object[]) o8)[i0] = o3;
                    i3 = 1;
                    ((Object[]) o8)[i3] = o4;
                    i3 = 2;
                    ((Object[]) o8)[i3] = o5;
                    i3 = 3;
                    ((Object[]) o8)[i3] = o6;
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f$a.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).k;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f$a) o3).$init(o4);
                    ((api.h5.Animation) arg1).n(o1, o8, o3);
                    arg1 = api.N4.RVFastScroller.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.H(o1);
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.x(o7);
                    o1 = o2;
                case 10:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).m;
                    o3 = ((api.android.view.View) o3).getContext();
                    o4 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    i5 = api.e.b.z;
                    i3 = api.y3.ColorExtensions.a(o3, i5);
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).m;
                    o5 = ((api.android.view.View) o5).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
                    i4 = api.e.b.A;
                    i4 = api.y3.ColorExtensions.a(o5, i4);
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f$b.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).l;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f$b) o5).$init(o6);
                    ((api.N4.RVFastScroller) arg1).$init(o1, i3, i4, o5);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).n;
                    if (arg1 == null) { block = 24; continue; }
                case 11:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.H(arg1);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    api.kotlin.jvm.internal.Intrinsics.x(o7);
                    block = 14; continue;
                case 13:
                    o2 = arg1;
                case 14:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) o2).getLayoutManager();
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).n;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).onRestoreInstanceState(o1);
                case 16:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).i;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(arg1);
                    if (arg1 == null) { block = 24; continue; }
                case 17:
                    arg1 = ((api.androidx.navigation.NavController) arg1).getCurrentBackStackEntry();
                    if (arg1 == null) { block = 24; continue; }
                case 18:
                    arg1 = ((api.androidx.navigation.NavBackStackEntry) arg1).getSavedStateHandle();
                    if (arg1 == null) { block = 24; continue; }
                case 19:
                    o1 = "is_collapsing_view_collapsed";
                    arg1 = ((api.androidx.lifecycle.SavedStateHandle) arg1).get(o1);
                    o1 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o1);
                    if (iA1 == 0) { block = 24; continue; }
                case 20:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).l;
                    if (arg1 == null) { block = 22; continue; }
                case 21:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg1).setExpanded(i0, i0);
                case 22:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).o;
                    if (arg1 == null) { block = 24; continue; }
                case 23:
                    api.W4.VisibilityExtensions.c(arg1);
                case 24:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
