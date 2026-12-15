package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$u) */
public final class UserRulesFragment$u {
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;LX2/c$d;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u.c(arg1, arg2, arg3);
        return;
    }

    /** c(Landroid/view/View;LX2/c$d;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        arg3 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$configuration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        o0 = api.g5.Navigation.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, arg1);
        o2 = ((api.X2.UserRulesViewModel$d) arg2).getRedirectToKbLink();
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** b(LC5/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    o4 = "configurationHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o4);
                    o4 = ((api.C5.OptionalHolder) arg1).a();
                    o4 = bridge.Runtime.cast(o4, api.X2.UserRulesViewModel$d.class);
                    if (o4 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).e;
                    o6 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).i;
                    api.com.adguard.android.ui.fragment.protection.UserRulesFragment.Y(o5, o6, o1);
                    o5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).e;
                    o5 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.I(o5);
                    if (o5 == null) { block = 6; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.F(o1);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.X2.UserRulesViewModel$d) o4).getColorStrategy();
                    api.X4.ViewColorStrategyExtensions.g(o1, o2);
                case 5:
                    ((api.N4.RecyclerAssistant) o5).a();
                    return;
                case 6:
                    o5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).e;
                    o6 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).i;
                    o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.V(o5, o6, o1);
                    api.com.adguard.android.ui.fragment.protection.UserRulesFragment.R(o5, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).i;
                    i5 = api.e.f.x7;
                    o1 = ((api.android.view.View) o1).findViewById(i5);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    o5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).i;
                    i6 = api.e.f.E3;
                    o5 = ((api.android.view.View) o5).findViewById(i6);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.ImageView.class);
                    if (o5 == null) { block = 8; continue; }
                case 7:
                    o6 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).i;
                    o7 = api.d2.y.$allocate();
                    ((api.d2.y) o7).$init(o6, o4);
                    ((api.android.view.View) o5).setOnClickListener(o7);
                case 8:
                    o5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).i;
                    i6 = api.e.f.I5;
                    o5 = ((api.android.view.View) o5).findViewById(i6);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).e;
                    o5 = bridge.Runtime.cast(o5, api.android.widget.LinearLayout.class);
                    o7 = ((api.androidx.fragment.app.Fragment) o6).getLayoutInflater();
                    i8 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.G(o6, o4);
                    i9 = 0;
                    o9 = null;
                    o7 = ((api.android.view.LayoutInflater) o7).inflate(i8, o9);
                    i8 = api.e.f.V5;
                    o8 = ((api.android.view.View) o7).findViewById(i8);
                    o8 = bridge.Runtime.cast(o8, api.android.widget.ImageView.class);
                    api.com.adguard.android.ui.fragment.protection.UserRulesFragment.Q(o6, o8);
                    o8 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.F(o6);
                    if (o8 == null) { block = 10; continue; }
                case 9:
                    o9 = ((api.X2.UserRulesViewModel$d) o4).getColorStrategy();
                    api.X4.ViewColorStrategyExtensions.g(o8, o9);
                case 10:
                    i8 = api.e.f.z9;
                    o8 = ((api.android.view.View) o7).findViewById(i8);
                    o8 = bridge.Runtime.cast(o8, api.android.widget.TextView.class);
                    if (o8 == null) { block = 12; continue; }
                case 11:
                    i6 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.M(o6, o4);
                    ((api.android.widget.TextView) o8).setText(i6);
                case 12:
                    ((api.android.view.ViewGroup) o5).addView(o7);
                    o5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).i;
                    i6 = api.e.f.l2;
                    o5 = ((api.android.view.View) o5).findViewById(i6);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.TextView.class);
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    o6 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).e;
                    i4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.M(o6, o4);
                    ((api.android.widget.TextView) o5).setText(i4);
                case 14:
                    o6 = api.h5.Animation.a;
                    o7 = new api.android.view.View[i3];
                    ((Object[]) o7)[i2] = o1;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).j;
                    o5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).k;
                    i8 = 2;
                    o9 = new api.android.view.View[i8];
                    ((Object[]) o9)[i2] = o4;
                    ((Object[]) o9)[i3] = o5;
                    o11 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u$a) o11).$init(o1);
                    i12 = 10;
                    i13 = 0;
                    o13 = null;
                    i8 = 0;
                    o8 = null;
                    i10 = 0;
                    o10 = null;
                    api.h5.Animation.r(o6, o7, i8, o9, i10, o11, i12, o13);
                    o14 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o15 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).k;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).e;
                    o16 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.J(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).l;
                    o2 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i3 = api.e.f.z9;
                    o4 = api.java.lang.Integer.valueOf(i3);
                    i3 = api.e.f.V5;
                    o5 = api.java.lang.Integer.valueOf(i3);
                    i3 = api.e.f.m9;
                    o6 = api.java.lang.Integer.valueOf(i3);
                    i3 = api.e.f.A6;
                    o7 = api.java.lang.Integer.valueOf(i3);
                    i3 = api.e.f.X2;
                    o8 = api.java.lang.Integer.valueOf(i3);
                    i3 = api.e.f.z8;
                    o9 = api.java.lang.Integer.valueOf(i3);
                    o3 = new api.java.lang.Integer[] {(api.java.lang.Integer) o4, (api.java.lang.Integer) o5, (api.java.lang.Integer) o6, (api.java.lang.Integer) o7, (api.java.lang.Integer) o8, (api.java.lang.Integer) o9};
                    o3 = api.f7.q.p(o3);
                    o3 = api.e7.Tuples$t.a(o2, o3);
                    o18 = api.f7.L.e(o3);
                    i3 = api.e.f.k2;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i4 = api.e.f.l2;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o3 = new api.java.lang.Integer[] {(api.java.lang.Integer) o3, (api.java.lang.Integer) o4};
                    o3 = api.f7.q.p(o3);
                    o2 = api.e7.Tuples$t.a(o2, o3);
                    o19 = api.f7.L.e(o2);
                    o17 = o1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o14).a(o15, o16, o17, o18, o19);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
