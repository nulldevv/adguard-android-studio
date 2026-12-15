package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) */
public final class FilterDetailsFragment$n$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object j;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.FilterDetailsViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.I2.FilterDetailsViewModel$a) o0).f();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).i;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
                    return;
                case 4:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).i;
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.J(o2);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    ((api.A2.TransitiveWarningHandler) o2).c();
                case 6:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).j;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).e;
                    api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.N(o2, o3, o4);
                    o2 = ((api.p1.FilterWithMeta) o1).a();
                    o4 = ((api.p1.Filter) o2).getLastTimeDownloaded();
                    if (o4 == null) { block = 9; continue; }
                case 7:
                    o3 = api.a3.DateFormatter.a;
                    o5 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.D();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).i;
                    o6 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.F(o2);
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = api.a3.DateFormatter.c(o3, o4, o5, o6, o7, i8, o9);
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    o3 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c.$allocate();
                    o4 = ((api.I2.FilterDetailsViewModel$a) o0).c();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c) o3).$init(o2, o4);
                    ((api.java.util.List) arg1).add(o3);
                case 9:
                    o2 = ((api.I2.FilterDetailsViewModel$a) o0).e();
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$d.$allocate();
                    o4 = ((api.I2.FilterDetailsViewModel$a) o0).c();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$d) o3).$init(i2, o4);
                    ((api.java.util.List) arg1).add(o3);
                case 11:
                    o2 = ((api.p1.FilterWithMeta) o1).a();
                    o2 = ((api.p1.Filter) o2).getHomepage();
                    o2 = api.x3.StringExtensions.e(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    o3 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$b.$allocate();
                    o4 = ((api.I2.FilterDetailsViewModel$a) o0).c();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$b) o3).$init(o2, o4);
                    ((api.java.util.List) arg1).add(o3);
                case 13:
                    o2 = ((api.p1.FilterWithMeta) o1).a();
                    o2 = ((api.p1.Filter) o2).getSubscriptionUrl();
                    if (o2 == null) { block = 16; continue; }
                case 14:
                    o2 = api.x3.StringExtensions.e(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    o3 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$e.$allocate();
                    o4 = ((api.I2.FilterDetailsViewModel$a) o0).c();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$e) o3).$init(o2, o4);
                    ((api.java.util.List) arg1).add(o3);
                case 16:
                    o2 = ((api.p1.FilterWithMeta) o1).a();
                    o2 = ((api.p1.Filter) o2).getGroup();
                    o3 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o2 != o3) { block = 18; continue; }
                case 17:
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a) self).i;
                    i4 = ((api.p1.FilterWithMeta) o1).b();
                    o1 = ((api.p1.FilterWithMeta) o1).c();
                    i1 = ((api.p1.FilterMeta) o1).c();
                    o5 = ((api.I2.FilterDetailsViewModel$a) o0).c();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h) o2).$init(o3, i4, i1, o5);
                    ((api.java.util.List) arg1).add(o2);
                case 18:
                    o1 = ((api.I2.FilterDetailsViewModel$a) o0).i();
                    o1 = api.x3.MapExtensions.b(o1);
                    if (o1 != null) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$f) o2).$init();
                    ((api.java.util.List) arg1).add(o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Map) o1).size();
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 21:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 23; continue; }
                case 22:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g.$allocate();
                    o5 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterTag.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.q1.LocalizationInfo.class);
                    o6 = ((api.I2.FilterDetailsViewModel$a) o0).c();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g) o4).$init(o5, o3, o6);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 21; continue;
                case 23:
                    ((api.java.util.List) arg1).addAll(o2);
                    return;
            }
        }
    }
}
