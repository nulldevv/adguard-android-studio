package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) */
public final class AppRulesFragment$l {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment; */
    public Object e;
    /** Landroid/widget/ImageView; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).e;
                    api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.O(o0, arg1);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = api.e.e.d0;
                    ((api.android.widget.ImageView) o0).setImageResource(i1);
                    o1 = ((api.C5.Holder) arg1).a();
                    o1 = bridge.Runtime.cast(o1, api.I2.FirewallAppRulesViewModel$f.class);
                    o1 = ((api.I2.FirewallAppRulesViewModel$f) o1).getColorStrategy();
                    api.X4.ViewColorStrategyExtensions.g(o0, o1);
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.C(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.N4.RecyclerAssistant) o0).a();
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.N(o0, arg1);
                    api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.L(o0, arg1);
                    o1 = api.h5.Animation.a;
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.E(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = "preloader";
                    api.kotlin.jvm.internal.Intrinsics.x(arg1);
                    o2 = o0;
                    block = 7; continue;
                case 6:
                    o2 = arg1;
                case 7:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.F(arg1);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    arg1 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(arg1);
                    block = 10; continue;
                case 9:
                    o0 = arg1;
                case 10:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).j;
                    i3 = 2;
                    o3 = new api.android.view.View[i3];
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o3)[i4] = o0;
                    i0 = 1;
                    ((Object[]) o3)[i0] = arg1;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.h5.Animation.q(o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.Holder.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
