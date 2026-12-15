package lowered.com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt (com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) */
public final class PreferencesFragment$r {
    /** Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment; */
    public Object e;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object l;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object m;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "holder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment.A(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).j;
                    ((api.N4.RecyclerAssistant) o0).a();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$b) arg1).c();
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).i;
                    o2 = "$recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    arg1 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment.K(o0, o1, arg1);
                    api.com.adguard.android.ui.fragment.preferences.PreferencesFragment.H(o0, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).j;
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$b) arg1).c();
                    arg1 = api.N4.RVFastScroller.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).i;
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).k;
                    o1 = ((api.android.view.View) o1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i3 = api.e.b.z;
                    i1 = api.y3.ColorExtensions.a(o1, i3);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).k;
                    o3 = ((api.android.view.View) o3).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    i2 = api.e.b.A;
                    i2 = api.y3.ColorExtensions.a(o3, i2);
                    o3 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r$a.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).m;
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r$a) o3).$init(o4);
                    ((api.N4.RVFastScroller) arg1).$init(o0, i1, i2, o3);
                    o5 = api.h5.Animation.a;
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).l;
                    arg1 = "$preloader";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).m;
                    i1 = 2;
                    o7 = new api.android.view.View[i1];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o7)[i1] = arg1;
                    iA1 = 1;
                    ((Object[]) o7)[iA1] = o0;
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    api.h5.Animation.q(o5, o6, o7, o8, i9, o10);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
