package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b) */
public final class FiltersGroupFragment$n$b$b {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;
    public String j;

    /** <init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b.c(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$textSetter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    iA4 = (arg4 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg4 = bridge.Runtime.cast(arg4, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    block = 3; continue;
                case 2:
                    arg4 = o0;
                case 3:
                    if (arg4 == null) { block = 7; continue; }
                case 4:
                    iA4 = api.e.l.b8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg4).setHint(iA4);
                    iA4 = api.e.l.e8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg4).setLabelText(iA4);
                    arg5 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b$a) arg5).$init(arg4);
                    ((api.kotlin.jvm.internal.Ref$G) arg2).e = arg5;
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg4).setText(arg3);
                case 6:
                    o0 = arg4;
                case 7:
                    ((api.kotlin.jvm.internal.Ref$G) arg1).e = o0;
                    return;
            }
        }
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b) self).i;
        o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b) self).j;
        o3 = api.X1.n.$allocate();
        ((api.X1.n) o3).$init(o0, o1, o2);
        ((api.E4.ActViewConfiguration$e) arg1).a(o3);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
