package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c */
public final class FiltersGroupFragment$m$d$a$c {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object i;
    /** Lkotlin/jvm/internal/E; */
    public Object j;
    /** Lkotlin/jvm/internal/G; */
    public Object k;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$undo";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c) self).j;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c) self).k;
                    ((api.C5.b) o0).d();
                    o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c) arg1).k();
                    i1 = ((api.kotlin.jvm.internal.E) o2).e;
                    o2 = ((api.kotlin.jvm.internal.G) o3).e;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.I2.z) o0).g(arg1, i1, o2);
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.S.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
