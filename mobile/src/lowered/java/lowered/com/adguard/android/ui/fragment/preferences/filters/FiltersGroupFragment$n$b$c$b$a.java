package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) */
public final class FiltersGroupFragment$n$b$c$b$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object j;
    /** LD4/j; */
    public Object k;
    /** Ly4/p; */
    public Object l;
    public int m;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object n;

    /** <init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LD4/j;Ly4/p;ILcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).n = arg7;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void a(Object arg1) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a.b(arg1);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "$inputView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = api.e.l.d8;
        i1 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(i0, i1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).j;
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o2).getTrimmedText();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = "";
                case 2:
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    ((api.kotlin.jvm.internal.Ref$G) o0).e = o1;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).k;
                    ((api.D4.DialogProgressAnimation$j) o0).stop();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).l;
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).m;
                    ((api.y4.SceneDialog$p) o0).e(i1);
                    block = 6; continue;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).n;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a) self).j;
                    o2 = api.X1.q.$allocate();
                    ((api.X1.q) o2).$init(o1);
                    ((api.android.view.View) o0).post(o2);
                case 6:
                    return;
            }
        }
    }
}
