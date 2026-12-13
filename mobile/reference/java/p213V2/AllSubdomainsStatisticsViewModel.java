package p213V2;

import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.storage.DatePeriod;
import java.util.Comparator;
import java.util.List;
import p026C5.OptionalHolder;
import p100K.IconsProvider;
import p288c1.DomainRequestsStatisticsData;
import p288c1.StatisticsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7._Collections;
import p337g.DatePeriodExtensions;
import p343g5.RealTimeLiveData;
import p367i7.Comparisons;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V2.d, reason: use source file name */
/* JADX INFO: compiled from: AllSubdomainsStatisticsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0014\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u000f0\u001a¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0%8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010/¨\u00061"}, m34209d2 = {"LV2/d;", "Landroidx/lifecycle/ViewModel;", "Lj1/c;", "uiSettingsManager", "Lc1/n;", "statisticsManager", "LK/a;", "iconsProvider", "Lm3/N;", "threading", "<init>", "(Lj1/c;Lc1/n;LK/a;Lm3/N;)V", "", "companyName", "domain", "Le7/E;", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "g", "(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "h", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "block", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "a", "Lj1/c;", "b", "Lc1/n;", "c", "LK/a;", "Lg5/l;", "LC5/b;", "LV2/d$a;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AllSubdomainsStatisticsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final IconsProvider iconsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<a>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<a> configurationHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: V2.d$a */
    /* JADX INFO: compiled from: AllSubdomainsStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0011\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"LV2/d$a;", "", "", "companyName", "domain", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "", "Lc1/g;", "domains", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/util/List;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "getDomain", "c", "Lcom/adguard/android/storage/DatePeriod;", "()Lcom/adguard/android/storage/DatePeriod;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "e", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String companyName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String domain;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy sortedBy;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final List<DomainRequestsStatisticsData> domains;

        public a(String companyName, String domain, DatePeriod selectedDatePeriod, GroupedStatisticsSortedBy sortedBy, List<DomainRequestsStatisticsData> domains) {
            Intrinsics3.m34267g(companyName, "companyName");
            Intrinsics3.m34267g(domain, "domain");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(sortedBy, "sortedBy");
            Intrinsics3.m34267g(domains, "domains");
            this.companyName = companyName;
            this.domain = domain;
            this.selectedDatePeriod = selectedDatePeriod;
            this.sortedBy = sortedBy;
            this.domains = domains;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCompanyName() {
            return this.companyName;
        }

        /* JADX INFO: renamed from: b */
        public final List<DomainRequestsStatisticsData> m12203b() {
            return this.domains;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final GroupedStatisticsSortedBy getSortedBy() {
            return this.sortedBy;
        }
    }

    /* JADX INFO: renamed from: V2.d$b */
    /* JADX INFO: compiled from: AllSubdomainsStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f10801i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10802j;

        /* JADX INFO: renamed from: V2.d$b$a */
        /* JADX INFO: compiled from: AllSubdomainsStatisticsViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f10803a;

            static {
                int[] iArr = new int[GroupedStatisticsSortedBy.values().length];
                try {
                    iArr[GroupedStatisticsSortedBy.MostBlocked.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GroupedStatisticsSortedBy.MostTracked.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[GroupedStatisticsSortedBy.MostRequested.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f10803a = iArr;
            }
        }

        /* JADX INFO: renamed from: V2.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10996b<T> implements Comparator {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f10804e;

            public C10996b(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
                this.f10804e = groupedStatisticsSortedBy;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                long blockedAds;
                long blockedAds2;
                DomainRequestsStatisticsData domainRequestsStatisticsData = (DomainRequestsStatisticsData) t11;
                GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.f10804e;
                int[] iArr = a.f10803a;
                int i10 = iArr[groupedStatisticsSortedBy.ordinal()];
                if (i10 == 1) {
                    blockedAds = domainRequestsStatisticsData.getBlockedAds();
                } else if (i10 == 2) {
                    blockedAds = domainRequestsStatisticsData.getBlockedTrackers();
                } else {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    blockedAds = domainRequestsStatisticsData.getTotalRequests();
                }
                Long lValueOf = Long.valueOf(blockedAds);
                DomainRequestsStatisticsData domainRequestsStatisticsData2 = (DomainRequestsStatisticsData) t10;
                int i11 = iArr[this.f10804e.ordinal()];
                if (i11 == 1) {
                    blockedAds2 = domainRequestsStatisticsData2.getBlockedAds();
                } else if (i11 == 2) {
                    blockedAds2 = domainRequestsStatisticsData2.getBlockedTrackers();
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    blockedAds2 = domainRequestsStatisticsData2.getTotalRequests();
                }
                return Comparisons.m29845d(lValueOf, Long.valueOf(blockedAds2));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super(0);
            this.f10801i = str;
            this.f10802j = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DatePeriod datePeriodMo32960F2 = AllSubdomainsStatisticsViewModel.this.uiSettingsManager.mo32960F2();
            GroupedStatisticsSortedBy groupedStatisticsSortedByMo33004k3 = AllSubdomainsStatisticsViewModel.this.uiSettingsManager.mo33004k3();
            AllSubdomainsStatisticsViewModel.this.configurationHolder.m1367e(new a(this.f10802j, this.f10801i, datePeriodMo32960F2, groupedStatisticsSortedByMo33004k3, _Collections.m28185S0(AllSubdomainsStatisticsViewModel.this.statisticsManager.m16144Y(DatePeriodExtensions.m28734b(datePeriodMo32960F2), this.f10801i).values(), new C10996b(groupedStatisticsSortedByMo33004k3))));
            AllSubdomainsStatisticsViewModel.this.m12197d().postValue(AllSubdomainsStatisticsViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: V2.d$c */
    /* JADX INFO: compiled from: AllSubdomainsStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatePeriod f10806i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10807j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f10808k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DatePeriod datePeriod, String str, String str2) {
            super(0);
            this.f10806i = datePeriod;
            this.f10807j = str;
            this.f10808k = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AllSubdomainsStatisticsViewModel.this.uiSettingsManager.mo32979T(this.f10806i);
            AllSubdomainsStatisticsViewModel.this.m12198e(this.f10807j, this.f10808k);
        }
    }

    /* JADX INFO: renamed from: V2.d$d */
    /* JADX INFO: compiled from: AllSubdomainsStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ GroupedStatisticsSortedBy f10810i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10811j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f10812k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(GroupedStatisticsSortedBy groupedStatisticsSortedBy, String str, String str2) {
            super(0);
            this.f10810i = groupedStatisticsSortedBy;
            this.f10811j = str;
            this.f10812k = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AllSubdomainsStatisticsViewModel.this.uiSettingsManager.mo32974N0(this.f10810i);
            AllSubdomainsStatisticsViewModel.this.m12198e(this.f10811j, this.f10812k);
        }
    }

    public AllSubdomainsStatisticsViewModel(UiSettingsManager uiSettingsManager, StatisticsManager statisticsManager, IconsProvider iconsProvider, Threading threading) {
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(iconsProvider, "iconsProvider");
        Intrinsics3.m34267g(threading, "threading");
        this.uiSettingsManager = uiSettingsManager;
        this.statisticsManager = statisticsManager;
        this.iconsProvider = iconsProvider;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("all-subdomains-statistics");
    }

    /* JADX INFO: renamed from: d */
    public final RealTimeLiveData<OptionalHolder<a>> m12197d() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: e */
    public final void m12198e(String companyName, String domain) {
        Intrinsics3.m34267g(companyName, "companyName");
        Intrinsics3.m34267g(domain, "domain");
        this.singleThread.mo34931d(new b(domain, companyName));
    }

    /* JADX INFO: renamed from: f */
    public final void m12199f(String companyName, String domain, Function1<? super Drawable, Unit> block) {
        Intrinsics3.m34267g(companyName, "companyName");
        Intrinsics3.m34267g(domain, "domain");
        Intrinsics3.m34267g(block, "block");
        this.iconsProvider.m7005f(companyName, domain, block);
    }

    /* JADX INFO: renamed from: g */
    public final void m12200g(DatePeriod period, String companyName, String domain) {
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(companyName, "companyName");
        Intrinsics3.m34267g(domain, "domain");
        this.singleThread.mo34931d(new c(period, companyName, domain));
    }

    /* JADX INFO: renamed from: h */
    public final void m12201h(GroupedStatisticsSortedBy sortedBy, String companyName, String domain) {
        Intrinsics3.m34267g(sortedBy, "sortedBy");
        Intrinsics3.m34267g(companyName, "companyName");
        Intrinsics3.m34267g(domain, "domain");
        this.singleThread.mo34931d(new d(sortedBy, companyName, domain));
    }
}
