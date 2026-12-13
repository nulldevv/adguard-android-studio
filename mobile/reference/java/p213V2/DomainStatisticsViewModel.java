package p213V2;

import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DatePeriod;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p100K.IconsProvider;
import p223W2.AppStatisticsData;
import p288c1.AppRequestsStatisticsData;
import p288c1.DomainRequestsStatisticsData;
import p288c1.DomainStatistics;
import p288c1.LongPoints3;
import p288c1.StatisticsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p337g.DatePeriodExtensions;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p367i7.Comparisons;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p409m5.Points4;
import p488t7.InterfaceC10177a;
import p552z7.PrimitiveRanges3;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V2.j, reason: use source file name */
/* JADX INFO: compiled from: DomainStatisticsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0006#%').0B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010!\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0014\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u00180\u001e¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R#\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00103R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00106¨\u00068"}, m34209d2 = {"LV2/j;", "Landroidx/lifecycle/ViewModel;", "Lj1/c;", "uiSettingsManager", "Lc1/n;", "statisticsManager", "Lh/d;", "appsProvider", "LK/a;", "iconsProvider", "Lm3/N;", "threading", "<init>", "(Lj1/c;Lc1/n;Lh/d;LK/a;Lm3/N;)V", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "", "startTimeForAllRequests", "Lz7/k;", "g", "(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k;", "", "companyName", "domain", "Le7/E;", "h", "(Ljava/lang/String;Ljava/lang/String;)V", TypedValues.Cycle.S_WAVE_PERIOD, "j", "(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "block", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "a", "Lj1/c;", "b", "Lc1/n;", "c", "Lh/d;", DateTokenConverter.CONVERTER_KEY, "LK/a;", "Lg5/l;", "LC5/b;", "LV2/j$f;", "e", "Lg5/l;", "f", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DomainStatisticsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final IconsProvider iconsProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<f>> configurationLiveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<f> configurationHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: V2.j$a */
    /* JADX INFO: compiled from: DomainStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R+\u0010!\u001a\u0016\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\u0004\u0012\u00020\u001c0\u0019j\u0002`\u001d8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010$\u001a\u0016\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\u0004\u0012\u00020\u001c0\u0019j\u0002`\u001d8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 R+\u0010'\u001a\u0016\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\u0004\u0012\u00020\u001c0\u0019j\u0002`\u001d8\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 R\u0017\u0010+\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b%\u0010*R+\u0010.\u001a\u0016\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\u0004\u0012\u00020\u001c0\u0019j\u0002`\u001d8\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010 R+\u00100\u001a\u0016\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\u0004\u0012\u00020\u001c0\u0019j\u0002`\u001d8\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b/\u0010 R+\u00101\u001a\u0016\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\u0004\u0012\u00020\u001c0\u0019j\u0002`\u001d8\u0006¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b,\u0010 R3\u00104\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\u0019j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f`28\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b3\u0010 R'\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00120\u0019j\u0002`58\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b\"\u0010 ¨\u00067"}, m34209d2 = {"LV2/j$a;", "", "<init>", "()V", "", "companyName", "domain", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "Lz7/k;", "chartTimeRangeForRequests", "LV2/j$f;", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;Lz7/k;)LV2/j$f;", "", "Lc1/g;", "l", "()Ljava/util/List;", "LW2/a;", "b", "LV2/j$d;", "LV2/j$d;", "e", "()LV2/j$d;", "bundleForRequests", "Ljava/util/HashMap;", "", "Lcom/adguard/android/ui/viewmodel/statistics/support/TimeInMs;", "Lm5/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/ChartPoints;", "Ljava/util/HashMap;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/HashMap;", "chartPointsForRequestsBlockedAds", "c", "j", "chartPointsForRequestsBlockedTrackers", DateTokenConverter.CONVERTER_KEY, "k", "chartPointsForRequestsTotalRequests", "LV2/j$b;", "LV2/j$b;", "()LV2/j$b;", "bundleForDataUsage", "f", "g", "chartPointsForDataUsageSaved", "h", "chartPointsForDataUsageSent", "chartPointsForDataUsageReceived", "Lkotlin/collections/HashMap;", "m", "subdomainsWithStatisticsData", "Lcom/adguard/android/ui/viewmodel/statistics/support/PackageNamesWithData;", "bundleForAppStatisticsData", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final BundleForRequests bundleForRequests = new BundleForRequests(0, 0, 0);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForRequestsBlockedAds = new HashMap<>();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForRequestsBlockedTrackers = new HashMap<>();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForRequestsTotalRequests = new HashMap<>();

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final BundleForDataUsage bundleForDataUsage = new BundleForDataUsage(0, 0, 0);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDataUsageSaved = new HashMap<>();

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDataUsageSent = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDataUsageReceived = new HashMap<>();

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final HashMap<String, DomainRequestsStatisticsData> subdomainsWithStatisticsData = new HashMap<>();

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final HashMap<String, AppStatisticsData> bundleForAppStatisticsData = new HashMap<>();

        /* JADX INFO: renamed from: V2.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10998a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Comparisons.m29845d(Long.valueOf(((AppStatisticsData) t11).getRequests()), Long.valueOf(((AppStatisticsData) t10).getRequests()));
            }
        }

        /* JADX INFO: renamed from: V2.j$a$b */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Comparisons.m29845d(Long.valueOf(((DomainRequestsStatisticsData) t11).getTotalRequests()), Long.valueOf(((DomainRequestsStatisticsData) t10).getTotalRequests()));
            }
        }

        /* JADX INFO: renamed from: a */
        public final f m12355a(String companyName, String domain, DatePeriod selectedDatePeriod, PrimitiveRanges3 chartTimeRangeForRequests) {
            Intrinsics3.m34267g(companyName, "companyName");
            Intrinsics3.m34267g(domain, "domain");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(chartTimeRangeForRequests, "chartTimeRangeForRequests");
            BundleForRequests bundleForRequests = this.bundleForRequests;
            Collection<Points4> collectionValues = this.chartPointsForRequestsBlockedAds.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            Collection<Points4> collectionValues2 = this.chartPointsForRequestsBlockedTrackers.values();
            Intrinsics3.m34266f(collectionValues2, "<get-values>(...)");
            Collection<Points4> collectionValues3 = this.chartPointsForRequestsTotalRequests.values();
            Intrinsics3.m34266f(collectionValues3, "<get-values>(...)");
            BundleForRequestsCharts bundleForRequestsCharts = new BundleForRequestsCharts(collectionValues, collectionValues2, collectionValues3, chartTimeRangeForRequests);
            BundleForDataUsage bundleForDataUsage = this.bundleForDataUsage;
            Collection<Points4> collectionValues4 = this.chartPointsForDataUsageSaved.values();
            Intrinsics3.m34266f(collectionValues4, "<get-values>(...)");
            Collection<Points4> collectionValues5 = this.chartPointsForDataUsageSent.values();
            Intrinsics3.m34266f(collectionValues5, "<get-values>(...)");
            Collection<Points4> collectionValues6 = this.chartPointsForDataUsageReceived.values();
            Intrinsics3.m34266f(collectionValues6, "<get-values>(...)");
            return new f(companyName, domain, selectedDatePeriod, bundleForRequests, bundleForRequestsCharts, bundleForDataUsage, new BundleForDataUsageCharts(collectionValues4, collectionValues5, collectionValues6, chartTimeRangeForRequests), m12366l(), this.subdomainsWithStatisticsData.size() > 3, m12356b(), this.bundleForAppStatisticsData.size() > 3);
        }

        /* JADX INFO: renamed from: b */
        public final List<AppStatisticsData> m12356b() {
            Collection<AppStatisticsData> collectionValues = this.bundleForAppStatisticsData.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            return _Collections.m28187U0(_Collections.m28185S0(collectionValues, new C10998a()), 3);
        }

        /* JADX INFO: renamed from: c */
        public final HashMap<String, AppStatisticsData> m12357c() {
            return this.bundleForAppStatisticsData;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: f */
        public final HashMap<Long, Points4> m12360f() {
            return this.chartPointsForDataUsageReceived;
        }

        /* JADX INFO: renamed from: g */
        public final HashMap<Long, Points4> m12361g() {
            return this.chartPointsForDataUsageSaved;
        }

        /* JADX INFO: renamed from: h */
        public final HashMap<Long, Points4> m12362h() {
            return this.chartPointsForDataUsageSent;
        }

        /* JADX INFO: renamed from: i */
        public final HashMap<Long, Points4> m12363i() {
            return this.chartPointsForRequestsBlockedAds;
        }

        /* JADX INFO: renamed from: j */
        public final HashMap<Long, Points4> m12364j() {
            return this.chartPointsForRequestsBlockedTrackers;
        }

        /* JADX INFO: renamed from: k */
        public final HashMap<Long, Points4> m12365k() {
            return this.chartPointsForRequestsTotalRequests;
        }

        /* JADX INFO: renamed from: l */
        public final List<DomainRequestsStatisticsData> m12366l() {
            Collection<DomainRequestsStatisticsData> collectionValues = this.subdomainsWithStatisticsData.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            return _Collections.m28187U0(_Collections.m28185S0(collectionValues, new b()), 3);
        }

        /* JADX INFO: renamed from: m */
        public final HashMap<String, DomainRequestsStatisticsData> m12367m() {
            return this.subdomainsWithStatisticsData;
        }
    }

    /* JADX INFO: renamed from: V2.j$b, reason: from toString */
    /* JADX INFO: compiled from: DomainStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, m34209d2 = {"LV2/j$b;", "", "", "saved", "sent", "received", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "e", "(J)V", "c", "f", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForDataUsage {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long saved;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long sent;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public long received;

        public BundleForDataUsage(long j10, long j11, long j12) {
            this.saved = j10;
            this.sent = j11;
            this.received = j12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getReceived() {
            return this.received;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSaved() {
            return this.saved;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getSent() {
            return this.sent;
        }

        /* JADX INFO: renamed from: d */
        public final void m12371d(long j10) {
            this.received = j10;
        }

        /* JADX INFO: renamed from: e */
        public final void m12372e(long j10) {
            this.saved = j10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForDataUsage)) {
                return false;
            }
            BundleForDataUsage bundleForDataUsage = (BundleForDataUsage) other;
            return this.saved == bundleForDataUsage.saved && this.sent == bundleForDataUsage.sent && this.received == bundleForDataUsage.received;
        }

        /* JADX INFO: renamed from: f */
        public final void m12373f(long j10) {
            this.sent = j10;
        }

        public int hashCode() {
            return (((Long.hashCode(this.saved) * 31) + Long.hashCode(this.sent)) * 31) + Long.hashCode(this.received);
        }

        public String toString() {
            return "BundleForDataUsage(saved=" + this.saved + ", sent=" + this.sent + ", received=" + this.received + ")";
        }
    }

    /* JADX INFO: renamed from: V2.j$c, reason: from toString */
    /* JADX INFO: compiled from: DomainStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0015\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LV2/j$c;", "", "", "Lm5/k;", "savedPoints", "sentPoints", "receivedPoints", "Lz7/k;", "range", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lz7/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "b", DateTokenConverter.CONVERTER_KEY, "Lz7/k;", "()Lz7/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForDataUsageCharts {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Collection<Points4> savedPoints;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Collection<Points4> sentPoints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Collection<Points4> receivedPoints;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final PrimitiveRanges3 range;

        public BundleForDataUsageCharts(Collection<Points4> savedPoints, Collection<Points4> sentPoints, Collection<Points4> receivedPoints, PrimitiveRanges3 range) {
            Intrinsics3.m34267g(savedPoints, "savedPoints");
            Intrinsics3.m34267g(sentPoints, "sentPoints");
            Intrinsics3.m34267g(receivedPoints, "receivedPoints");
            Intrinsics3.m34267g(range, "range");
            this.savedPoints = savedPoints;
            this.sentPoints = sentPoints;
            this.receivedPoints = receivedPoints;
            this.range = range;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PrimitiveRanges3 getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: b */
        public final Collection<Points4> m12375b() {
            return this.receivedPoints;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m12376c() {
            return this.savedPoints;
        }

        /* JADX INFO: renamed from: d */
        public final Collection<Points4> m12377d() {
            return this.sentPoints;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForDataUsageCharts)) {
                return false;
            }
            BundleForDataUsageCharts bundleForDataUsageCharts = (BundleForDataUsageCharts) other;
            return Intrinsics3.m34262b(this.savedPoints, bundleForDataUsageCharts.savedPoints) && Intrinsics3.m34262b(this.sentPoints, bundleForDataUsageCharts.sentPoints) && Intrinsics3.m34262b(this.receivedPoints, bundleForDataUsageCharts.receivedPoints) && Intrinsics3.m34262b(this.range, bundleForDataUsageCharts.range);
        }

        public int hashCode() {
            return (((((this.savedPoints.hashCode() * 31) + this.sentPoints.hashCode()) * 31) + this.receivedPoints.hashCode()) * 31) + this.range.hashCode();
        }

        public String toString() {
            return "BundleForDataUsageCharts(savedPoints=" + this.savedPoints + ", sentPoints=" + this.sentPoints + ", receivedPoints=" + this.receivedPoints + ", range=" + this.range + ")";
        }
    }

    /* JADX INFO: renamed from: V2.j$d, reason: from toString */
    /* JADX INFO: compiled from: DomainStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m34209d2 = {"LV2/j$d;", "", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", DateTokenConverter.CONVERTER_KEY, "(J)V", "b", "e", "c", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForRequests {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long blockedAds;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long blockedTrackers;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public long totalRequests;

        public BundleForRequests(long j10, long j11, long j12) {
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
        public final long getTotalRequests() {
            return this.totalRequests;
        }

        /* JADX INFO: renamed from: d */
        public final void m12381d(long j10) {
            this.blockedAds = j10;
        }

        /* JADX INFO: renamed from: e */
        public final void m12382e(long j10) {
            this.blockedTrackers = j10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForRequests)) {
                return false;
            }
            BundleForRequests bundleForRequests = (BundleForRequests) other;
            return this.blockedAds == bundleForRequests.blockedAds && this.blockedTrackers == bundleForRequests.blockedTrackers && this.totalRequests == bundleForRequests.totalRequests;
        }

        /* JADX INFO: renamed from: f */
        public final void m12383f(long j10) {
            this.totalRequests = j10;
        }

        public int hashCode() {
            return (((Long.hashCode(this.blockedAds) * 31) + Long.hashCode(this.blockedTrackers)) * 31) + Long.hashCode(this.totalRequests);
        }

        public String toString() {
            return "BundleForRequests(blockedAds=" + this.blockedAds + ", blockedTrackers=" + this.blockedTrackers + ", totalRequests=" + this.totalRequests + ")";
        }
    }

    /* JADX INFO: renamed from: V2.j$e, reason: from toString */
    /* JADX INFO: compiled from: DomainStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LV2/j$e;", "", "", "Lm5/k;", "blockedAdsPoints", "blockedTrackersPoints", "totalRequestsPoints", "Lz7/k;", "range", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lz7/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "()Ljava/util/Collection;", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lz7/k;", "()Lz7/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForRequestsCharts {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Collection<Points4> blockedAdsPoints;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Collection<Points4> blockedTrackersPoints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Collection<Points4> totalRequestsPoints;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final PrimitiveRanges3 range;

        public BundleForRequestsCharts(Collection<Points4> blockedAdsPoints, Collection<Points4> blockedTrackersPoints, Collection<Points4> totalRequestsPoints, PrimitiveRanges3 range) {
            Intrinsics3.m34267g(blockedAdsPoints, "blockedAdsPoints");
            Intrinsics3.m34267g(blockedTrackersPoints, "blockedTrackersPoints");
            Intrinsics3.m34267g(totalRequestsPoints, "totalRequestsPoints");
            Intrinsics3.m34267g(range, "range");
            this.blockedAdsPoints = blockedAdsPoints;
            this.blockedTrackersPoints = blockedTrackersPoints;
            this.totalRequestsPoints = totalRequestsPoints;
            this.range = range;
        }

        /* JADX INFO: renamed from: a */
        public final Collection<Points4> m12384a() {
            return this.blockedAdsPoints;
        }

        /* JADX INFO: renamed from: b */
        public final Collection<Points4> m12385b() {
            return this.blockedTrackersPoints;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final PrimitiveRanges3 getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: d */
        public final Collection<Points4> m12387d() {
            return this.totalRequestsPoints;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForRequestsCharts)) {
                return false;
            }
            BundleForRequestsCharts bundleForRequestsCharts = (BundleForRequestsCharts) other;
            return Intrinsics3.m34262b(this.blockedAdsPoints, bundleForRequestsCharts.blockedAdsPoints) && Intrinsics3.m34262b(this.blockedTrackersPoints, bundleForRequestsCharts.blockedTrackersPoints) && Intrinsics3.m34262b(this.totalRequestsPoints, bundleForRequestsCharts.totalRequestsPoints) && Intrinsics3.m34262b(this.range, bundleForRequestsCharts.range);
        }

        public int hashCode() {
            return (((((this.blockedAdsPoints.hashCode() * 31) + this.blockedTrackersPoints.hashCode()) * 31) + this.totalRequestsPoints.hashCode()) * 31) + this.range.hashCode();
        }

        public String toString() {
            return "BundleForRequestsCharts(blockedAdsPoints=" + this.blockedAdsPoints + ", blockedTrackersPoints=" + this.blockedTrackersPoints + ", totalRequestsPoints=" + this.totalRequestsPoints + ", range=" + this.range + ")";
        }
    }

    /* JADX INFO: renamed from: V2.j$f */
    /* JADX INFO: compiled from: DomainStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010)\u001a\u0004\b\u001d\u0010*R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b!\u0010+\u001a\u0004\b\u001f\u0010,R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f8\u0006¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b\u0019\u0010/R\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b.\u00101\u001a\u0004\b0\u00103¨\u00064"}, m34209d2 = {"LV2/j$f;", "", "", "companyName", "domain", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "LV2/j$d;", "bundleForRequests", "LV2/j$e;", "bundleForRequestsCharts", "LV2/j$b;", "bundleForDataUsage", "LV2/j$c;", "bundleForDataUsageCharts", "", "Lc1/g;", "subdomainsStatisticsData", "", "showSeeAllSubdomains", "LW2/a;", "appsStatisticsData", "showSeeAllApplications", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;LV2/j$d;LV2/j$e;LV2/j$b;LV2/j$c;Ljava/util/List;ZLjava/util/List;Z)V", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "h", "c", "Lcom/adguard/android/storage/DatePeriod;", "g", "()Lcom/adguard/android/storage/DatePeriod;", DateTokenConverter.CONVERTER_KEY, "LV2/j$d;", "()LV2/j$d;", "e", "LV2/j$e;", "()LV2/j$e;", "LV2/j$b;", "()LV2/j$b;", "LV2/j$c;", "()LV2/j$c;", "Ljava/util/List;", "k", "()Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "Z", "j", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String companyName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String domain;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final DatePeriod datePeriod;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final BundleForRequests bundleForRequests;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final BundleForRequestsCharts bundleForRequestsCharts;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final BundleForDataUsage bundleForDataUsage;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final BundleForDataUsageCharts bundleForDataUsageCharts;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final List<DomainRequestsStatisticsData> subdomainsStatisticsData;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean showSeeAllSubdomains;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final List<AppStatisticsData> appsStatisticsData;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final boolean showSeeAllApplications;

        public f(String companyName, String domain, DatePeriod datePeriod, BundleForRequests bundleForRequests, BundleForRequestsCharts bundleForRequestsCharts, BundleForDataUsage bundleForDataUsage, BundleForDataUsageCharts bundleForDataUsageCharts, List<DomainRequestsStatisticsData> subdomainsStatisticsData, boolean z9, List<AppStatisticsData> appsStatisticsData, boolean z10) {
            Intrinsics3.m34267g(companyName, "companyName");
            Intrinsics3.m34267g(domain, "domain");
            Intrinsics3.m34267g(datePeriod, "datePeriod");
            Intrinsics3.m34267g(bundleForRequests, "bundleForRequests");
            Intrinsics3.m34267g(bundleForRequestsCharts, "bundleForRequestsCharts");
            Intrinsics3.m34267g(bundleForDataUsage, "bundleForDataUsage");
            Intrinsics3.m34267g(bundleForDataUsageCharts, "bundleForDataUsageCharts");
            Intrinsics3.m34267g(subdomainsStatisticsData, "subdomainsStatisticsData");
            Intrinsics3.m34267g(appsStatisticsData, "appsStatisticsData");
            this.companyName = companyName;
            this.domain = domain;
            this.datePeriod = datePeriod;
            this.bundleForRequests = bundleForRequests;
            this.bundleForRequestsCharts = bundleForRequestsCharts;
            this.bundleForDataUsage = bundleForDataUsage;
            this.bundleForDataUsageCharts = bundleForDataUsageCharts;
            this.subdomainsStatisticsData = subdomainsStatisticsData;
            this.showSeeAllSubdomains = z9;
            this.appsStatisticsData = appsStatisticsData;
            this.showSeeAllApplications = z10;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppStatisticsData> m12388a() {
            return this.appsStatisticsData;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final BundleForDataUsageCharts getBundleForDataUsageCharts() {
            return this.bundleForDataUsageCharts;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final BundleForRequestsCharts getBundleForRequestsCharts() {
            return this.bundleForRequestsCharts;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getCompanyName() {
            return this.companyName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final DatePeriod getDatePeriod() {
            return this.datePeriod;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getShowSeeAllApplications() {
            return this.showSeeAllApplications;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getShowSeeAllSubdomains() {
            return this.showSeeAllSubdomains;
        }

        /* JADX INFO: renamed from: k */
        public final List<DomainRequestsStatisticsData> m12398k() {
            return this.subdomainsStatisticsData;
        }
    }

    /* JADX INFO: renamed from: V2.j$g */
    /* JADX INFO: compiled from: DomainStatisticsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10992a;

        static {
            int[] iArr = new int[DatePeriod.values().length];
            try {
                iArr[DatePeriod.Today.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DatePeriod.LastWeek.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DatePeriod.LastMonth.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DatePeriod.AllTime.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10992a = iArr;
        }
    }

    /* JADX INFO: renamed from: V2.j$h */
    /* JADX INFO: compiled from: DomainStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f10994i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10995j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, String str2) {
            super(0);
            this.f10994i = str;
            this.f10995j = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DatePeriod datePeriodMo32960F2 = DomainStatisticsViewModel.this.uiSettingsManager.mo32960F2();
            List<AppsProvider.d> listMo29372a = DomainStatisticsViewModel.this.appsProvider.mo29372a(false);
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listMo29372a, 10)), 16));
            for (Object obj : listMo29372a) {
                linkedHashMap.put(((AppsProvider.d) obj).getPackageName(), obj);
            }
            a aVar = new a();
            Holder holder = new Holder(Long.valueOf(System.currentTimeMillis()));
            DomainStatistics domainStatisticsM16141V = DomainStatisticsViewModel.this.statisticsManager.m16141V(DatePeriodExtensions.m28734b(datePeriodMo32960F2), this.f10994i);
            holder.m1362b(Long.valueOf(domainStatisticsM16141V.getMinTime()));
            BundleForRequests bundleForRequests = aVar.getBundleForRequests();
            bundleForRequests.m12381d(domainStatisticsM16141V.getAdsTrackersAndRequests().getFirst());
            bundleForRequests.m12382e(domainStatisticsM16141V.getAdsTrackersAndRequests().getSecond());
            bundleForRequests.m12383f(domainStatisticsM16141V.getAdsTrackersAndRequests().getThird());
            BundleForDataUsage bundleForDataUsage = aVar.getBundleForDataUsage();
            bundleForDataUsage.m12372e(domainStatisticsM16141V.getDataUsage().getFirst());
            bundleForDataUsage.m12373f(domainStatisticsM16141V.getDataUsage().getSecond());
            bundleForDataUsage.m12371d(domainStatisticsM16141V.getDataUsage().getThird());
            for (LongPoints3 longPoints3 : domainStatisticsM16141V.m16057c()) {
                aVar.m12363i().put(Long.valueOf(longPoints3.getX()), new Points4(longPoints3.getX(), longPoints3.getY1()));
                aVar.m12364j().put(Long.valueOf(longPoints3.getX()), new Points4(longPoints3.getX(), longPoints3.getY2()));
                aVar.m12365k().put(Long.valueOf(longPoints3.getX()), new Points4(longPoints3.getX(), longPoints3.getY3()));
            }
            for (LongPoints3 longPoints4 : domainStatisticsM16141V.m16058d()) {
                aVar.m12361g().put(Long.valueOf(longPoints4.getX()), new Points4(longPoints4.getX(), longPoints4.getY1()));
                aVar.m12362h().put(Long.valueOf(longPoints4.getX()), new Points4(longPoints4.getX(), longPoints4.getY2()));
                aVar.m12360f().put(Long.valueOf(longPoints4.getX()), new Points4(longPoints4.getX(), longPoints4.getY3()));
            }
            for (Map.Entry<String, AppRequestsStatisticsData> entry : domainStatisticsM16141V.m16056b().entrySet()) {
                String key = entry.getKey();
                AppRequestsStatisticsData value = entry.getValue();
                AppsProvider.d dVar = (AppsProvider.d) linkedHashMap.get(key);
                if (dVar != null) {
                    aVar.m12357c().put(key, new AppStatisticsData(dVar, value.getAds(), value.getTrackers(), value.getRequests()));
                }
            }
            aVar.m12367m().putAll(domainStatisticsM16141V.m16061g());
            DomainStatisticsViewModel.this.configurationHolder.m1367e(aVar.m12355a(this.f10995j, this.f10994i, datePeriodMo32960F2, DomainStatisticsViewModel.this.m12350g(datePeriodMo32960F2, ((Number) holder.m1361a()).longValue())));
            DomainStatisticsViewModel.this.m12351f().postValue(DomainStatisticsViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: V2.j$i */
    /* JADX INFO: compiled from: DomainStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatePeriod f10997i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10998j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f10999k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(DatePeriod datePeriod, String str, String str2) {
            super(0);
            this.f10997i = datePeriod;
            this.f10998j = str;
            this.f10999k = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DomainStatisticsViewModel.this.uiSettingsManager.mo32979T(this.f10997i);
            DomainStatisticsViewModel.this.m12352h(this.f10998j, this.f10999k);
        }
    }

    public DomainStatisticsViewModel(UiSettingsManager uiSettingsManager, StatisticsManager statisticsManager, AppsProvider appsProvider, IconsProvider iconsProvider, Threading threading) {
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(iconsProvider, "iconsProvider");
        Intrinsics3.m34267g(threading, "threading");
        this.uiSettingsManager = uiSettingsManager;
        this.statisticsManager = statisticsManager;
        this.appsProvider = appsProvider;
        this.iconsProvider = iconsProvider;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("domain-statistics");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final PrimitiveRanges3 m12350g(DatePeriod selectedDatePeriod, long startTimeForAllRequests) {
        int i10 = g.f10992a[selectedDatePeriod.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return DatePeriodExtensions.m28734b(selectedDatePeriod).m7719d();
        }
        if (i10 == 4) {
            return new PrimitiveRanges3(startTimeForAllRequests, System.currentTimeMillis());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<f>> m12351f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: h */
    public final void m12352h(String companyName, String domain) {
        Intrinsics3.m34267g(companyName, "companyName");
        Intrinsics3.m34267g(domain, "domain");
        this.singleThread.mo34931d(new h(domain, companyName));
    }

    /* JADX INFO: renamed from: i */
    public final void m12353i(String companyName, String domain, Function1<? super Drawable, Unit> block) {
        Intrinsics3.m34267g(companyName, "companyName");
        Intrinsics3.m34267g(domain, "domain");
        Intrinsics3.m34267g(block, "block");
        this.iconsProvider.m7005f(companyName, domain, block);
    }

    /* JADX INFO: renamed from: j */
    public final void m12354j(DatePeriod period, String companyName, String domain) {
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(companyName, "companyName");
        Intrinsics3.m34267g(domain, "domain");
        this.singleThread.mo34931d(new i(period, companyName, domain));
    }
}
