package p472s2;

import java.util.Map;
import p094J3.EventRefPage;
import p323e7.Tuples3;
import p334f7.Maps2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s2.u, reason: use source file name */
/* JADX INFO: compiled from: StoryPageRefs.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"Ls2/u;", "", "<init>", "()V", "", "pageKey", "LJ3/k;", "a", "(Ljava/lang/String;)LJ3/k;", "", "b", "Ljava/util/Map;", "refs", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StoryPageRefs {

    /* JADX INFO: renamed from: a */
    public static final StoryPageRefs f39739a = new StoryPageRefs();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map<String, EventRefPage> refs = Maps2.m28281k(Tuples3.m27680a(BackgroundWorkStoryFragment.class.getName(), EventRefererPage.StayAlwaysProtectedStory), Tuples3.m27680a(UnlockAdvancedFeaturesStoryFragment.class.getName(), EventRefererPage.UnlockAdvancedFeaturesStory), Tuples3.m27680a(MorePrivacyToolsStoryFragment.class.getName(), EventRefererPage.CrossPromoStoryModal), Tuples3.m27680a(WatchVideosAdFreeStoryFragment.class.getName(), EventRefererPage.WatchVideosAdFreeStory), Tuples3.m27680a(StatisticsAdsBlockedStoryFragment.class.getName(), EventRefererPage.StatisticsAdsBlockedStory), Tuples3.m27680a(StatisticsTrackersBlockedStoryFragment.class.getName(), EventRefererPage.StatisticsTrackersBlockedStory), Tuples3.m27680a(StatisticsSavedDataStoryFragment.class.getName(), EventRefererPage.StatisticsSavedDataStory));

    /* JADX INFO: renamed from: a */
    public final EventRefPage m37934a(String pageKey) {
        Intrinsics3.m34267g(pageKey, "pageKey");
        return refs.get(pageKey);
    }
}
