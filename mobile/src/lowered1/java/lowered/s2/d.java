package lowered.s2;

/** s2.d */
public final class d {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "strategies";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.s2.n.class);
                    o2 = api.s2.d$a.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    switch (i1) {
                        case 1: block = 10; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                    }
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    o1 = api.s2.q.StatisticsSavedData;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 5:
                    o1 = api.s2.q.StatisticsTrackersBlocked;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 6:
                    o1 = api.s2.q.StatisticsAdsBlocked;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 7:
                    o1 = api.s2.q.WatchVideosAdFree;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 8:
                    o1 = api.s2.q.MorePrivacyTools;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 9:
                    o1 = api.s2.q.UnlockAdvancedFeatures;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 10:
                    o1 = api.s2.q.BackgroundWork;
                    o1 = api.f7.q.e(o1);
                case 11:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 12:
                    return o0;
            }
        }
    }
}
