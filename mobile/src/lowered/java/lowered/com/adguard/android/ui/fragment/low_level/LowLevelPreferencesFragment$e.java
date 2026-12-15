package lowered.com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesFragment.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) */
public final class LowLevelPreferencesFragment$e {
    /** Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Landroid/os/Parcelable; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;Landroid/view/View;Landroid/os/Parcelable;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "holder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).e;
                    o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.C(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.N4.RecyclerAssistant) o0).a();
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.I(o0, o1, arg1);
                    api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.H(o0, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.E(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o6 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).i;
                    o7 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).k;
                    o0 = api.h5.Animation.a;
                    i1 = api.e.f.x7;
                    o1 = ((api.android.view.View) o6).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o2 = arg1;
                    api.h5.Animation.p(o0, o1, o2, o3, i4, o5);
                    o0 = api.N4.RVFastScroller.$allocate();
                    o1 = ((api.android.view.View) o6).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i3 = api.e.b.z;
                    i1 = api.y3.ColorExtensions.a(o1, i3);
                    o3 = ((api.android.view.View) o6).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    i2 = api.e.b.A;
                    i2 = api.y3.ColorExtensions.a(o3, i2);
                    o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e$a) o3).$init(o7);
                    ((api.N4.RVFastScroller) o0).$init(arg1, i1, i2, o3);
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).j;
                    if (arg1 == null) { block = 13; continue; }
                case 5:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.E(arg1);
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getLayoutManager();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).j;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).onRestoreInstanceState(o0);
                case 8:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).e;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(arg1);
                    if (arg1 == null) { block = 13; continue; }
                case 9:
                    arg1 = ((api.androidx.navigation.NavController) arg1).getCurrentBackStackEntry();
                    if (arg1 == null) { block = 13; continue; }
                case 10:
                    arg1 = ((api.androidx.navigation.NavBackStackEntry) arg1).getSavedStateHandle();
                    if (arg1 == null) { block = 13; continue; }
                case 11:
                    o0 = "is_collapsing_view_collapsed";
                    arg1 = ((api.androidx.lifecycle.SavedStateHandle) arg1).get(o0);
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).k;
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg1).setExpanded(i0, i0);
                case 13:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
