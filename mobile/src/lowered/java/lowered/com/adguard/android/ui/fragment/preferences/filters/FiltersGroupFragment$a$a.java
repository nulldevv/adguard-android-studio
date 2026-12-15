package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a) */
public final class FiltersGroupFragment$a$a {
    public int e;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object i;

    /** <init>(ILcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a) self).i = arg2;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i6 = 0, i7 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a$a) o2).$init(arg1);
        o3 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a$b) o3).$init(arg1);
        i6 = 4;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        o1 = arg1;
        o5 = arg2;
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.X(o1, o2, o3, o4, o5, i6, o7);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a) self).e;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
        iA1 = api.e.e.b2;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a) self).i;
        arg3 = api.X1.i.$allocate();
        ((api.X1.i) arg3).$init(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg3);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
