package p213V2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.storage.DatePeriod;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p026C5.OptionalHolder;
import p032D1.Links;
import p223W2.AppStatisticsData;
import p223W2.AppsAndCompaniesStatisticsAssistant;
import p288c1.AggregatedAppStatistics;
import p288c1.StatisticsManager;
import p323e7.Unit;
import p334f7.Iterables2;
import p337g.DatePeriodExtensions;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V2.a, reason: use source file name */
/* JADX INFO: compiled from: AllApplicationsStatisticsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0019\u001bB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001f8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.¨\u00060"}, m34209d2 = {"LV2/a;", "Landroidx/lifecycle/ViewModel;", "LD1/h;", "links", "Lj1/c;", "uiSettingsManager", "Lc1/n;", "statisticsManager", "Lh/d;", "appsProvider", "Lm3/N;", "threading", "<init>", "(LD1/h;Lj1/c;Lc1/n;Lh/d;Lm3/N;)V", "Le7/E;", "g", "()V", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "h", "(Lcom/adguard/android/storage/DatePeriod;)V", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "a", "Lj1/c;", "b", "Lc1/n;", "c", "Lh/d;", "Lg5/l;", "LC5/b;", "LV2/a$b;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "f", "()Lg5/l;", "configurationLiveData", "e", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "LW2/c;", "LW2/c;", "assistant", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AllApplicationsStatisticsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<b>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<b> configurationHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant assistant;

    /* JADX INFO: renamed from: V2.a$a */
    /* JADX INFO: compiled from: AllApplicationsStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\u0012\"\u0004\b\u0015\u0010\u0014R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, m34209d2 = {"LV2/a$a;", "", "", "packageName", "title", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJ)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", DateTokenConverter.CONVERTER_KEY, "J", "()J", "setBlockedAds", "(J)V", "setBlockedTrackers", "e", "setTotalRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long blockedAds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public long blockedTrackers;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public long totalRequests;

        public a(String packageName, String title, long j10, long j11, long j12) {
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(title, "title");
            this.packageName = packageName;
            this.title = title;
            this.blockedAds = j10;
            this.blockedTrackers = j11;
            this.totalRequests = j12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getBlockedAds() {
            return this.blockedAds;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getBlockedTrackers() {
            return this.blockedTrackers;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getTotalRequests() {
            return this.totalRequests;
        }
    }

    /* JADX INFO: renamed from: V2.a$b */
    /* JADX INFO: compiled from: AllApplicationsStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u000f\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LV2/a$b;", "", "", "LV2/a$a;", "statistics", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "selectedSortedBy", "<init>", "(Ljava/util/List;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "Lcom/adguard/android/storage/DatePeriod;", "()Lcom/adguard/android/storage/DatePeriod;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<a> statistics;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy selectedSortedBy;

        public b(List<a> statistics, DatePeriod selectedDatePeriod, GroupedStatisticsSortedBy selectedSortedBy) {
            Intrinsics3.m34267g(statistics, "statistics");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(selectedSortedBy, "selectedSortedBy");
            this.statistics = statistics;
            this.selectedDatePeriod = selectedDatePeriod;
            this.selectedSortedBy = selectedSortedBy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final GroupedStatisticsSortedBy getSelectedSortedBy() {
            return this.selectedSortedBy;
        }

        /* JADX INFO: renamed from: c */
        public final List<a> m12163c() {
            return this.statistics;
        }
    }

    /* JADX INFO: renamed from: V2.a$c */
    /* JADX INFO: compiled from: AllApplicationsStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DatePeriod datePeriodMo32960F2 = AllApplicationsStatisticsViewModel.this.uiSettingsManager.mo32960F2();
            GroupedStatisticsSortedBy groupedStatisticsSortedByMo33015s = AllApplicationsStatisticsViewModel.this.uiSettingsManager.mo33015s();
            List<AppsProvider.d> listMo29372a = AllApplicationsStatisticsViewModel.this.appsProvider.mo29372a(false);
            List<AggregatedAppStatistics> listM16124D = AllApplicationsStatisticsViewModel.this.statisticsManager.m16124D(DatePeriodExtensions.m28734b(datePeriodMo32960F2));
            HashMap<String, AppStatisticsData> map = new HashMap<>();
            AllApplicationsStatisticsViewModel allApplicationsStatisticsViewModel = AllApplicationsStatisticsViewModel.this;
            Iterator<T> it = listM16124D.iterator();
            while (it.hasNext()) {
                allApplicationsStatisticsViewModel.assistant.m12861b(map, (AggregatedAppStatistics) it.next(), listMo29372a);
            }
            AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant = AllApplicationsStatisticsViewModel.this.assistant;
            Collection<AppStatisticsData> collectionValues = map.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            List<AppStatisticsData> listM12868i = appsAndCompaniesStatisticsAssistant.m12868i(collectionValues, groupedStatisticsSortedByMo33015s);
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM12868i, 10));
            for (AppStatisticsData appStatisticsData : listM12868i) {
                arrayList.add(new a(appStatisticsData.getApp().getPackageName(), appStatisticsData.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appStatisticsData.getAds(), appStatisticsData.getTrackers(), appStatisticsData.getRequests()));
            }
            AllApplicationsStatisticsViewModel.this.configurationHolder.m1367e(new b(arrayList, datePeriodMo32960F2, groupedStatisticsSortedByMo33015s));
            AllApplicationsStatisticsViewModel.this.m12152f().postValue(AllApplicationsStatisticsViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: V2.a$d */
    /* JADX INFO: compiled from: AllApplicationsStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatePeriod f10742i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(DatePeriod datePeriod) {
            super(0);
            this.f10742i = datePeriod;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AllApplicationsStatisticsViewModel.this.uiSettingsManager.mo32979T(this.f10742i);
            AllApplicationsStatisticsViewModel.this.m12153g();
        }
    }

    /* JADX INFO: renamed from: V2.a$e */
    /* JADX INFO: compiled from: AllApplicationsStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ GroupedStatisticsSortedBy f10744i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
            super(0);
            this.f10744i = groupedStatisticsSortedBy;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AllApplicationsStatisticsViewModel.this.uiSettingsManager.mo32980U1(this.f10744i);
            AllApplicationsStatisticsViewModel.this.m12153g();
        }
    }

    public AllApplicationsStatisticsViewModel(Links links, UiSettingsManager uiSettingsManager, StatisticsManager statisticsManager, AppsProvider appsProvider, Threading threading) {
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(threading, "threading");
        this.uiSettingsManager = uiSettingsManager;
        this.statisticsManager = statisticsManager;
        this.appsProvider = appsProvider;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("all-applications-statistics");
        this.assistant = new AppsAndCompaniesStatisticsAssistant(links.mo1619I(), statisticsManager.m16126G());
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<b>> m12152f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final void m12153g() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: h */
    public final void m12154h(DatePeriod datePeriod) {
        Intrinsics3.m34267g(datePeriod, "datePeriod");
        this.singleThread.mo34931d(new d(datePeriod));
    }

    /* JADX INFO: renamed from: i */
    public final void m12155i(GroupedStatisticsSortedBy sortedBy) {
        Intrinsics3.m34267g(sortedBy, "sortedBy");
        this.singleThread.mo34931d(new e(sortedBy));
    }
}
