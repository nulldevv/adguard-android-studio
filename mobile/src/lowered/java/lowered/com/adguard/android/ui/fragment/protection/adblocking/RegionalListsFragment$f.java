package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) */
public final class RegionalListsFragment$f {
    /** Landroid/widget/ImageView; */
    public Object e;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object l;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object o;

    /** <init>(Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).o = arg8;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.C5.OptionalHolder) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.RegionalListsViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).e;
                    o2 = "$icon";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.I2.RegionalListsViewModel$a) o0).b();
                    api.X4.ViewColorStrategyExtensions.g(o1, o2);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).i;
                    o2 = "$mainSwitch";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.I2.RegionalListsViewModel$a) o0).b();
                    api.X4.ViewColorStrategyExtensions.h(o1, o2);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).i;
                    o2 = ((api.I2.RegionalListsViewModel$a) o0).b();
                    i3 = api.e.e.z1;
                    i4 = api.e.e.A1;
                    api.X4.ViewColorStrategyExtensions.i(o1, o2, i3, i4);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).i;
                    i0 = ((api.I2.RegionalListsViewModel$a) o0).c();
                    o2 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f$a.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).j;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).k;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f$a) o2).$init(o3, o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o1).w(i0, o2);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).j;
                    o0 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.D(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.N4.RecyclerAssistant) o0).a();
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).j;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).k;
                    api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.K(o0, o1, arg1);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).j;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).l;
                    o2 = "$recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    arg1 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.J(o0, o1, arg1);
                    api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.I(o0, arg1);
                    arg1 = api.h5.Animation.a;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).m;
                    o1 = "$preloader";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).l;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).n;
                    i3 = 2;
                    o3 = new api.android.view.View[i3];
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o3)[i4] = o1;
                    i1 = 1;
                    ((Object[]) o3)[i1] = o2;
                    o1 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f$b.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).m;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f$b) o1).$init(o2);
                    ((api.h5.Animation) arg1).n(o0, o3, o1);
                    o4 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o5 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).n;
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).j;
                    o6 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.E(arg1);
                    o7 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).o;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i0 = api.e.f.z9;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.V5;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.m9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.w8;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o0 = api.f7.q.p(o0);
                    o0 = api.e7.Tuples$t.a(arg1, o0);
                    o8 = api.f7.L.e(o0);
                    i0 = api.e.f.k2;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1};
                    o0 = api.f7.q.p(o0);
                    arg1 = api.e7.Tuples$t.a(arg1, o0);
                    o9 = api.f7.L.e(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o4).a(o5, o6, o7, o8, o9);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
