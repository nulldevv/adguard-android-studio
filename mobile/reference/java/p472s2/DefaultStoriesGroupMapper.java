package p472s2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p323e7.NoWhenBranchMatchedException;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s2.d, reason: use source file name */
/* JADX INFO: compiled from: DefaultStoriesGroupMapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Ls2/d;", "Ls2/m;", "<init>", "()V", "", "Ls2/n;", "strategies", "Ls2/q;", "a", "(Ljava/util/List;)Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultStoriesGroupMapper implements StoriesGroupMapper {

    /* JADX INFO: renamed from: s2.d$a */
    /* JADX INFO: compiled from: DefaultStoriesGroupMapper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39698a;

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
            f39698a = iArr;
        }
    }

    @Override // p472s2.StoriesGroupMapper
    /* JADX INFO: renamed from: a */
    public List<List<Story>> mo37898a(List<? extends StoriesStrategy> strategies) {
        List listM28616e;
        Intrinsics3.m34267g(strategies, "strategies");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(strategies, 10));
        Iterator<T> it = strategies.iterator();
        while (it.hasNext()) {
            switch (a.f39698a[((StoriesStrategy) it.next()).ordinal()]) {
                case 1:
                    listM28616e = CollectionsJVM.m28616e(Story.BackgroundWork);
                    break;
                case 2:
                    listM28616e = CollectionsJVM.m28616e(Story.UnlockAdvancedFeatures);
                    break;
                case 3:
                    listM28616e = CollectionsJVM.m28616e(Story.MorePrivacyTools);
                    break;
                case 4:
                    listM28616e = CollectionsJVM.m28616e(Story.WatchVideosAdFree);
                    break;
                case 5:
                    listM28616e = CollectionsJVM.m28616e(Story.StatisticsAdsBlocked);
                    break;
                case 6:
                    listM28616e = CollectionsJVM.m28616e(Story.StatisticsTrackersBlocked);
                    break;
                case 7:
                    listM28616e = CollectionsJVM.m28616e(Story.StatisticsSavedData);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(listM28616e);
        }
        return arrayList;
    }
}
