package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) */
public final class FiltersGroupFragment$m$d$a$b {
    /** LC5/b; */
    public Object e;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object j;
    /** Lkotlin/jvm/internal/E; */
    public Object k;
    /** Lkotlin/jvm/internal/G; */
    public Object l;

    /** <init>(LC5/b;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$action";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 8; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).j;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).k;
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).l;
                    o2 = ((api.android.view.View) o2).getContext();
                    o6 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o6);
                    i6 = api.e.l.a7;
                    o7 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(o3);
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c) arg1).k();
                    o8 = ((api.p1.FilterWithMeta) o8).a();
                    o7 = ((api.I2.FiltersGroupViewModel) o7).l(o8);
                    o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 1;
                    o1 = api.java.util.Arrays.copyOf(o7, i1);
                    o1 = ((api.android.content.Context) o2).getString(i6, o1);
                    i2 = 63;
                    o1 = api.androidx.core.text.HtmlCompat.fromHtml(o1, i2);
                case 7:
                    ((api.C5.OptionalHolder) o0).e(o1);
                    o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(o3);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c) arg1).k();
                    arg1 = ((api.I2.FiltersGroupViewModel) o0).r(arg1);
                    i0 = ((api.D.FilterRemovalResult) arg1).b();
                    ((api.kotlin.jvm.internal.Ref$E) o4).e = i0;
                    arg1 = ((api.D.FilterRemovalResult) arg1).a();
                    ((api.kotlin.jvm.internal.Ref$G) o5).e = arg1;
                case 8:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
