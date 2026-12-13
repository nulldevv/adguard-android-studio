package p251b2;

import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p046F0.ExtTrialInfo;
import p064H0.PlusState;
import p064H0.PlusStateChanged;
import p137P1.ActivationStrategy;
import p137P1.LoginStrategy;
import p181U0.SettingsManager;
import p263c4.RealTimeLiveData;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.ScheduledWork;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p432s2.Subscription2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.y, reason: use source file name */
/* JADX INFO: compiled from: TvLogInViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0003\"$&B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010:R\u0016\u0010<\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00107R$\u0010A\u001a\u0012\u0012\u0004\u0012\u00020>0=j\b\u0012\u0004\u0012\u00020>`?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010@¨\u0006B"}, m19802d2 = {"Lb2/y;", "Landroidx/lifecycle/ViewModel;", "LE0/a;", "plusManager", "Ls1/h;", "links", "LU0/a;", "settingsManager", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(LE0/a;Ls1/h;LU0/a;Lp2/e;Lp2/M;)V", "Lm6/E;", "j", "()V", "LH0/j;", NotificationCompat.CATEGORY_EVENT, "l", "(LH0/j;)V", "LP1/b;", "strategy", "p", "(LP1/b;)V", "m", IntegerTokenConverter.CONVERTER_KEY, "onCleared", "LH0/i;", "plusState", "o", "(LH0/i;)V", "a", "LE0/a;", "b", "Ls1/h;", "c", "LU0/a;", DateTokenConverter.CONVERTER_KEY, "Lp2/e;", "e", "Lp2/M;", "Lc4/h;", "Lb2/y$c;", "f", "Lc4/h;", "k", "()Lc4/h;", "configurationLiveData", "Lp2/K;", "g", "Lp2/K;", "singleThread", "", "h", "I", "checkLicenseCount", "Lp2/G;", "Lp2/G;", "checkLicenseTaskId", "checkLicenseGeneration", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvLogInViewModel extends ViewModel {

    /* JADX INFO: renamed from: m */
    public static final Logger2 f8265m = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvLogInViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final p431s1.Links links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final RealTimeLiveData<c> configurationLiveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int checkLicenseCount;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ScheduledWork checkLicenseTaskId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int checkLicenseGeneration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: b2.y$a */
    /* JADX INFO: compiled from: TvLogInViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PlusStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, TvLogInViewModel.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlusStateChanged plusStateChanged) {
            m10010t(plusStateChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10010t(PlusStateChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvLogInViewModel) this.receiver).m10003l(p9);
        }
    }

    /* JADX INFO: renamed from: b2.y$c */
    /* JADX INFO: compiled from: TvLogInViewModel.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\u000bB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, m19802d2 = {"Lb2/y$c;", "", "Lb2/y$d;", "links", "", "trialDays", "<init>", "(Lb2/y$d;I)V", "a", "Lb2/y$d;", "()Lb2/y$d;", "b", "I", "()I", "Lb2/y$c$a;", "Lb2/y$c$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Links links;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int trialDays;

        /* JADX INFO: renamed from: b2.y$c$a */
        /* JADX INFO: compiled from: TvLogInViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, m19802d2 = {"Lb2/y$c$a;", "Lb2/y$c;", "LP1/a;", "strategy", "Lb2/y$d;", "links", "", "trialDays", "<init>", "(LP1/a;Lb2/y$d;I)V", "c", "LP1/a;", "()LP1/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends c {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final ActivationStrategy strategy;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ActivationStrategy strategy, Links links, int i9) {
                super(links, i9, null);
                Intrinsics.m19859f(strategy, "strategy");
                Intrinsics.m19859f(links, "links");
                this.strategy = strategy;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final ActivationStrategy getStrategy() {
                return this.strategy;
            }
        }

        /* JADX INFO: renamed from: b2.y$c$b */
        /* JADX INFO: compiled from: TvLogInViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Lb2/y$c$b;", "Lb2/y$c;", "Lb2/y$d;", "links", "", "trialDays", "<init>", "(Lb2/y$d;I)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b extends c {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Links links, int i9) {
                super(links, i9, null);
                Intrinsics.m19859f(links, "links");
            }
        }

        public /* synthetic */ c(Links links, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this(links, i9);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Links getLinks() {
            return this.links;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getTrialDays() {
            return this.trialDays;
        }

        public c(Links links, int i9) {
            this.links = links;
            this.trialDays = i9;
        }
    }

    /* JADX INFO: renamed from: b2.y$d, reason: from toString */
    /* JADX INFO: compiled from: TvLogInViewModel.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, m19802d2 = {"Lb2/y$d;", "", "", "activateTrialUrl", "buyLicenseUrl", "activateLicenseUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "getActivateLicenseUrl", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Links {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String activateTrialUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String buyLicenseUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String activateLicenseUrl;

        public Links(String activateTrialUrl, String buyLicenseUrl, String activateLicenseUrl) {
            Intrinsics.m19859f(activateTrialUrl, "activateTrialUrl");
            Intrinsics.m19859f(buyLicenseUrl, "buyLicenseUrl");
            Intrinsics.m19859f(activateLicenseUrl, "activateLicenseUrl");
            this.activateTrialUrl = activateTrialUrl;
            this.buyLicenseUrl = buyLicenseUrl;
            this.activateLicenseUrl = activateLicenseUrl;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getActivateTrialUrl() {
            return this.activateTrialUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getBuyLicenseUrl() {
            return this.buyLicenseUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Links)) {
                return false;
            }
            Links links = (Links) other;
            return Intrinsics.m19854a(this.activateTrialUrl, links.activateTrialUrl) && Intrinsics.m19854a(this.buyLicenseUrl, links.buyLicenseUrl) && Intrinsics.m19854a(this.activateLicenseUrl, links.activateLicenseUrl);
        }

        public int hashCode() {
            return (((this.activateTrialUrl.hashCode() * 31) + this.buyLicenseUrl.hashCode()) * 31) + this.activateLicenseUrl.hashCode();
        }

        public String toString() {
            return "Links(activateTrialUrl=" + this.activateTrialUrl + ", buyLicenseUrl=" + this.buyLicenseUrl + ", activateLicenseUrl=" + this.activateLicenseUrl + ")";
        }
    }

    /* JADX INFO: renamed from: b2.y$e */
    /* JADX INFO: compiled from: TvLogInViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvLogInViewModel.this.m10002j();
        }
    }

    /* JADX INFO: renamed from: b2.y$f */
    /* JADX INFO: compiled from: TvLogInViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PlusStateChanged f8285i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(PlusStateChanged plusStateChanged) {
            super(0);
            this.f8285i = plusStateChanged;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvLogInViewModel.this.m10009o(this.f8285i.getNew());
        }
    }

    /* JADX INFO: renamed from: b2.y$g */
    /* JADX INFO: compiled from: TvLogInViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LoginStrategy f8287i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(LoginStrategy loginStrategy) {
            super(0);
            this.f8287i = loginStrategy;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            boolean z9 = TvLogInViewModel.this.m10007k().getValue() != null;
            TvLogInViewModel tvLogInViewModel = TvLogInViewModel.this;
            tvLogInViewModel.m10009o(PlusManager.b.m1113a(tvLogInViewModel.plusManager, z9 ? PlusManager.a.b.C7663a.f923a : PlusManager.a.C7662a.f922a, null, 2, null));
            TvLogInViewModel.this.m10002j();
            TvLogInViewModel.this.m10005p(this.f8287i);
        }
    }

    /* JADX INFO: renamed from: b2.y$h */
    /* JADX INFO: compiled from: TvLogInViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f8289i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ LoginStrategy f8290j;

        /* JADX INFO: renamed from: b2.y$h$a */
        /* JADX INFO: compiled from: TvLogInViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f8291e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvLogInViewModel f8292i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ LoginStrategy f8293j;

            /* JADX INFO: renamed from: b2.y$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvLogInViewModel.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class C7768a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f8294a;

                static {
                    int[] iArr = new int[LoginStrategy.values().length];
                    try {
                        iArr[LoginStrategy.LicenseOnly.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[LoginStrategy.All.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f8294a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i9, TvLogInViewModel tvLogInViewModel, LoginStrategy loginStrategy) {
                super(0);
                this.f8291e = i9;
                this.f8292i = tvLogInViewModel;
                this.f8293j = loginStrategy;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (this.f8291e != this.f8292i.checkLicenseGeneration) {
                    return;
                }
                TvLogInViewModel.f8265m.info("Requesting plus state, strategy: " + this.f8293j);
                PlusState plusStateM1113a = PlusManager.b.m1113a(this.f8292i.plusManager, PlusManager.a.b.C7663a.f923a, null, 2, null);
                if (!(plusStateM1113a instanceof PlusState.t) && !(plusStateM1113a instanceof PlusState.Free) && !(plusStateM1113a instanceof PlusState.d) && !(plusStateM1113a instanceof PlusState.ExpiredLicense) && !(plusStateM1113a instanceof PlusState.BlockedLicense) && !(plusStateM1113a instanceof PlusState.BlockedTrial) && !(plusStateM1113a instanceof PlusState.a) && !(plusStateM1113a instanceof PlusState.ExpiredTrial)) {
                    if ((plusStateM1113a instanceof PlusState.Trial) || (plusStateM1113a instanceof PlusState.CachedTrial)) {
                        if (C7768a.f8294a[this.f8293j.ordinal()] == 2) {
                            this.f8292i.m10009o(plusStateM1113a);
                            return;
                        }
                    } else if ((plusStateM1113a instanceof PlusState.CachedPaid) || (plusStateM1113a instanceof PlusState.PaidLicense) || (plusStateM1113a instanceof PlusState.PaidSubscription) || (plusStateM1113a instanceof PlusState.PastDueSubscription)) {
                        this.f8292i.m10009o(plusStateM1113a);
                        return;
                    }
                }
                TvLogInViewModel.f8265m.info("Reschedule requesting plus state again, it is still free");
                this.f8292i.m10005p(this.f8293j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i9, LoginStrategy loginStrategy) {
            super(0);
            this.f8289i = i9;
            this.f8290j = loginStrategy;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvLogInViewModel.this.singleThread.mo22949a(new a(this.f8289i, TvLogInViewModel.this, this.f8290j));
        }
    }

    public TvLogInViewModel(PlusManager plusManager, p431s1.Links links, SettingsManager settingsManager, Bus bus, Threading threading) {
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.plusManager = plusManager;
        this.links = links;
        this.settingsManager = settingsManager;
        this.bus = bus;
        this.threading = threading;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-log-in-vm");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo23021c(Reflection.m19809b(PlusStateChanged.class), false, true, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m10002j() {
        this.checkLicenseCount = 0;
        this.checkLicenseGeneration++;
        ScheduledWork scheduledWork = this.checkLicenseTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.checkLicenseTaskId = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m10003l(PlusStateChanged event) {
        this.singleThread.mo22949a(new f(event));
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m10004n(TvLogInViewModel tvLogInViewModel, LoginStrategy loginStrategy, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            loginStrategy = LoginStrategy.All;
        }
        tvLogInViewModel.m10008m(loginStrategy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m10005p(LoginStrategy strategy) {
        int i9 = this.checkLicenseCount + 1;
        this.checkLicenseCount = i9;
        if (i9 > 90) {
            f8265m.info("Too many attempts to check license, break it");
            return;
        }
        ScheduledWork scheduledWork = this.checkLicenseTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        int i10 = this.checkLicenseGeneration + 1;
        this.checkLicenseGeneration = i10;
        this.checkLicenseTaskId = this.threading.getBackground().mo22950d(10000L, new h(i10, strategy));
    }

    /* JADX INFO: renamed from: i */
    public final void m10006i() {
        this.singleThread.mo22949a(new e());
    }

    /* JADX INFO: renamed from: k */
    public final RealTimeLiveData<c> m10007k() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: m */
    public final void m10008m(LoginStrategy strategy) {
        Intrinsics.m19859f(strategy, "strategy");
        this.singleThread.mo22949a(new g(strategy));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX INFO: renamed from: o */
    public final void m10009o(PlusState plusState) {
        int iIntValue;
        c aVar;
        ExtTrialInfo extTrialInfo;
        Integer durationInDays;
        String strMo15066g = this.links.mo15066g(this.settingsManager.mo6427A0(), "tv_login");
        String strMo15077r = this.links.mo15077r(this.settingsManager.mo6427A0(), "tv_login");
        String strMo15079t = this.links.mo15079t("", this.settingsManager.mo6427A0(), this.settingsManager.mo6461v0());
        boolean z9 = plusState instanceof PlusState.Free;
        PlusState.Free free = z9 ? (PlusState.Free) plusState : null;
        if (free == null || (extTrialInfo = free.getExtTrialInfo()) == null || (durationInDays = extTrialInfo.getDurationInDays()) == null) {
            iIntValue = 0;
        } else {
            Integer num = durationInDays.intValue() > 0 ? durationInDays : null;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        }
        RealTimeLiveData<c> realTimeLiveData = this.configurationLiveData;
        if ((plusState instanceof PlusState.CachedPaid) || (plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription)) {
            aVar = new c.a(ActivationStrategy.License, new Links(strMo15066g, strMo15079t, strMo15077r), iIntValue);
        } else if ((plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.Trial)) {
            aVar = new c.a(ActivationStrategy.Trial, new Links(strMo15066g, strMo15079t, strMo15077r), iIntValue);
        } else {
            if (!(plusState instanceof PlusState.a) && !(plusState instanceof PlusState.BlockedLicense) && !(plusState instanceof PlusState.BlockedTrial) && !(plusState instanceof PlusState.d) && !(plusState instanceof PlusState.ExpiredLicense) && !(plusState instanceof PlusState.ExpiredTrial) && !z9 && !(plusState instanceof PlusState.t)) {
                throw new NoWhenBranchMatchedException();
            }
            aVar = new c.b(new Links(strMo15066g, strMo15079t, strMo15077r), iIntValue);
        }
        realTimeLiveData.postValue(aVar);
    }

    @Override // androidx.p516lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m23025b(this.bus, this.subscriptions, false, 2, null);
        m10006i();
    }
}
