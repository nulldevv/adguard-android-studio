package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) */
public final class FiltersGroupFragment$n$b$c$b {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object i;
    /** Lkotlin/jvm/internal/G; */
    public Object j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    public int l;

    /** <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;ILy4/p;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;ILy4/p;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$filterInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$getFilterInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o0 = "progress";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).getTrimmedText();
                    o0 = "";
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    i1 = 1;
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = api.e.l.c8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).y(iA0, i1);
                    return;
                case 4:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).getTrimmedText();
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = arg1;
                case 7:
                    iA0 = api.android.webkit.URLUtil.isValidUrl(o0);
                    if (iA0 != 0) { block = 9; continue; }
                case 8:
                    iA0 = api.e.l.d8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).y(iA0, i1);
                    return;
                case 9:
                    ((api.D4.DialogProgressAnimation$j) arg7).start();
                    arg1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.C(arg2);
                    arg1 = ((api.m3.Threading) arg1).getBackground();
                    o8 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a.$allocate();
                    o0 = o8;
                    o1 = arg3;
                    o2 = arg4;
                    o4 = arg7;
                    o5 = arg6;
                    i6 = arg5;
                    o7 = arg2;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) o0).$init(o1, o2, o3, o4, o5, i6, o7);
                    ((api.m3.WorkExecutor$P) arg1).d(o8);
                    return;
            }
        }
    }

    /** b(LE4/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i7 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E4.ActButtons$i) arg1).c();
        i1 = api.e.l.a8;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).i;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).j;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).k;
        i7 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).l;
        o0 = api.X1.p.$allocate();
        o2 = o0;
        ((api.X1.p) o2).$init(o3, o4, o5, o6, i7);
        ((api.E4.ActButtons$i) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$i.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
