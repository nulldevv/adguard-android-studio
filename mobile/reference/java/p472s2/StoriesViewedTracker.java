package p472s2;

import com.adguard.android.model.Card;
import java.util.List;
import p323e7.NoWhenBranchMatchedException;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s2.o, reason: use source file name */
/* JADX INFO: compiled from: StoriesViewedTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Ls2/o;", "", "", "Ls2/n;", "strategies", "", "pageCounts", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "groupIndex", "pageIndex", "Lcom/adguard/android/model/Card;", "a", "(II)Lcom/adguard/android/model/Card;", "b", "(Ls2/n;)Lcom/adguard/android/model/Card;", "Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StoriesViewedTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<StoriesStrategy> strategies;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<Integer> pageCounts;

    /* JADX INFO: renamed from: s2.o$a */
    /* JADX INFO: compiled from: StoriesViewedTracker.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39720a;

        static {
            int[] iArr = new int[StoriesStrategy.values().length];
            try {
                iArr[StoriesStrategy.BackgroundWork.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StoriesStrategy.UnlockAdvancedFeatures.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StoriesStrategy.MorePrivacyTools.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StoriesStrategy.WatchVideosAdFree.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StoriesStrategy.StatisticsAdsBlocked.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StoriesStrategy.StatisticsTrackersBlocked.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StoriesStrategy.StatisticsSavedData.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f39720a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StoriesViewedTracker(List<? extends StoriesStrategy> strategies, List<Integer> pageCounts) {
        Intrinsics3.m34267g(strategies, "strategies");
        Intrinsics3.m34267g(pageCounts, "pageCounts");
        this.strategies = strategies;
        this.pageCounts = pageCounts;
    }

    /* JADX INFO: renamed from: a */
    public final Card m37915a(int groupIndex, int pageIndex) {
        Integer num;
        StoriesStrategy storiesStrategy = (StoriesStrategy) _Collections.m28217o0(this.strategies, groupIndex);
        if (storiesStrategy == null || (num = (Integer) _Collections.m28217o0(this.pageCounts, groupIndex)) == null || pageIndex != num.intValue() - 1) {
            return null;
        }
        return m37916b(storiesStrategy);
    }

    /* JADX INFO: renamed from: b */
    public final Card m37916b(StoriesStrategy storiesStrategy) {
        switch (a.f39720a[storiesStrategy.ordinal()]) {
            case 1:
                return Card.BackgroundWork;
            case 2:
                return Card.UnlockAdvancedFeatures;
            case 3:
                return Card.MorePrivacyTools;
            case 4:
                return Card.WatchVideosAdFree;
            case 5:
            case 6:
            case 7:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
