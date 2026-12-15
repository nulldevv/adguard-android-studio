package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) */
public final class FiltersGroupFragment$n$c$b$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object j;
    /** Lkotlin/jvm/functions/Function2; */
    public Object k;
    /** Lkotlin/jvm/internal/G; */
    public Object l;

    /** <init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/G;Ly4/p;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/G;Ly4/p;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$filterInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$addFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "$checkBox";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    arg7 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg7 = bridge.Runtime.cast(arg7, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg7 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a$a) o0).$init(arg1, arg3);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg7).u(o0);
                    if (arg1 == null) { block = 12; continue; }
                case 3:
                    iA2 = api.N8.o.y(arg1);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    iA0 = api.e.l.c8;
                    iA2 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg7).y(iA0, iA2);
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    if (arg1 == null) { block = 12; continue; }
                case 6:
                    arg2 = ((api.kotlin.jvm.internal.Ref$G) arg2).e;
                    arg2 = bridge.Runtime.cast(arg2, api.D.FilterInfo.class);
                    if (arg2 == null) { block = 11; continue; }
                case 7:
                    ((api.D.FilterInfo) arg2).setTitle(arg1);
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg5).e;
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    iA0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg1).isChecked();
                    block = 10; continue;
                case 9:
                    iA0 = 0;
                    arg1 = null;
                case 10:
                    arg1 = api.java.lang.Boolean.valueOf(iA0);
                    ((api.kotlin.jvm.functions.Function2) arg4).invoke(arg2, arg1);
                case 11:
                    ((api.y4.DialogInterface) arg6).dismiss();
                case 12:
                    return;
            }
        }
    }

    /** b(LE4/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E4.ActButtons$i) arg1).c();
        i1 = api.e.l.g8;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).i;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).j;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).k;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).l;
        o0 = api.X1.s.$allocate();
        o2 = o0;
        ((api.X1.s) o2).$init(o3, o4, o5, o6, o7);
        ((api.E4.ActButtons$i) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$i.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
