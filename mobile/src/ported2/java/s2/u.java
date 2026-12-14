package s2;

/** StoryPageRefs.kt */
public final class u {
    public static final s2.u a;
    public static final java.util.Map b;

    static {
        s2.u item = new s2.u();
        a = item;
        Class type = s2.c.class;
        String text = type.getName();
        z.e item2 = z.e.StayAlwaysProtectedStory;
        e7.n item3 = e7.t.a((Object) text, (Object) item2);
        Class type2 = s2.w.class;
        String text2 = type2.getName();
        z.e item4 = z.e.UnlockAdvancedFeaturesStory;
        e7.n item5 = e7.t.a((Object) text2, (Object) item4);
        Class type3 = s2.f.class;
        String text3 = type3.getName();
        z.e item6 = z.e.CrossPromoStoryModal;
        e7.n item7 = e7.t.a((Object) text3, (Object) item6);
        Class type4 = s2.y.class;
        String text4 = type4.getName();
        z.e item8 = z.e.WatchVideosAdFreeStory;
        e7.n item9 = e7.t.a((Object) text4, (Object) item8);
        Class type5 = s2.h.class;
        String text5 = type5.getName();
        z.e item10 = z.e.StatisticsAdsBlockedStory;
        e7.n item11 = e7.t.a((Object) text5, (Object) item10);
        Class type6 = s2.l.class;
        String text6 = type6.getName();
        z.e item12 = z.e.StatisticsTrackersBlockedStory;
        e7.n item13 = e7.t.a((Object) text6, (Object) item12);
        Class type7 = s2.j.class;
        String text7 = type7.getName();
        z.e item14 = z.e.StatisticsSavedDataStory;
        e7.n item15 = e7.t.a((Object) text7, (Object) item14);
        e7.n[] array = new e7.n[] {item3, item5, item7, item9, item11, item13, item15};
        java.util.Map map = f7.L.k(array);
        b = map;
    }

    public u() {}

    public final J3.k a(String pageKey) {
        kotlin.jvm.internal.p.g((Object) pageKey, "pageKey");
        java.util.Map map = s2.u.b;
        Object object = map.get((Object) pageKey);
        return (J3.k) object;
    }
}
