package p213V2;

import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p032D1.Links;
import p056F5.LocaleInfo;
import p056F5.Localization;
import p100K.IconsProvider;
import p223W2.AppStatisticsData;
import p223W2.AppsAndCompaniesStatisticsAssistant;
import p223W2.ChartPoints;
import p223W2.NetworkTypeForUI2;
import p288c1.AppRequestsStatisticsData;
import p288c1.CompanyStatistics;
import p288c1.DomainRequestsStatisticsData;
import p288c1.LongPoints3;
import p288c1.StatisticsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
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
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p546z1.CompaniesDataProvider;
import p552z7.PrimitiveRanges3;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V2.f, reason: use source file name */
/* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u000668:<>@BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b%\u0010$J3\u0010*\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00142\u0014\u0010)\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u00160'¢\u0006\u0004\b*\u0010+J+\u0010.\u001a\u00020\u00162\u0006\u0010-\u001a\u00020,2\u0014\u0010)\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u00160'¢\u0006\u0004\b.\u0010/J\u001f\u00104\u001a\u0002032\u0006\u00100\u001a\u00020\u001d2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR#\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C0B8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010NR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010Q¨\u0006S"}, m34209d2 = {"LV2/f;", "Landroidx/lifecycle/ViewModel;", "LD1/h;", "links", "Lj1/c;", "uiSettingsManager", "Lc1/n;", "statisticsManager", "Lh/d;", "appsProvider", "LK/a;", "iconsProvider", "Lz1/d;", "companiesDataProvider", "LF5/f;", "localization", "Lm3/N;", "threading", "<init>", "(LD1/h;Lj1/c;Lc1/n;Lh/d;LK/a;Lz1/d;LF5/f;Lm3/N;)V", "", "companyName", "Le7/E;", "l", "(Ljava/lang/String;)V", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkType", "o", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;)V", "Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "n", "(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;)V", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "q", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V", "p", "domain", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "block", "m", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lt1/c;", "company", "k", "(Lt1/c;Lkotlin/jvm/functions/Function1;)V", "selectedDatePeriod", "", "startTimeForAllRequests", "Lz7/k;", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k;", "a", "Lj1/c;", "b", "Lc1/n;", "c", "Lh/d;", DateTokenConverter.CONVERTER_KEY, "LK/a;", "e", "Lz1/d;", "f", "LF5/f;", "Lg5/l;", "LC5/b;", "LV2/f$f;", "g", "Lg5/l;", "j", "()Lg5/l;", "configurationLiveData", "h", "LC5/b;", "configurationHolder", "LW2/c;", "LW2/c;", "assistant", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CompanyStatisticsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final IconsProvider iconsProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CompaniesDataProvider companiesDataProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<f>> configurationLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OptionalHolder<f> configurationHolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant assistant;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: V2.f$a */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR+\u0010'\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b%\u0010&R+\u0010*\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R+\u0010-\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&R\u0017\u00101\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b\u001c\u0010/\u001a\u0004\b+\u00100R+\u00104\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b2\u0010$\u001a\u0004\b3\u0010&R+\u00106\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b3\u0010$\u001a\u0004\b5\u0010&R+\u00107\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b5\u0010$\u001a\u0004\b2\u0010&R'\u00109\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u001fj\u0002`88\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b(\u0010&R3\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180\u001fj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0018`:8\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b;\u0010&¨\u0006="}, m34209d2 = {"LV2/f$a;", "", "<init>", "(LV2/f;)V", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "Lt1/c;", "company", "Lz7/k;", "chartTimeRangeForRequests", "", "companyDescription", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkTypeForDataUsage", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "domainsSortedBy", "applicationsSortedBy", "LV2/f$f;", "a", "(Lcom/adguard/android/storage/DatePeriod;Lt1/c;Lz7/k;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)LV2/f$f;", "", "LW2/a;", "b", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List;", "Lc1/g;", "l", "LV2/f$d;", "LV2/f$d;", "e", "()LV2/f$d;", "bundleForRequests", "Ljava/util/HashMap;", "", "Lcom/adguard/android/ui/viewmodel/statistics/support/TimeInMs;", "Lm5/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/ChartPoints;", "Ljava/util/HashMap;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/HashMap;", "chartPointsForRequestsBlockedAds", "c", "j", "chartPointsForRequestsBlockedTrackers", DateTokenConverter.CONVERTER_KEY, "k", "chartPointsForRequestsTotalRequests", "LV2/f$b;", "LV2/f$b;", "()LV2/f$b;", "bundleForDataUsage", "f", "g", "chartPointsForDataUsageSaved", "h", "chartPointsForDataUsageSent", "chartPointsForDataUsageReceived", "Lcom/adguard/android/ui/viewmodel/statistics/support/PackageNamesWithData;", "bundleForAppStatisticsData", "Lkotlin/collections/HashMap;", "m", "domainsWithStatisticsData", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class a {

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
        public final HashMap<String, AppStatisticsData> bundleForAppStatisticsData = new HashMap<>();

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final HashMap<String, DomainRequestsStatisticsData> domainsWithStatisticsData = new HashMap<>();

        /* JADX INFO: renamed from: V2.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C10997a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f10898a;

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
                f10898a = iArr;
            }
        }

        /* JADX INFO: renamed from: V2.f$a$b */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b<T> implements Comparator {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f10899e;

            public b(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
                this.f10899e = groupedStatisticsSortedBy;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                long blockedAds;
                long blockedAds2;
                DomainRequestsStatisticsData domainRequestsStatisticsData = (DomainRequestsStatisticsData) t11;
                GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.f10899e;
                int[] iArr = C10997a.f10898a;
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
                int i11 = iArr[this.f10899e.ordinal()];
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

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final f m12290a(DatePeriod selectedDatePeriod, Company company, PrimitiveRanges3 chartTimeRangeForRequests, String companyDescription, NetworkTypeForUI networkTypeForDataUsage, GroupedStatisticsSortedBy domainsSortedBy, GroupedStatisticsSortedBy applicationsSortedBy) {
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(chartTimeRangeForRequests, "chartTimeRangeForRequests");
            Intrinsics3.m34267g(networkTypeForDataUsage, "networkTypeForDataUsage");
            Intrinsics3.m34267g(domainsSortedBy, "domainsSortedBy");
            Intrinsics3.m34267g(applicationsSortedBy, "applicationsSortedBy");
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
            return new f(company, companyDescription, selectedDatePeriod, bundleForRequests, bundleForRequestsCharts, bundleForDataUsage, new BundleForDataUsageCharts(collectionValues4, collectionValues5, collectionValues6, chartTimeRangeForRequests), m12291b(applicationsSortedBy), this.bundleForAppStatisticsData.size() > 3, m12301l(domainsSortedBy), this.domainsWithStatisticsData.size() > 3, networkTypeForDataUsage, domainsSortedBy, applicationsSortedBy);
        }

        /* JADX INFO: renamed from: b */
        public final List<AppStatisticsData> m12291b(GroupedStatisticsSortedBy applicationsSortedBy) {
            AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant = CompanyStatisticsViewModel.this.assistant;
            Collection<AppStatisticsData> collectionValues = this.bundleForAppStatisticsData.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            return _Collections.m28187U0(appsAndCompaniesStatisticsAssistant.m12868i(collectionValues, applicationsSortedBy), 3);
        }

        /* JADX INFO: renamed from: c */
        public final HashMap<String, AppStatisticsData> m12292c() {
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
        public final HashMap<Long, Points4> m12295f() {
            return this.chartPointsForDataUsageReceived;
        }

        /* JADX INFO: renamed from: g */
        public final HashMap<Long, Points4> m12296g() {
            return this.chartPointsForDataUsageSaved;
        }

        /* JADX INFO: renamed from: h */
        public final HashMap<Long, Points4> m12297h() {
            return this.chartPointsForDataUsageSent;
        }

        /* JADX INFO: renamed from: i */
        public final HashMap<Long, Points4> m12298i() {
            return this.chartPointsForRequestsBlockedAds;
        }

        /* JADX INFO: renamed from: j */
        public final HashMap<Long, Points4> m12299j() {
            return this.chartPointsForRequestsBlockedTrackers;
        }

        /* JADX INFO: renamed from: k */
        public final HashMap<Long, Points4> m12300k() {
            return this.chartPointsForRequestsTotalRequests;
        }

        /* JADX INFO: renamed from: l */
        public final List<DomainRequestsStatisticsData> m12301l(GroupedStatisticsSortedBy domainsSortedBy) {
            Collection<DomainRequestsStatisticsData> collectionValues = this.domainsWithStatisticsData.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            return _Collections.m28187U0(_Collections.m28185S0(collectionValues, new b(domainsSortedBy)), 3);
        }

        /* JADX INFO: renamed from: m */
        public final HashMap<String, DomainRequestsStatisticsData> m12302m() {
            return this.domainsWithStatisticsData;
        }
    }

    /* JADX INFO: renamed from: V2.f$b, reason: from toString */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, m34209d2 = {"LV2/f$b;", "", "", "saved", "sent", "received", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "e", "(J)V", "c", "f", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        public final void m12306d(long j10) {
            this.received = j10;
        }

        /* JADX INFO: renamed from: e */
        public final void m12307e(long j10) {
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
        public final void m12308f(long j10) {
            this.sent = j10;
        }

        public int hashCode() {
            return (((Long.hashCode(this.saved) * 31) + Long.hashCode(this.sent)) * 31) + Long.hashCode(this.received);
        }

        public String toString() {
            return "BundleForDataUsage(saved=" + this.saved + ", sent=" + this.sent + ", received=" + this.received + ")";
        }
    }

    /* JADX INFO: renamed from: V2.f$c, reason: from toString */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0015\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LV2/f$c;", "", "", "Lm5/k;", "savedPoints", "sentPoints", "receivedPoints", "Lz7/k;", "range", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lz7/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "b", DateTokenConverter.CONVERTER_KEY, "Lz7/k;", "()Lz7/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        public final Collection<Points4> m12310b() {
            return this.receivedPoints;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m12311c() {
            return this.savedPoints;
        }

        /* JADX INFO: renamed from: d */
        public final Collection<Points4> m12312d() {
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

    /* JADX INFO: renamed from: V2.f$d, reason: from toString */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m34209d2 = {"LV2/f$d;", "", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", DateTokenConverter.CONVERTER_KEY, "(J)V", "b", "e", "c", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        public final void m12316d(long j10) {
            this.blockedAds = j10;
        }

        /* JADX INFO: renamed from: e */
        public final void m12317e(long j10) {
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
        public final void m12318f(long j10) {
            this.totalRequests = j10;
        }

        public int hashCode() {
            return (((Long.hashCode(this.blockedAds) * 31) + Long.hashCode(this.blockedTrackers)) * 31) + Long.hashCode(this.totalRequests);
        }

        public String toString() {
            return "BundleForRequests(blockedAds=" + this.blockedAds + ", blockedTrackers=" + this.blockedTrackers + ", totalRequests=" + this.totalRequests + ")";
        }
    }

    /* JADX INFO: renamed from: V2.f$e, reason: from toString */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LV2/f$e;", "", "", "Lm5/k;", "blockedAdsPoints", "blockedTrackersPoints", "totalRequestsPoints", "Lz7/k;", "range", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lz7/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "()Ljava/util/Collection;", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lz7/k;", "()Lz7/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        public final Collection<Points4> m12319a() {
            return this.blockedAdsPoints;
        }

        /* JADX INFO: renamed from: b */
        public final Collection<Points4> m12320b() {
            return this.blockedTrackersPoints;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final PrimitiveRanges3 getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: d */
        public final Collection<Points4> m12322d() {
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

    /* JADX INFO: renamed from: V2.f$f */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b'\u00103R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b!\u00104\u001a\u0004\b+\u00105R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b%\u00106\u001a\u0004\b\u001f\u00107R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b)\u00108\u001a\u0004\b9\u0010:R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00108\u0006¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b<\u00107R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010:R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b>\u0010@R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b9\u0010A\u001a\u0004\b;\u0010BR\u0017\u0010\u001c\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b=\u0010A\u001a\u0004\b#\u0010B¨\u0006C"}, m34209d2 = {"LV2/f$f;", "", "Lt1/c;", "company", "", "companyDescription", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "LV2/f$d;", "bundleForRequests", "LV2/f$e;", "bundleForRequestsCharts", "LV2/f$b;", "bundleForDataUsage", "LV2/f$c;", "bundleForDataUsageCharts", "", "LW2/a;", "appStatisticsDataList", "", "showSeeAllApplications", "Lc1/g;", "domainsWithStatisticsData", "showSeeAllDomains", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkTypeForDataUsage", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "domainsSortedBy", "applicationsSortedBy", "<init>", "(Lt1/c;Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;LV2/f$d;LV2/f$e;LV2/f$b;LV2/f$c;Ljava/util/List;ZLjava/util/List;ZLcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "a", "Lt1/c;", "g", "()Lt1/c;", "b", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "c", "Lcom/adguard/android/storage/DatePeriod;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/storage/DatePeriod;", DateTokenConverter.CONVERTER_KEY, "LV2/f$d;", "e", "()LV2/f$d;", "LV2/f$e;", "f", "()LV2/f$e;", "LV2/f$b;", "()LV2/f$b;", "LV2/f$c;", "()LV2/f$c;", "Ljava/util/List;", "()Ljava/util/List;", "Z", "m", "()Z", "j", "k", "n", "l", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Company company;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String companyDescription;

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
        public final List<AppStatisticsData> appStatisticsDataList;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean showSeeAllApplications;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final List<DomainRequestsStatisticsData> domainsWithStatisticsData;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final boolean showSeeAllDomains;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final NetworkTypeForUI networkTypeForDataUsage;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy domainsSortedBy;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy applicationsSortedBy;

        public f(Company company, String str, DatePeriod datePeriod, BundleForRequests bundleForRequests, BundleForRequestsCharts bundleForRequestsCharts, BundleForDataUsage bundleForDataUsage, BundleForDataUsageCharts bundleForDataUsageCharts, List<AppStatisticsData> appStatisticsDataList, boolean z9, List<DomainRequestsStatisticsData> domainsWithStatisticsData, boolean z10, NetworkTypeForUI networkTypeForDataUsage, GroupedStatisticsSortedBy domainsSortedBy, GroupedStatisticsSortedBy applicationsSortedBy) {
            Intrinsics3.m34267g(datePeriod, "datePeriod");
            Intrinsics3.m34267g(bundleForRequests, "bundleForRequests");
            Intrinsics3.m34267g(bundleForRequestsCharts, "bundleForRequestsCharts");
            Intrinsics3.m34267g(bundleForDataUsage, "bundleForDataUsage");
            Intrinsics3.m34267g(bundleForDataUsageCharts, "bundleForDataUsageCharts");
            Intrinsics3.m34267g(appStatisticsDataList, "appStatisticsDataList");
            Intrinsics3.m34267g(domainsWithStatisticsData, "domainsWithStatisticsData");
            Intrinsics3.m34267g(networkTypeForDataUsage, "networkTypeForDataUsage");
            Intrinsics3.m34267g(domainsSortedBy, "domainsSortedBy");
            Intrinsics3.m34267g(applicationsSortedBy, "applicationsSortedBy");
            this.company = company;
            this.companyDescription = str;
            this.datePeriod = datePeriod;
            this.bundleForRequests = bundleForRequests;
            this.bundleForRequestsCharts = bundleForRequestsCharts;
            this.bundleForDataUsage = bundleForDataUsage;
            this.bundleForDataUsageCharts = bundleForDataUsageCharts;
            this.appStatisticsDataList = appStatisticsDataList;
            this.showSeeAllApplications = z9;
            this.domainsWithStatisticsData = domainsWithStatisticsData;
            this.showSeeAllDomains = z10;
            this.networkTypeForDataUsage = networkTypeForDataUsage;
            this.domainsSortedBy = domainsSortedBy;
            this.applicationsSortedBy = applicationsSortedBy;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppStatisticsData> m12323a() {
            return this.appStatisticsDataList;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final GroupedStatisticsSortedBy getApplicationsSortedBy() {
            return this.applicationsSortedBy;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final BundleForDataUsageCharts getBundleForDataUsageCharts() {
            return this.bundleForDataUsageCharts;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final BundleForRequestsCharts getBundleForRequestsCharts() {
            return this.bundleForRequestsCharts;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Company getCompany() {
            return this.company;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getCompanyDescription() {
            return this.companyDescription;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final DatePeriod getDatePeriod() {
            return this.datePeriod;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final GroupedStatisticsSortedBy getDomainsSortedBy() {
            return this.domainsSortedBy;
        }

        /* JADX INFO: renamed from: k */
        public final List<DomainRequestsStatisticsData> m12333k() {
            return this.domainsWithStatisticsData;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final NetworkTypeForUI getNetworkTypeForDataUsage() {
            return this.networkTypeForDataUsage;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getShowSeeAllApplications() {
            return this.showSeeAllApplications;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getShowSeeAllDomains() {
            return this.showSeeAllDomains;
        }
    }

    /* JADX INFO: renamed from: V2.f$g */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10928a;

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
            f10928a = iArr;
        }
    }

    /* JADX INFO: renamed from: V2.f$h */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f10930i;

        /* JADX INFO: renamed from: V2.f$h$a */
        /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "appName", "Lc1/c;", "stats", "Le7/E;", "a", "(Ljava/lang/String;Lc1/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<String, AppRequestsStatisticsData, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Map<String, AppsProvider.d> f10931e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a f10932i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Map<String, AppsProvider.d> map, a aVar) {
                super(2);
                this.f10931e = map;
                this.f10932i = aVar;
            }

            /* JADX INFO: renamed from: a */
            public final void m12341a(String appName, AppRequestsStatisticsData stats) {
                Intrinsics3.m34267g(appName, "appName");
                Intrinsics3.m34267g(stats, "stats");
                AppsProvider.d dVar = this.f10931e.get(appName);
                if (dVar == null) {
                    return;
                }
                this.f10932i.m12292c().put(appName, new AppStatisticsData(dVar, stats.getAds(), stats.getTrackers(), stats.getRequests()));
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, AppRequestsStatisticsData appRequestsStatisticsData) {
                m12341a(str, appRequestsStatisticsData);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: V2.f$h$b */
        /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "domain", "Lc1/g;", "stats", "Le7/E;", "a", "(Ljava/lang/String;Lc1/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<String, DomainRequestsStatisticsData, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ a f10933e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar) {
                super(2);
                this.f10933e = aVar;
            }

            /* JADX INFO: renamed from: a */
            public final void m12342a(String domain, DomainRequestsStatisticsData stats) {
                Intrinsics3.m34267g(domain, "domain");
                Intrinsics3.m34267g(stats, "stats");
                this.f10933e.m12302m().put(domain, stats);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, DomainRequestsStatisticsData domainRequestsStatisticsData) {
                m12342a(str, domainRequestsStatisticsData);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f10930i = str;
        }

        /* JADX INFO: renamed from: c */
        public static final void m12339c(Function2 tmp0, Object obj, Object obj2) {
            Intrinsics3.m34267g(tmp0, "$tmp0");
            tmp0.mo40893invoke(obj, obj2);
        }

        /* JADX INFO: renamed from: d */
        public static final void m12340d(Function2 tmp0, Object obj, Object obj2) {
            Intrinsics3.m34267g(tmp0, "$tmp0");
            tmp0.mo40893invoke(obj, obj2);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Company companyM38033b;
            DatePeriod datePeriodMo32960F2 = CompanyStatisticsViewModel.this.uiSettingsManager.mo32960F2();
            NetworkTypeForUI networkTypeForUIMo32994c0 = CompanyStatisticsViewModel.this.uiSettingsManager.mo32994c0();
            List<AppsProvider.d> listMo29372a = CompanyStatisticsViewModel.this.appsProvider.mo29372a(false);
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listMo29372a, 10)), 16));
            for (Object obj : listMo29372a) {
                linkedHashMap.put(((AppsProvider.d) obj).getPackageName(), obj);
            }
            Holder holder = new Holder(Long.valueOf(System.currentTimeMillis()));
            a aVar = CompanyStatisticsViewModel.this.new a();
            Company companyM12864e = CompanyStatisticsViewModel.this.assistant.m12864e(this.f10930i);
            CompanyStatistics companyStatisticsM16140U = CompanyStatisticsViewModel.this.statisticsManager.m16140U(DatePeriodExtensions.m28734b(datePeriodMo32960F2), this.f10930i, NetworkTypeForUI2.m12877a(networkTypeForUIMo32994c0));
            holder.m1362b(Long.valueOf(companyStatisticsM16140U.getMinTime()));
            BundleForRequests bundleForRequests = aVar.getBundleForRequests();
            bundleForRequests.m12316d(companyStatisticsM16140U.getAdsTrackersAndRequests().getFirst());
            bundleForRequests.m12317e(companyStatisticsM16140U.getAdsTrackersAndRequests().getSecond());
            bundleForRequests.m12318f(companyStatisticsM16140U.getAdsTrackersAndRequests().getThird());
            BundleForDataUsage bundleForDataUsage = aVar.getBundleForDataUsage();
            bundleForDataUsage.m12307e(companyStatisticsM16140U.getDataUsage().getFirst());
            bundleForDataUsage.m12308f(companyStatisticsM16140U.getDataUsage().getSecond());
            bundleForDataUsage.m12306d(companyStatisticsM16140U.getDataUsage().getThird());
            for (LongPoints3 longPoints3 : companyStatisticsM16140U.m16045c()) {
                ChartPoints.m12870a(aVar.m12298i(), longPoints3.getX(), longPoints3.getY1());
                ChartPoints.m12870a(aVar.m12299j(), longPoints3.getX(), longPoints3.getY2());
                ChartPoints.m12870a(aVar.m12300k(), longPoints3.getX(), longPoints3.getY3());
            }
            for (LongPoints3 longPoints4 : companyStatisticsM16140U.m16046d()) {
                ChartPoints.m12870a(aVar.m12296g(), longPoints4.getX(), longPoints4.getY1());
                ChartPoints.m12870a(aVar.m12297h(), longPoints4.getX(), longPoints4.getY2());
                ChartPoints.m12870a(aVar.m12295f(), longPoints4.getX(), longPoints4.getY3());
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (HashMap map : Collections4.m28627p(aVar.m12298i(), aVar.m12299j(), aVar.m12300k(), aVar.m12296g(), aVar.m12297h(), aVar.m12295f())) {
                if (map.size() < 2) {
                    ChartPoints.m12870a(map, jCurrentTimeMillis, 0L);
                }
            }
            HashMap<String, AppRequestsStatisticsData> mapM16044b = companyStatisticsM16140U.m16044b();
            final a aVar2 = new a(linkedHashMap, aVar);
            mapM16044b.forEach(new BiConsumer() { // from class: V2.g
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj2, Object obj3) {
                    CompanyStatisticsViewModel.h.m12339c(aVar2, obj2, obj3);
                }
            });
            Map<String, DomainRequestsStatisticsData> mapM16048f = companyStatisticsM16140U.m16048f();
            final b bVar = new b(aVar);
            mapM16048f.forEach(new BiConsumer() { // from class: V2.h
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj2, Object obj3) {
                    CompanyStatisticsViewModel.h.m12340d(bVar, obj2, obj3);
                }
            });
            PrimitiveRanges3 primitiveRanges3M12281i = CompanyStatisticsViewModel.this.m12281i(datePeriodMo32960F2, ((Number) holder.m1361a()).longValue());
            LocaleInfo localeInfoM3187a = CompanyStatisticsViewModel.this.localization.m3187a();
            String strM40622e = CompanyStatisticsViewModel.this.companiesDataProvider.m40622e(companyM12864e != null ? companyM12864e.getCompanyId() : null, localeInfoM3187a.m3185c(), localeInfoM3187a.getLanguage());
            GroupedStatisticsSortedBy groupedStatisticsSortedByMo33006n = CompanyStatisticsViewModel.this.uiSettingsManager.mo33006n();
            GroupedStatisticsSortedBy groupedStatisticsSortedByMo33013r = CompanyStatisticsViewModel.this.uiSettingsManager.mo33013r();
            OptionalHolder optionalHolder = CompanyStatisticsViewModel.this.configurationHolder;
            if (companyM12864e == null) {
                Company.Companion companion = Company.INSTANCE;
                String str = this.f10930i;
                companyM38033b = Company.Companion.m38033b(companion, str, str, null, 4, null);
            } else {
                companyM38033b = companyM12864e;
            }
            optionalHolder.m1367e(aVar.m12290a(datePeriodMo32960F2, companyM38033b, primitiveRanges3M12281i, strM40622e, networkTypeForUIMo32994c0, groupedStatisticsSortedByMo33006n, groupedStatisticsSortedByMo33013r));
            CompanyStatisticsViewModel.this.m12282j().postValue(CompanyStatisticsViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: V2.f$i */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatePeriod f10935i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10936j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(DatePeriod datePeriod, String str) {
            super(0);
            this.f10935i = datePeriod;
            this.f10936j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CompanyStatisticsViewModel.this.uiSettingsManager.mo32979T(this.f10935i);
            CompanyStatisticsViewModel.this.m12284l(this.f10936j);
        }
    }

    /* JADX INFO: renamed from: V2.f$j */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetworkTypeForUI f10938i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10939j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(NetworkTypeForUI networkTypeForUI, String str) {
            super(0);
            this.f10938i = networkTypeForUI;
            this.f10939j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CompanyStatisticsViewModel.this.uiSettingsManager.mo32991Z0(this.f10938i);
            CompanyStatisticsViewModel.this.m12284l(this.f10939j);
        }
    }

    /* JADX INFO: renamed from: V2.f$k */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ GroupedStatisticsSortedBy f10941i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10942j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(GroupedStatisticsSortedBy groupedStatisticsSortedBy, String str) {
            super(0);
            this.f10941i = groupedStatisticsSortedBy;
            this.f10942j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CompanyStatisticsViewModel.this.uiSettingsManager.mo33022y(this.f10941i);
            CompanyStatisticsViewModel.this.m12284l(this.f10942j);
        }
    }

    /* JADX INFO: renamed from: V2.f$l */
    /* JADX INFO: compiled from: CompanyStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ GroupedStatisticsSortedBy f10944i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10945j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(GroupedStatisticsSortedBy groupedStatisticsSortedBy, String str) {
            super(0);
            this.f10944i = groupedStatisticsSortedBy;
            this.f10945j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CompanyStatisticsViewModel.this.uiSettingsManager.mo32967J2(this.f10944i);
            CompanyStatisticsViewModel.this.m12284l(this.f10945j);
        }
    }

    public CompanyStatisticsViewModel(Links links, UiSettingsManager uiSettingsManager, StatisticsManager statisticsManager, AppsProvider appsProvider, IconsProvider iconsProvider, CompaniesDataProvider companiesDataProvider, Localization localization, Threading threading) {
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(iconsProvider, "iconsProvider");
        Intrinsics3.m34267g(companiesDataProvider, "companiesDataProvider");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(threading, "threading");
        this.uiSettingsManager = uiSettingsManager;
        this.statisticsManager = statisticsManager;
        this.appsProvider = appsProvider;
        this.iconsProvider = iconsProvider;
        this.companiesDataProvider = companiesDataProvider;
        this.localization = localization;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.assistant = new AppsAndCompaniesStatisticsAssistant(links.mo1619I(), statisticsManager.m16126G());
        this.singleThread = threading.mo34954b("company-statistics");
    }

    /* JADX INFO: renamed from: i */
    public final PrimitiveRanges3 m12281i(DatePeriod selectedDatePeriod, long startTimeForAllRequests) {
        int i10 = g.f10928a[selectedDatePeriod.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return DatePeriodExtensions.m28734b(selectedDatePeriod).m7719d();
        }
        if (i10 == 4) {
            return new PrimitiveRanges3(startTimeForAllRequests, System.currentTimeMillis());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: j */
    public final RealTimeLiveData<OptionalHolder<f>> m12282j() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: k */
    public final void m12283k(Company company, Function1<? super Drawable, Unit> block) {
        Intrinsics3.m34267g(company, "company");
        Intrinsics3.m34267g(block, "block");
        this.iconsProvider.m7005f(company.getName(), this.assistant.m12866g(company.getUrl()), block);
    }

    /* JADX INFO: renamed from: l */
    public final void m12284l(String companyName) {
        Intrinsics3.m34267g(companyName, "companyName");
        this.singleThread.mo34931d(new h(companyName));
    }

    /* JADX INFO: renamed from: m */
    public final void m12285m(String companyName, String domain, Function1<? super Drawable, Unit> block) {
        Intrinsics3.m34267g(companyName, "companyName");
        Intrinsics3.m34267g(domain, "domain");
        Intrinsics3.m34267g(block, "block");
        this.iconsProvider.m7005f(companyName, domain, block);
    }

    /* JADX INFO: renamed from: n */
    public final void m12286n(DatePeriod period, String companyName) {
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(companyName, "companyName");
        this.singleThread.mo34931d(new i(period, companyName));
    }

    /* JADX INFO: renamed from: o */
    public final void m12287o(NetworkTypeForUI networkType, String companyName) {
        Intrinsics3.m34267g(networkType, "networkType");
        Intrinsics3.m34267g(companyName, "companyName");
        this.singleThread.mo34931d(new j(networkType, companyName));
    }

    /* JADX INFO: renamed from: p */
    public final void m12288p(GroupedStatisticsSortedBy sortedBy, String companyName) {
        Intrinsics3.m34267g(sortedBy, "sortedBy");
        Intrinsics3.m34267g(companyName, "companyName");
        this.singleThread.mo34931d(new k(sortedBy, companyName));
    }

    /* JADX INFO: renamed from: q */
    public final void m12289q(GroupedStatisticsSortedBy sortedBy, String companyName) {
        Intrinsics3.m34267g(sortedBy, "sortedBy");
        Intrinsics3.m34267g(companyName, "companyName");
        this.singleThread.mo34931d(new l(sortedBy, companyName));
    }
}
