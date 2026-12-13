package p209X1;

import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DatePeriod;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p064H0.FunctionalityAvailableStateChanged;
import p118N0.ProtectionManager;
import p199W0.StatisticsManager;
import p250b1.SimplifiedConnectionStatistics;
import p263c4.RealTimeLiveData;
import p281d1.UiSettingsManager;
import p309g.DatePeriodExtensions;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p432s2.Subscription2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: X1.b, reason: use source file name */
/* JADX INFO: compiled from: TvLicenseOrTrialExpiredViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001eB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00190&8\u0006¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020+0&8\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b,\u0010)R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010/R$\u00105\u001a\u0012\u0012\u0004\u0012\u00020201j\b\u0012\u0004\u0012\u000202`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00104¨\u00066"}, m19802d2 = {"LX1/b;", "Landroidx/lifecycle/ViewModel;", "LW0/d;", "statisticsManager", "Ld1/c;", "uiSettingsManager", "LN0/g;", "protectionManager", "LE0/a;", "plusManager", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(LW0/d;Ld1/c;LN0/g;LE0/a;Lp2/e;Lp2/M;)V", "Lm6/E;", "k", "()V", IntegerTokenConverter.CONVERTER_KEY, "onCleared", "LH0/c;", NotificationCompat.CATEGORY_EVENT, "j", "(LH0/c;)V", "LX1/b$b;", "f", "()LX1/b$b;", "a", "LW0/d;", "b", "Ld1/c;", "c", "LN0/g;", DateTokenConverter.CONVERTER_KEY, "LE0/a;", "e", "Lp2/e;", "Lc4/h;", "Lc4/h;", "h", "()Lc4/h;", "statisticsConfigurationLiveData", "", "g", "licenseActivatedLiveData", "Lp2/K;", "Lp2/K;", "singleThread", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvLicenseOrTrialExpiredViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionManager protectionManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final RealTimeLiveData<StatisticsConfiguration> statisticsConfigurationLiveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<Boolean> licenseActivatedLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: X1.b$a */
    /* JADX INFO: compiled from: TvLicenseOrTrialExpiredViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<FunctionalityAvailableStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, TvLicenseOrTrialExpiredViewModel.class, "onFunctionalityAvailableStateChanged", "onFunctionalityAvailableStateChanged(Lcom/adguard/android/management/plus/support/FunctionalityAvailableStateChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FunctionalityAvailableStateChanged functionalityAvailableStateChanged) {
            m7477t(functionalityAvailableStateChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m7477t(FunctionalityAvailableStateChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvLicenseOrTrialExpiredViewModel) this.receiver).m7475j(p9);
        }
    }

    /* JADX INFO: renamed from: X1.b$b, reason: from toString */
    /* JADX INFO: compiled from: TvLicenseOrTrialExpiredViewModel.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, m19802d2 = {"LX1/b$b;", "", "", "savedDataUsage", "totalBlocked", "blockedAds", "blockedTrackers", "<init>", "(JJJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "g", "(J)V", "b", DateTokenConverter.CONVERTER_KEY, "h", "e", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class StatisticsConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long savedDataUsage;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long totalBlocked;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public long blockedAds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public long blockedTrackers;

        public StatisticsConfiguration(long j9, long j10, long j11, long j12) {
            this.savedDataUsage = j9;
            this.totalBlocked = j10;
            this.blockedAds = j11;
            this.blockedTrackers = j12;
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
        public final long getSavedDataUsage() {
            return this.savedDataUsage;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getTotalBlocked() {
            return this.totalBlocked;
        }

        /* JADX INFO: renamed from: e */
        public final void m7482e(long j9) {
            this.blockedAds = j9;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StatisticsConfiguration)) {
                return false;
            }
            StatisticsConfiguration statisticsConfiguration = (StatisticsConfiguration) other;
            return this.savedDataUsage == statisticsConfiguration.savedDataUsage && this.totalBlocked == statisticsConfiguration.totalBlocked && this.blockedAds == statisticsConfiguration.blockedAds && this.blockedTrackers == statisticsConfiguration.blockedTrackers;
        }

        /* JADX INFO: renamed from: f */
        public final void m7483f(long j9) {
            this.blockedTrackers = j9;
        }

        /* JADX INFO: renamed from: g */
        public final void m7484g(long j9) {
            this.savedDataUsage = j9;
        }

        /* JADX INFO: renamed from: h */
        public final void m7485h(long j9) {
            this.totalBlocked = j9;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.savedDataUsage) * 31) + Long.hashCode(this.totalBlocked)) * 31) + Long.hashCode(this.blockedAds)) * 31) + Long.hashCode(this.blockedTrackers);
        }

        public String toString() {
            return "StatisticsConfiguration(savedDataUsage=" + this.savedDataUsage + ", totalBlocked=" + this.totalBlocked + ", blockedAds=" + this.blockedAds + ", blockedTrackers=" + this.blockedTrackers + ")";
        }
    }

    /* JADX INFO: renamed from: X1.b$c */
    /* JADX INFO: compiled from: TvLicenseOrTrialExpiredViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvLicenseOrTrialExpiredViewModel.this.protectionManager.m4403d1();
            TvLicenseOrTrialExpiredViewModel.this.plusManager.mo1107B0();
        }
    }

    /* JADX INFO: renamed from: X1.b$d */
    /* JADX INFO: compiled from: TvLicenseOrTrialExpiredViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvLicenseOrTrialExpiredViewModel.this.uiSettingsManager.mo14274D1(true);
            TvLicenseOrTrialExpiredViewModel.this.m7473h().postValue(TvLicenseOrTrialExpiredViewModel.this.m7471f());
        }
    }

    public TvLicenseOrTrialExpiredViewModel(StatisticsManager statisticsManager, UiSettingsManager uiSettingsManager, ProtectionManager protectionManager, PlusManager plusManager, Bus bus, Threading threading) {
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        Intrinsics.m19859f(uiSettingsManager, "uiSettingsManager");
        Intrinsics.m19859f(protectionManager, "protectionManager");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.statisticsManager = statisticsManager;
        this.uiSettingsManager = uiSettingsManager;
        this.protectionManager = protectionManager;
        this.plusManager = plusManager;
        this.bus = bus;
        this.statisticsConfigurationLiveData = new RealTimeLiveData<>();
        this.licenseActivatedLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-license_or_trial_expired-view-model");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo23021c(Reflection.m19809b(FunctionalityAvailableStateChanged.class), false, true, true, new a(this)));
    }

    /* JADX INFO: renamed from: f */
    public final StatisticsConfiguration m7471f() {
        StatisticsConfiguration statisticsConfiguration = new StatisticsConfiguration(0L, 0L, 0L, 0L);
        for (SimplifiedConnectionStatistics simplifiedConnectionStatistics : this.statisticsManager.m7294x(DatePeriodExtensions.m14996a(DatePeriod.AllTime))) {
            statisticsConfiguration.m7484g(statisticsConfiguration.getSavedDataUsage() + simplifiedConnectionStatistics.getBytesSaved());
            statisticsConfiguration.m7485h(statisticsConfiguration.getTotalBlocked() + simplifiedConnectionStatistics.getBlockedAds() + simplifiedConnectionStatistics.getBlockedTrackers() + simplifiedConnectionStatistics.getBlockedThreats());
            statisticsConfiguration.m7482e(statisticsConfiguration.getBlockedAds() + simplifiedConnectionStatistics.getBlockedAds());
            statisticsConfiguration.m7483f(statisticsConfiguration.getBlockedTrackers() + simplifiedConnectionStatistics.getBlockedTrackers());
        }
        return statisticsConfiguration;
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<Boolean> m7472g() {
        return this.licenseActivatedLiveData;
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<StatisticsConfiguration> m7473h() {
        return this.statisticsConfigurationLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final void m7474i() {
        this.singleThread.mo22949a(new c());
    }

    /* JADX INFO: renamed from: j */
    public final void m7475j(FunctionalityAvailableStateChanged event) {
        this.licenseActivatedLiveData.postValue(Boolean.valueOf(event.getNew()));
    }

    /* JADX INFO: renamed from: k */
    public final void m7476k() {
        this.singleThread.mo22949a(new d());
    }

    @Override // androidx.p516lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m23025b(this.bus, this.subscriptions, false, 2, null);
    }
}
