package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) */
public final class FilterDetailsFragment$i$a {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment; */
    public Object e;
    /** LI2/x$b; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;LI2/x$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.K(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) self).i;
                    o1 = ((api.I2.FilterDetailsViewModel$b) o1).a();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    i3 = ((api.p1.FilterWithMeta) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    ((api.I2.FilterDetailsViewModel) o0).k(o2);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) self).i;
                    i1 = (o0 instanceof api.I2.FilterDetailsViewModel$b$a ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.K(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) self).i;
                    o1 = ((api.I2.FilterDetailsViewModel$b) o1).b();
                    ((api.I2.FilterDetailsViewModel) o0).j(o1);
                    block = 7; continue;
                case 5:
                    i0 = (o0 instanceof api.I2.FilterDetailsViewModel$b$b ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.K(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a) self).i;
                    o1 = ((api.I2.FilterDetailsViewModel$b) o1).b();
                    i2 = 1;
                    ((api.I2.FilterDetailsViewModel) o0).l(o1, i2);
                case 7:
                    return;
            }
        }
    }
}
