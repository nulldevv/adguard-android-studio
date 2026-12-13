package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DatePeriod;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p046F0.FullFunctionalityStrategy;
import p055G0.PlusStateExtensions;
import p118N0.ProtectionManager;
import p118N0.ProtectionStarter;
import p118N0.StateInfo;
import p199W0.StatisticsManager;
import p250b1.SimplifiedConnectionStatistics;
import p263c4.RealTimeLiveData;
import p281d1.UiSettingsManager;
import p309g.DatePeriodExtensions;
import p330i0.IntegrationFlowState;
import p330i0.IntegrationManager;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p432s2.Subscription2;
import p494y4.Holder;
import p494y4.OptionalHolder;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.w, reason: use source file name */
/* JADX INFO: compiled from: TvHomeViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0003*,.B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0014J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u0014J\r\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u0014J\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0014¢\u0006\u0004\b!\u0010\u0014J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u000205048\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R#\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0;048\u0006¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u00109R#\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018048\u0006¢\u0006\f\n\u0004\b?\u00107\u001a\u0004\b@\u00109R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020B048\u0006¢\u0006\f\n\u0004\b\u001f\u00107\u001a\u0004\bC\u00109R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020%0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010ER\u001a\u0010G\u001a\b\u0012\u0004\u0012\u0002050;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010ER\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010HR\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010KR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010KR\u0014\u0010N\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010KR\u0014\u0010O\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010KR$\u0010T\u001a\u0012\u0012\u0004\u0012\u00020Q0Pj\b\u0012\u0004\u0012\u00020Q`R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010S¨\u0006U"}, m19802d2 = {"Lb2/w;", "Landroidx/lifecycle/ViewModel;", "LW0/d;", "statisticsManager", "LE0/a;", "plusManager", "LN0/g;", "protectionManager", "Lp2/e;", "bus", "Li0/c;", "integrationManager", "Ld1/c;", "uiSettingsManager", "Lp2/M;", "threading", "<init>", "(LW0/d;LE0/a;LN0/g;Lp2/e;Li0/c;Ld1/c;Lp2/M;)V", "Lm6/E;", "v", "()V", "w", "u", "r", "Ly4/a;", "LN0/i;", "k", "()Ly4/a;", "t", "s", "", "j", "()Z", "onCleared", "stateInfo", "q", "(LN0/i;)V", "Lb2/w$c;", "n", "()Lb2/w$c;", "a", "LW0/d;", "b", "LE0/a;", "c", "LN0/g;", DateTokenConverter.CONVERTER_KEY, "Lp2/e;", "e", "Li0/c;", "f", "Ld1/c;", "Lc4/h;", "LF0/b;", "g", "Lc4/h;", "l", "()Lc4/h;", "fullFunctionalityStrategyLiveData", "Ly4/b;", "h", "o", "statisticsConfigurationLiveData", IntegerTokenConverter.CONVERTER_KEY, "m", "stateInfoLiveData", "Lb2/w$d;", "p", "uiEffectLiveData", "Ly4/b;", "statisticsConfigurationHolder", "fullFunctionalityStrategyHolder", "Ly4/a;", "stateInfoHolder", "Lp2/K;", "Lp2/K;", "singleThreadForStatistics", "singleThreadForPlusState", "singleThreadForStateInfo", "singleThreadForIntegration", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvHomeViewModel extends ViewModel {

    /* JADX INFO: renamed from: t */
    public static final AsyncLoggerDecorator f8228t = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvHomeViewModel.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionManager protectionManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<FullFunctionalityStrategy> fullFunctionalityStrategyLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<StatisticsConfiguration>> statisticsConfigurationLiveData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RealTimeLiveData<Holder<StateInfo>> stateInfoLiveData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RealTimeLiveData<d> uiEffectLiveData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final OptionalHolder<StatisticsConfiguration> statisticsConfigurationHolder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final OptionalHolder<FullFunctionalityStrategy> fullFunctionalityStrategyHolder;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Holder<StateInfo> stateInfoHolder;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForStatistics;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForPlusState;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForStateInfo;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForIntegration;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: b2.w$a */
    /* JADX INFO: compiled from: TvHomeViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public a(Object obj) {
            super(1, obj, TvHomeViewModel.class, "onProtectionStateInfoChanged", "onProtectionStateInfoChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m9982t(stateInfo);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m9982t(StateInfo p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvHomeViewModel) this.receiver).m9975q(p9);
        }
    }

    /* JADX INFO: renamed from: b2.w$c, reason: from toString */
    /* JADX INFO: compiled from: TvHomeViewModel.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016\"\u0004\b\u0019\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, m19802d2 = {"Lb2/w$c;", "", "", "savedDataUsage", "adsBlocked", "totalRequests", "trackersBlocked", "<init>", "(JJJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "f", "(J)V", "e", "c", "g", DateTokenConverter.CONVERTER_KEY, "h", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class StatisticsConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long savedDataUsage;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long adsBlocked;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public long totalRequests;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public long trackersBlocked;

        public StatisticsConfiguration(long j9, long j10, long j11, long j12) {
            this.savedDataUsage = j9;
            this.adsBlocked = j10;
            this.totalRequests = j11;
            this.trackersBlocked = j12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getAdsBlocked() {
            return this.adsBlocked;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSavedDataUsage() {
            return this.savedDataUsage;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getTotalRequests() {
            return this.totalRequests;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getTrackersBlocked() {
            return this.trackersBlocked;
        }

        /* JADX INFO: renamed from: e */
        public final void m9987e(long j9) {
            this.adsBlocked = j9;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StatisticsConfiguration)) {
                return false;
            }
            StatisticsConfiguration statisticsConfiguration = (StatisticsConfiguration) other;
            return this.savedDataUsage == statisticsConfiguration.savedDataUsage && this.adsBlocked == statisticsConfiguration.adsBlocked && this.totalRequests == statisticsConfiguration.totalRequests && this.trackersBlocked == statisticsConfiguration.trackersBlocked;
        }

        /* JADX INFO: renamed from: f */
        public final void m9988f(long j9) {
            this.savedDataUsage = j9;
        }

        /* JADX INFO: renamed from: g */
        public final void m9989g(long j9) {
            this.totalRequests = j9;
        }

        /* JADX INFO: renamed from: h */
        public final void m9990h(long j9) {
            this.trackersBlocked = j9;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.savedDataUsage) * 31) + Long.hashCode(this.adsBlocked)) * 31) + Long.hashCode(this.totalRequests)) * 31) + Long.hashCode(this.trackersBlocked);
        }

        public String toString() {
            return "StatisticsConfiguration(savedDataUsage=" + this.savedDataUsage + ", adsBlocked=" + this.adsBlocked + ", totalRequests=" + this.totalRequests + ", trackersBlocked=" + this.trackersBlocked + ")";
        }
    }

    /* JADX INFO: renamed from: b2.w$d */
    /* JADX INFO: compiled from: TvHomeViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m19802d2 = {"Lb2/w$d;", "", "a", "b", "Lb2/w$d$a;", "Lb2/w$d$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface d {

        /* JADX INFO: renamed from: b2.w$d$a */
        /* JADX INFO: compiled from: TvHomeViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/w$d$a;", "Lb2/w$d;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements d {

            /* JADX INFO: renamed from: a */
            public static final a f8251a = new a();
        }

        /* JADX INFO: renamed from: b2.w$d$b */
        /* JADX INFO: compiled from: TvHomeViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/w$d$b;", "Lb2/w$d;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements d {

            /* JADX INFO: renamed from: a */
            public static final b f8252a = new b();
        }
    }

    /* JADX INFO: renamed from: b2.w$e */
    /* JADX INFO: compiled from: TvHomeViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StateInfo f8253e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvHomeViewModel f8254i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(StateInfo stateInfo, TvHomeViewModel tvHomeViewModel) {
            super(0);
            this.f8253e = stateInfo;
            this.f8254i = tvHomeViewModel;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvHomeViewModel.f8228t.info("The protection state info received: " + this.f8253e);
            this.f8254i.stateInfoHolder.m26195b(this.f8253e);
            this.f8254i.m9971m().postValue(this.f8254i.stateInfoHolder);
        }
    }

    /* JADX INFO: renamed from: b2.w$f */
    /* JADX INFO: compiled from: TvHomeViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {
        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FullFunctionalityStrategy fullFunctionalityStrategyM1669b = PlusStateExtensions.m1669b(PlusManager.b.m1113a(TvHomeViewModel.this.plusManager, null, null, 3, null));
            if (Intrinsics.m19854a(fullFunctionalityStrategyM1669b, TvHomeViewModel.this.fullFunctionalityStrategyHolder.m26196a())) {
                return;
            }
            TvHomeViewModel.this.fullFunctionalityStrategyHolder.m26199d(fullFunctionalityStrategyM1669b);
            TvHomeViewModel.this.m9970l().postValue(fullFunctionalityStrategyM1669b);
        }
    }

    /* JADX INFO: renamed from: b2.w$g */
    /* JADX INFO: compiled from: TvHomeViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {
        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (TvHomeViewModel.this.uiSettingsManager.getStaleIntegrationDialogShownThisSession() || TvHomeViewModel.this.integrationManager.mo15577x1()) {
                return;
            }
            IntegrationFlowState integrationFlowStateM15573a = IntegrationFlowState.INSTANCE.m15573a(TvHomeViewModel.this.integrationManager.m15574D0());
            if (Intrinsics.m19854a(integrationFlowStateM15573a, IntegrationFlowState.a.f13877b)) {
                TvHomeViewModel.this.m9974p().postValue(d.a.f8251a);
            } else if (Intrinsics.m19854a(integrationFlowStateM15573a, IntegrationFlowState.f.f13881b)) {
                TvHomeViewModel.this.m9974p().postValue(d.b.f8252a);
            }
        }
    }

    /* JADX INFO: renamed from: b2.w$h */
    /* JADX INFO: compiled from: TvHomeViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {
        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvHomeViewModel.this.m9971m().postValue(TvHomeViewModel.this.stateInfoHolder);
        }
    }

    /* JADX INFO: renamed from: b2.w$i */
    /* JADX INFO: compiled from: TvHomeViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Unit> {
        public i() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvHomeViewModel.this.statisticsConfigurationHolder.m26199d(TvHomeViewModel.this.m9972n());
            TvHomeViewModel.this.m9973o().postValue(TvHomeViewModel.this.statisticsConfigurationHolder);
        }
    }

    public TvHomeViewModel(StatisticsManager statisticsManager, PlusManager plusManager, ProtectionManager protectionManager, Bus bus, IntegrationManager integrationManager, UiSettingsManager uiSettingsManager, Threading threading) {
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(protectionManager, "protectionManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(integrationManager, "integrationManager");
        Intrinsics.m19859f(uiSettingsManager, "uiSettingsManager");
        Intrinsics.m19859f(threading, "threading");
        this.statisticsManager = statisticsManager;
        this.plusManager = plusManager;
        this.protectionManager = protectionManager;
        this.bus = bus;
        this.integrationManager = integrationManager;
        this.uiSettingsManager = uiSettingsManager;
        this.fullFunctionalityStrategyLiveData = new RealTimeLiveData<>();
        this.statisticsConfigurationLiveData = new RealTimeLiveData<>();
        this.stateInfoLiveData = new RealTimeLiveData<>();
        this.uiEffectLiveData = new RealTimeLiveData<>();
        this.statisticsConfigurationHolder = new OptionalHolder<>(null, 1, null);
        this.fullFunctionalityStrategyHolder = new OptionalHolder<>(null, 1, null);
        this.stateInfoHolder = new Holder<>(new StateInfo(StateInfo.d.Stopped));
        this.singleThreadForStatistics = threading.mo22973b("home-statistics");
        this.singleThreadForPlusState = threading.mo22973b("home-plus-state");
        this.singleThreadForStateInfo = threading.mo22973b("home-state-info");
        this.singleThreadForIntegration = threading.mo22973b("home-integration");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo23021c(Reflection.m19809b(StateInfo.class), false, true, true, new a(this)));
        f8228t.info("Tv Home View Model is initialized");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9968j() {
        if (this.uiSettingsManager.getStaleIntegrationDialogShownThisSession()) {
            return false;
        }
        this.uiSettingsManager.mo14273B1(true);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final Holder<StateInfo> m9969k() {
        this.stateInfoHolder.m26195b(this.protectionManager.m4426s0());
        return this.stateInfoHolder;
    }

    /* JADX INFO: renamed from: l */
    public final RealTimeLiveData<FullFunctionalityStrategy> m9970l() {
        return this.fullFunctionalityStrategyLiveData;
    }

    /* JADX INFO: renamed from: m */
    public final RealTimeLiveData<Holder<StateInfo>> m9971m() {
        return this.stateInfoLiveData;
    }

    /* JADX INFO: renamed from: n */
    public final StatisticsConfiguration m9972n() {
        StatisticsConfiguration statisticsConfiguration = new StatisticsConfiguration(0L, 0L, 0L, 0L);
        for (SimplifiedConnectionStatistics simplifiedConnectionStatistics : this.statisticsManager.m7294x(DatePeriodExtensions.m14996a(DatePeriod.AllTime))) {
            statisticsConfiguration.m9988f(statisticsConfiguration.getSavedDataUsage() + simplifiedConnectionStatistics.getBytesSaved());
            statisticsConfiguration.m9987e(statisticsConfiguration.getAdsBlocked() + simplifiedConnectionStatistics.getBlockedAds());
            statisticsConfiguration.m9989g(statisticsConfiguration.getTotalRequests() + simplifiedConnectionStatistics.getTotalRequests());
            statisticsConfiguration.m9990h(statisticsConfiguration.getTrackersBlocked() + simplifiedConnectionStatistics.getBlockedTrackers());
        }
        return statisticsConfiguration;
    }

    /* JADX INFO: renamed from: o */
    public final RealTimeLiveData<OptionalHolder<StatisticsConfiguration>> m9973o() {
        return this.statisticsConfigurationLiveData;
    }

    @Override // androidx.p516lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m23025b(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: p */
    public final RealTimeLiveData<d> m9974p() {
        return this.uiEffectLiveData;
    }

    /* JADX INFO: renamed from: q */
    public final void m9975q(StateInfo stateInfo) {
        this.singleThreadForStateInfo.mo22949a(new e(stateInfo, this));
    }

    /* JADX INFO: renamed from: r */
    public final void m9976r() {
        this.singleThreadForPlusState.mo22949a(new f());
    }

    /* JADX INFO: renamed from: s */
    public final void m9977s() {
        this.singleThreadForIntegration.mo22949a(new g());
    }

    /* JADX INFO: renamed from: t */
    public final void m9978t() {
        this.singleThreadForStateInfo.mo22949a(new h());
    }

    /* JADX INFO: renamed from: u */
    public final void m9979u() {
        this.singleThreadForStatistics.mo22949a(new i());
    }

    /* JADX INFO: renamed from: v */
    public final void m9980v() {
        ProtectionStarter.a.m4492a(this.protectionManager, null, 1, null);
    }

    /* JADX INFO: renamed from: w */
    public final void m9981w() {
        this.protectionManager.m4403d1();
    }
}
