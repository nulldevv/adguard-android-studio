package lowered.s2;

/** DefaultStoriesGroupMapper.kt (s2.d) */
public final class DefaultStoriesGroupMapper {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object self, Object strategies) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "strategies";
                    api.kotlin.jvm.internal.Intrinsics.g(strategies, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(strategies, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    strategies = ((api.java.lang.Iterable) strategies).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) strategies).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) strategies).next();
                    o1 = bridge.Runtime.cast(o1, api.s2.StoriesStrategy.class);
                    o2 = api.s2.DefaultStoriesGroupMapper$a.a;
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
                    strategies = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) strategies).$init();
                    throw (Throwable) strategies;
                case 4:
                    o1 = api.s2.Story.StatisticsSavedData;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 5:
                    o1 = api.s2.Story.StatisticsTrackersBlocked;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 6:
                    o1 = api.s2.Story.StatisticsAdsBlocked;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 7:
                    o1 = api.s2.Story.WatchVideosAdFree;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 8:
                    o1 = api.s2.Story.MorePrivacyTools;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 9:
                    o1 = api.s2.Story.UnlockAdvancedFeatures;
                    o1 = api.f7.q.e(o1);
                    block = 11; continue;
                case 10:
                    o1 = api.s2.Story.BackgroundWork;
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
