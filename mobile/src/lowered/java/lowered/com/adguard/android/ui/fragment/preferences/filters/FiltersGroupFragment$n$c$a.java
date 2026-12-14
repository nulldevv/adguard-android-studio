package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a */
public final class FiltersGroupFragment$n$c$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;
    /** Lkotlin/jvm/internal/G; */
    public Object j;

    /** <init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a.c(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$checkBox";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "$filterInfo";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "v";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    iA4 = api.e.f.d6;
                    arg5 = ((api.android.view.View) arg4).findViewById(iA4);
                    o0 = arg5;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    arg3 = ((api.kotlin.jvm.internal.G) arg3).e;
                    arg3 = bridge.Runtime.cast(arg3, api.D.a.class);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.D.a) arg3).c();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(arg3);
                case 2:
                    ((api.kotlin.jvm.internal.G) arg1).e = arg5;
                    iA0 = api.e.f.b2;
                    arg1 = ((api.android.view.View) arg4).findViewById(iA0);
                    ((api.kotlin.jvm.internal.G) arg2).e = arg1;
                    return;
            }
        }
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a) self).i;
        o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a) self).j;
        o3 = api.X1.r.$allocate();
        ((api.X1.r) o3).$init(o0, o1, o2);
        ((api.E4.e) arg1).a(o3);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.e.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
