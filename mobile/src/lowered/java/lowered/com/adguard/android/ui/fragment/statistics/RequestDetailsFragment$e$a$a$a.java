package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a) */
public final class RequestDetailsFragment$e$a$a$a {
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment; */
    public Object e;
    /** LT2/c; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a) self).e;
                    i1 = api.e.f.z;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    api.Z4.NavigationFragment.p(o0, i1, o2, i3, o2);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.x(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.M(o0);
                    o2 = ((api.m3.Threading) o0).getBackground();
                    o0 = api.l2.AddFilterRuleFragmentSetUpEvent.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    i3 = 1;
                    o5 = new api.kotlin.reflect.KClass[i3];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o5)[i3] = o0;
                    o10 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a$a.e;
                    i11 = 240;
                    i12 = 0;
                    o12 = null;
                    l3 = 1000L;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o0 = api.m3.ChannelExtensions.b(o1, o2, l3, o5, o6, i7, i8, o9, o10, i11, o12);
                    o0 = bridge.Runtime.cast(o0, api.l2.AddFilterRuleFragmentSetUpEvent.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a) self).i;
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.x(o0);
                    o2 = api.l2.FilterRuleActionSentEvent.$allocate();
                    ((api.l2.FilterRuleActionSentEvent) o2).$init(o1);
                    o1 = api.l2.FilterRuleActionSentEvent.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.m3.Bus$e) o0).a(o1, o2);
                case 2:
                    return;
            }
        }
    }
}
