package lowered.com.adguard.android.ui.fragment.statistics;

/** RecentActivityFragment.kt (com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j$a) */
public final class RecentActivityFragment$j$a {
    /** LC5/c; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment; */
    public Object i;

    /** <init>(LC5/c;Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o14 = null, o15 = null, o17 = null;
        int i3 = 0, i13 = 0, i14 = 0, i16 = 0;
        long l5 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j$a) o0).e;
                    o2 = ((api.C5.WeakHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.V2.RecentActivityViewModel$g.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.V2.RecentActivityViewModel$g) o2).getEventsToShow();
                    o2 = api.x3.CollectionExtensions.b(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 == null) { block = 6; continue; }
                case 3:
                    o15 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j$a) o0).i;
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.V2.RecentActivityViewModel$i.class);
                    o14 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b.$allocate();
                    l5 = ((api.V2.RecentActivityViewModel$i) o3).getEventId();
                    o7 = ((api.V2.RecentActivityViewModel$i) o3).getPackageName();
                    o8 = ((api.V2.RecentActivityViewModel$i) o3).getTitle();
                    o9 = ((api.V2.RecentActivityViewModel$i) o3).getSummary();
                    o10 = ((api.V2.RecentActivityViewModel$i) o3).getViewState();
                    l11 = ((api.V2.RecentActivityViewModel$i) o3).getStartedTime();
                    i13 = ((api.V2.RecentActivityViewModel$i) o3).getHighContrastTheme();
                    i16 = ((api.V2.RecentActivityViewModel$i) o3).isFailed2();
                    o3 = o14;
                    o4 = o15;
                    o17 = o2;
                    o2 = o14;
                    i14 = i16;
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) o3).$init(o4, l5, o7, o8, o9, o10, l11, i13, i14);
                    ((api.java.util.List) o1).add(o2);
                    o2 = o17;
                    block = 4; continue;
                case 6:
                    o2 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$c.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j$a) o0).i;
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$c) o2).$init(o3);
                    ((api.java.util.List) o1).add(o2);
                case 7:
                    return;
            }
        }
    }
}
