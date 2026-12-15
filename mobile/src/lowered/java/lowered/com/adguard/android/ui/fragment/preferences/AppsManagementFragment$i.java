package lowered.com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt (com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) */
public final class AppsManagementFragment$i {
    /** Landroid/widget/ImageView; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;
    /** Landroid/widget/ImageView; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object l;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object m;
    /** Landroid/os/Parcelable; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object o;

    /** <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroid/view/View;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/os/Parcelable;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).o = arg8;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i4 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "configurationHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    o1 = ((api.C5.OptionalHolder) arg1).a();
                    o1 = bridge.Runtime.cast(o1, api.I2.AppsManagementViewModel$e.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).e;
                    o3 = "$icon";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o1 = ((api.I2.AppsManagementViewModel$e) o1).c();
                    api.X4.ViewColorStrategyExtensions.g(o2, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).j;
                    api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.c0(o1, o2, arg1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.R(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.A2.TransitiveWarningHandler) o1).c();
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.N(o1);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    ((api.N4.RecyclerAssistant) o1).a();
                    return;
                case 6:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.O(o1);
                    if (o1 == null) { block = 18; continue; }
                case 7:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).l;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).k;
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).m;
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).j;
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).n;
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).o;
                    o9 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.b0(o2, arg1, o1);
                    api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.V(o2, o9);
                    o9 = api.h5.Animation.a;
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    i10 = 3;
                    o10 = new api.android.view.View[i10];
                    ((Object[]) o10)[i0] = o1;
                    i11 = 1;
                    ((Object[]) o10)[i11] = o4;
                    i11 = 2;
                    ((Object[]) o10)[i11] = o5;
                    o11 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i$a) o11).$init(o4);
                    ((api.h5.Animation) o9).n(o3, o10, o11);
                    o3 = api.N4.RVFastScroller.$allocate();
                    o4 = ((api.android.view.View) o6).getContext();
                    o9 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o9);
                    i10 = api.e.b.z;
                    i4 = api.y3.ColorExtensions.a(o4, i10);
                    o6 = ((api.android.view.View) o6).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o9);
                    i9 = api.e.b.A;
                    i6 = api.y3.ColorExtensions.a(o6, i9);
                    o9 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i$b) o9).$init(o5);
                    ((api.N4.RVFastScroller) o3).$init(o1, i4, i6, o9);
                    if (o7 == null) { block = 18; continue; }
                case 8:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).getLayoutManager();
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).onRestoreInstanceState(o7);
                case 10:
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(o2);
                    if (o1 == null) { block = 18; continue; }
                case 11:
                    o1 = ((api.androidx.navigation.NavController) o1).getCurrentBackStackEntry();
                    if (o1 == null) { block = 18; continue; }
                case 12:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getSavedStateHandle();
                    if (o1 == null) { block = 18; continue; }
                case 13:
                    o2 = "is_collapsing_view_collapsed";
                    o1 = ((api.androidx.lifecycle.SavedStateHandle) o1).get(o2);
                    o2 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 18; continue; }
                case 14:
                    if (o5 == null) { block = 16; continue; }
                case 15:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o5).setExpanded(i0, i0);
                case 16:
                    if (o8 == null) { block = 18; continue; }
                case 17:
                    api.W4.VisibilityExtensions.c(o8);
                case 18:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).i;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).k;
                    o2 = "$option";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.a0(o0, o1, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
