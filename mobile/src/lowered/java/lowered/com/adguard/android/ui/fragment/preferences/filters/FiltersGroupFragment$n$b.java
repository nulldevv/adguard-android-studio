package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) */
public final class FiltersGroupFragment$n$b {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;
    public String j;
    /** Lkotlin/jvm/internal/G; */
    public Object k;
    /** Lkotlin/jvm/functions/Function1; */
    public Object l;
    public int m;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i6 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o2 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o2).$init();
        o0 = ((api.F4.DefaultActPackager) arg1).j();
        i1 = api.e.l.j8;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.F4.DefaultActPackager) arg1).h();
        o1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$a.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).e;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$a) o1).$init(o3);
        ((api.C4.MessageViewPackager$f) o0).j(o1);
        i0 = api.e.g.E;
        o1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).i;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).j;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b) o1).$init(o2, o3, o4);
        ((api.F4.DefaultActPackager) arg1).e(i0, o1);
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).k;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).l;
        i6 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).m;
        o1 = o0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c) o1).$init(o2, o3, o4, o5, i6);
        ((api.F4.DefaultActPackager) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
