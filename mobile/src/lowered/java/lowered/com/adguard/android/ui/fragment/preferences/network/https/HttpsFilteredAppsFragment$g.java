package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) */
public final class HttpsFilteredAppsFragment$g {
    /** Landroid/widget/ImageView; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;
    /** Landroid/widget/ImageView; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object l;
    /** Landroid/view/ViewGroup; */
    public Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object n;
    /** Landroid/view/View; */
    public Object o;

    /** <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Landroid/view/View;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/view/ViewGroup;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) self).o = arg8;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "configurationHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.C5.OptionalHolder) arg1).a();
                    o2 = bridge.Runtime.cast(o2, api.S2.HttpsFilteredAppsViewModel$g.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).e;
                    o4 = "$icon";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o2 = ((api.S2.HttpsFilteredAppsViewModel$g) o2).c();
                    api.X4.ViewColorStrategyExtensions.g(o3, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).i;
                    api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.Q(o2, o1);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).i;
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.H(o2);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.N4.RecyclerAssistant) o2).a();
                    return;
                case 4:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.P(o2, o1);
                    api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.N(o2, o1);
                    o1 = api.h5.Animation.a;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).i;
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.G(o2);
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = "preloader";
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o2 = o3;
                case 6:
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).i;
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.I(o4);
                    o5 = "recyclerView";
                    if (o4 != null) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.x(o5);
                    o4 = o3;
                case 8:
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).j;
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).k;
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).l;
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).m;
                    i10 = 5;
                    o10 = new api.android.view.View[i10];
                    i11 = 0;
                    o11 = null;
                    ((Object[]) o10)[i11] = o4;
                    i4 = 1;
                    ((Object[]) o10)[i4] = o6;
                    i4 = 2;
                    ((Object[]) o10)[i4] = o7;
                    i4 = 3;
                    ((Object[]) o10)[i4] = o8;
                    i4 = 4;
                    ((Object[]) o10)[i4] = o9;
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g$a) o4).$init(o6, o7);
                    ((api.h5.Animation) o1).n(o2, o10, o4);
                    o11 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).l;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.J(o1);
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = "searchView";
                    api.kotlin.jvm.internal.Intrinsics.x(o1);
                    o13 = o3;
                    block = 11; continue;
                case 10:
                    o13 = o1;
                case 11:
                    o14 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).n;
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i2 = api.e.f.z9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i4 = api.e.f.V5;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i6 = api.e.f.w8;
                    o6 = api.java.lang.Integer.valueOf(i6);
                    i7 = api.e.f.m9;
                    o7 = api.java.lang.Integer.valueOf(i7);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o4, (api.java.lang.Integer) o6, (api.java.lang.Integer) o7};
                    o2 = api.f7.q.p(o2);
                    o2 = api.e7.Tuples$t.a(o1, o2);
                    o15 = api.f7.L.e(o2);
                    i2 = api.e.f.k2;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i4 = api.e.f.l2;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o4};
                    o2 = api.f7.q.p(o2);
                    o1 = api.e7.Tuples$t.a(o1, o2);
                    o16 = api.f7.L.e(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o11).a(o12, o13, o14, o15, o16);
                    o1 = api.N4.RVFastScroller.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).i;
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.I(o2);
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    api.kotlin.jvm.internal.Intrinsics.x(o5);
                    block = 14; continue;
                case 13:
                    o3 = o2;
                case 14:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).o;
                    o2 = ((api.android.view.View) o2).getContext();
                    o4 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    i5 = api.e.b.z;
                    i2 = api.y3.ColorExtensions.a(o2, i5);
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).o;
                    o5 = ((api.android.view.View) o5).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
                    i4 = api.e.b.A;
                    i4 = api.y3.ColorExtensions.a(o5, i4);
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g$b.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).l;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g$b) o5).$init(o6);
                    ((api.N4.RVFastScroller) o1).$init(o3, i2, i4, o5);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
