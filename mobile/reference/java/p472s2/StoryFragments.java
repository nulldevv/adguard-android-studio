package p472s2;

import androidx.fragment.app.Fragment;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s2.s, reason: use source file name */
/* JADX INFO: compiled from: StoryFragments.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\" \u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m34209d2 = {"Ls2/q;", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "a", "(Ls2/q;)Ljava/lang/Class;", "fragment", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class StoryFragments {

    /* JADX INFO: renamed from: s2.s$a */
    /* JADX INFO: compiled from: StoryFragments.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39738a;

        static {
            int[] iArr = new int[Story.values().length];
            try {
                iArr[Story.BackgroundWork.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Story.UnlockAdvancedFeatures.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Story.MorePrivacyTools.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Story.WatchVideosAdFree.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Story.StatisticsAdsBlocked.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Story.StatisticsTrackersBlocked.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Story.StatisticsSavedData.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f39738a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Class<? extends Fragment> m37930a(Story story) {
        Intrinsics3.m34267g(story, "<this>");
        switch (a.f39738a[story.ordinal()]) {
            case 1:
                return BackgroundWorkStoryFragment.class;
            case 2:
                return UnlockAdvancedFeaturesStoryFragment.class;
            case 3:
                return MorePrivacyToolsStoryFragment.class;
            case 4:
                return WatchVideosAdFreeStoryFragment.class;
            case 5:
                return StatisticsAdsBlockedStoryFragment.class;
            case 6:
                return StatisticsTrackersBlockedStoryFragment.class;
            case 7:
                return StatisticsSavedDataStoryFragment.class;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
