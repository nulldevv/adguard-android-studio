package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) */
public final class QuickActionsFragment$g {
    /** Landroid/widget/ImageView; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment; */
    public Object i;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object k;
    public String l;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object m;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object o;
    /** Landroid/widget/TextView; */
    public Object p;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object q;

    /** <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/widget/TextView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).p = arg9;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).q = arg10;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    o1 = ((api.C5.OptionalHolder) arg1).a();
                    o1 = bridge.Runtime.cast(o1, api.I2.QuickActionsViewModel$e.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.I2.QuickActionsViewModel$e) o1).e();
                    block = 3; continue;
                case 2:
                    i1 = i0;
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).e;
                    o3 = "$icon";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = ((api.C5.OptionalHolder) arg1).a();
                    o3 = bridge.Runtime.cast(o3, api.I2.QuickActionsViewModel$e.class);
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.I2.QuickActionsViewModel$e) o3).d();
                    block = 6; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    api.X4.ViewColorStrategyExtensions.g(o2, o3);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).i;
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.G(o2);
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).p;
                    ((api.N4.RecyclerAssistant) o2).a();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.N(arg1, o0, i1);
                    return;
                case 8:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).i;
                    api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.P(o2, arg1);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).j;
                    o4 = "$recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).k;
                    o5 = "$search";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    arg1 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.O(o2, o3, o4, arg1);
                    api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.M(o2, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).l;
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).k;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o2).setText(arg1);
                case 10:
                    o3 = api.h5.Animation.a;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).m;
                    arg1 = "$preloader";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).n;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).j;
                    o5 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).o;
                    i6 = 3;
                    o6 = new api.android.view.View[i6];
                    ((Object[]) o6)[i0] = arg1;
                    iA1 = 1;
                    ((Object[]) o6)[iA1] = o2;
                    iA1 = 2;
                    ((Object[]) o6)[iA1] = o5;
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    iA1 = 0;
                    arg1 = null;
                    o5 = o6;
                    o6 = arg1;
                    api.h5.Animation.q(o3, o4, o5, o6, i7, o8);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).p;
                    o2 = "$counter";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.N(arg1, o0, i1);
                    o3 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).o;
                    o5 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).k;
                    o6 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).q;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i0 = api.e.f.z9;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.V5;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.m9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i7 = api.e.f.w8;
                    o7 = api.java.lang.Integer.valueOf(i7);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o7};
                    o0 = api.f7.q.p(o0);
                    o0 = api.e7.Tuples$t.a(arg1, o0);
                    o7 = api.f7.L.e(o0);
                    i0 = api.e.f.k2;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1};
                    o0 = api.f7.q.p(o0);
                    arg1 = api.e7.Tuples$t.a(arg1, o0);
                    o8 = api.f7.L.e(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o3).a(o4, o5, o6, o7, o8);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
