package p213V2;

import android.graphics.drawable.Drawable;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.joran.action.Action;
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
import p100K.IconsProvider;
import p223W2.AppsAndCompaniesStatisticsAssistant;
import p223W2.SimplifiedCompanyStatisticsData;
import p288c1.AggregatedCompanyStatistics;
import p288c1.StatisticsManager;
import p323e7.Unit;
import p334f7.Iterables2;
import p337g.DatePeriodExtensions;
import p343g5.RealTimeLiveData;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V2.b, reason: use source file name */
/* JADX INFO: compiled from: AllCompaniesStatisticsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\"$B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010 \u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u00100\u001d¢\u0006\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R#\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00103R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00106¨\u00068"}, m34209d2 = {"LV2/b;", "Landroidx/lifecycle/ViewModel;", "LD1/h;", "links", "Lj1/c;", "uiSettingsManager", "Lc1/n;", "statisticsManager", "LK/a;", "iconsProvider", "Lm3/N;", "threading", "<init>", "(LD1/h;Lj1/c;Lc1/n;LK/a;Lm3/N;)V", "", "packageName", "Le7/E;", "g", "(Ljava/lang/String;)V", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "h", "(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;)V", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V", "LV2/b$a;", "companyStatistic", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "block", "f", "(LV2/b$a;Lkotlin/jvm/functions/Function1;)V", "a", "Lj1/c;", "b", "Lc1/n;", "c", "LK/a;", "Lg5/l;", "LC5/b;", "LV2/b$b;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "e", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "LW2/c;", "LW2/c;", "assistant", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AllCompaniesStatisticsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final IconsProvider iconsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<b>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<b> configurationHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant assistant;

    /* JADX INFO: renamed from: V2.b$a */
    /* JADX INFO: compiled from: AllCompaniesStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\f\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"LV2/b$a;", "", "", Action.NAME_ATTRIBUTE, "displayName", "iconUrl", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "J", "()J", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String displayName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String iconUrl;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final long blockedAds;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final long blockedTrackers;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final long totalRequests;

        public a(String name, String displayName, String str, long j10, long j11, long j12) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(displayName, "displayName");
            this.name = name;
            this.displayName = displayName;
            this.iconUrl = str;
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
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getTotalRequests() {
            return this.totalRequests;
        }
    }

    /* JADX INFO: renamed from: V2.b$b */
    /* JADX INFO: compiled from: AllCompaniesStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LV2/b$b;", "", "", "LV2/b$a;", "companies", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "selectedSortedBy", "<init>", "(Ljava/util/List;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Lcom/adguard/android/storage/DatePeriod;", "()Lcom/adguard/android/storage/DatePeriod;", "c", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<a> companies;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy selectedSortedBy;

        public b(List<a> companies, DatePeriod selectedDatePeriod, GroupedStatisticsSortedBy selectedSortedBy) {
            Intrinsics3.m34267g(companies, "companies");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(selectedSortedBy, "selectedSortedBy");
            this.companies = companies;
            this.selectedDatePeriod = selectedDatePeriod;
            this.selectedSortedBy = selectedSortedBy;
        }

        /* JADX INFO: renamed from: a */
        public final List<a> m12179a() {
            return this.companies;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final GroupedStatisticsSortedBy getSelectedSortedBy() {
            return this.selectedSortedBy;
        }
    }

    /* JADX INFO: renamed from: V2.b$c */
    /* JADX INFO: compiled from: AllCompaniesStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f10762i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f10762i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DatePeriod datePeriodMo32960F2 = AllCompaniesStatisticsViewModel.this.uiSettingsManager.mo32960F2();
            GroupedStatisticsSortedBy groupedStatisticsSortedByMo32995d1 = AllCompaniesStatisticsViewModel.this.uiSettingsManager.mo32995d1();
            List<AggregatedCompanyStatistics> listM16125E = AllCompaniesStatisticsViewModel.this.statisticsManager.m16125E(DatePeriodExtensions.m28734b(datePeriodMo32960F2), this.f10762i);
            HashMap<String, SimplifiedCompanyStatisticsData> map = new HashMap<>();
            AllCompaniesStatisticsViewModel allCompaniesStatisticsViewModel = AllCompaniesStatisticsViewModel.this;
            Iterator<T> it = listM16125E.iterator();
            while (it.hasNext()) {
                allCompaniesStatisticsViewModel.assistant.m12862c(map, (AggregatedCompanyStatistics) it.next());
            }
            AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant = AllCompaniesStatisticsViewModel.this.assistant;
            Collection<SimplifiedCompanyStatisticsData> collectionValues = map.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            List<SimplifiedCompanyStatisticsData> listM12869j = appsAndCompaniesStatisticsAssistant.m12869j(collectionValues, groupedStatisticsSortedByMo32995d1);
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM12869j, 10));
            for (SimplifiedCompanyStatisticsData simplifiedCompanyStatisticsData : listM12869j) {
                arrayList.add(new a(simplifiedCompanyStatisticsData.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), simplifiedCompanyStatisticsData.getDisplayName(), simplifiedCompanyStatisticsData.getIconUrl(), simplifiedCompanyStatisticsData.getBlockedAds(), simplifiedCompanyStatisticsData.getBlockedTrackers(), simplifiedCompanyStatisticsData.getTotalRequests()));
            }
            AllCompaniesStatisticsViewModel.this.configurationHolder.m1367e(new b(arrayList, datePeriodMo32960F2, groupedStatisticsSortedByMo32995d1));
            AllCompaniesStatisticsViewModel.this.m12168e().postValue(AllCompaniesStatisticsViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: V2.b$d */
    /* JADX INFO: compiled from: AllCompaniesStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatePeriod f10764i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10765j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(DatePeriod datePeriod, String str) {
            super(0);
            this.f10764i = datePeriod;
            this.f10765j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AllCompaniesStatisticsViewModel.this.uiSettingsManager.mo32979T(this.f10764i);
            AllCompaniesStatisticsViewModel.this.m12170g(this.f10765j);
        }
    }

    /* JADX INFO: renamed from: V2.b$e */
    /* JADX INFO: compiled from: AllCompaniesStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ GroupedStatisticsSortedBy f10767i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10768j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(GroupedStatisticsSortedBy groupedStatisticsSortedBy, String str) {
            super(0);
            this.f10767i = groupedStatisticsSortedBy;
            this.f10768j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AllCompaniesStatisticsViewModel.this.uiSettingsManager.mo32957D1(this.f10767i);
            AllCompaniesStatisticsViewModel.this.m12170g(this.f10768j);
        }
    }

    public AllCompaniesStatisticsViewModel(Links links, UiSettingsManager uiSettingsManager, StatisticsManager statisticsManager, IconsProvider iconsProvider, Threading threading) {
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(iconsProvider, "iconsProvider");
        Intrinsics3.m34267g(threading, "threading");
        this.uiSettingsManager = uiSettingsManager;
        this.statisticsManager = statisticsManager;
        this.iconsProvider = iconsProvider;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("all-companies-statistics");
        this.assistant = new AppsAndCompaniesStatisticsAssistant(links.mo1619I(), statisticsManager.m16126G());
    }

    /* JADX INFO: renamed from: e */
    public final RealTimeLiveData<OptionalHolder<b>> m12168e() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: f */
    public final void m12169f(a companyStatistic, Function1<? super Drawable, Unit> block) {
        Intrinsics3.m34267g(companyStatistic, "companyStatistic");
        Intrinsics3.m34267g(block, "block");
        this.iconsProvider.m7005f(companyStatistic.getName(), this.assistant.m12863d(companyStatistic.getIconUrl()), block);
    }

    /* JADX INFO: renamed from: g */
    public final void m12170g(String packageName) {
        this.singleThread.mo34931d(new c(packageName));
    }

    /* JADX INFO: renamed from: h */
    public final void m12171h(DatePeriod datePeriod, String packageName) {
        Intrinsics3.m34267g(datePeriod, "datePeriod");
        this.singleThread.mo34931d(new d(datePeriod, packageName));
    }

    /* JADX INFO: renamed from: i */
    public final void m12172i(GroupedStatisticsSortedBy sortedBy, String packageName) {
        Intrinsics3.m34267g(sortedBy, "sortedBy");
        this.singleThread.mo34931d(new e(sortedBy, packageName));
    }
}
