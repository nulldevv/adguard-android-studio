package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) */
public final class FiltersFragment$e {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object l;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object m;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/A$a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e.c(arg1, arg2);
        return;
    }

    /** c(LI2/A$a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "$config";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o1 = api.g5.Navigation.a;
        o2 = ((api.android.view.View) arg2).getContext();
        arg2 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, arg2);
        o3 = ((api.I2.FiltersViewModel$a) arg1).a();
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        api.g5.Navigation.F(o1, o2, o3, o4, i5, i6, o7);
        return;
    }

    /** b(LC5/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "holder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.C5.OptionalHolder) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.FiltersViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).e;
                    o1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment.E(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.N4.RecyclerAssistant) o1).a();
                    return;
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).e;
                    o1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment.F(o1);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).e;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).l;
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    arg1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment.I(o2, o3, o1, arg1);
                    api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment.H(o2, arg1);
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).i;
                    i1 = api.e.f.E3;
                    arg1 = ((api.android.view.View) arg1).findViewById(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o1 = api.X1.h.$allocate();
                    ((api.X1.h) o1).$init(o0);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                case 8:
                    o2 = api.h5.Animation.a;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).j;
                    arg1 = "$preloader";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).k;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).l;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).m;
                    i4 = 3;
                    o4 = new api.android.view.View[i4];
                    i5 = 0;
                    o5 = null;
                    ((Object[]) o4)[i5] = arg1;
                    iA1 = 1;
                    ((Object[]) o4)[iA1] = o0;
                    iA1 = 2;
                    ((Object[]) o4)[iA1] = o1;
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    api.h5.Animation.q(o2, o3, o4, o5, i6, o7);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
