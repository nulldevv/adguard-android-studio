package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p064H0.PlusState;
import p137P1.LoginStrategy;
import p181U0.SettingsManager;
import p263c4.RealTimeLiveData;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.ScheduledWork;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p431s1.Links;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.q, reason: use source file name */
/* JADX INFO: compiled from: TvDialogQrLogInViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0002\u001a\u001cB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00102R\u0016\u00104\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010/¨\u00065"}, m19802d2 = {"Lb2/q;", "Landroidx/lifecycle/ViewModel;", "LE0/a;", "plusManager", "Ls1/h;", "links", "LU0/a;", "settingsManager", "Lp2/M;", "threading", "<init>", "(LE0/a;Ls1/h;LU0/a;Lp2/M;)V", "LP1/b;", "strategy", "Lm6/E;", "k", "(LP1/b;)V", "h", "()V", "onCleared", "LH0/i;", "plusState", "l", "(LH0/i;LP1/b;)V", IntegerTokenConverter.CONVERTER_KEY, "m", "a", "LE0/a;", "b", "Ls1/h;", "c", "LU0/a;", DateTokenConverter.CONVERTER_KEY, "Lp2/M;", "Lc4/h;", "Lb2/q$b;", "e", "Lc4/h;", "j", "()Lc4/h;", "configurationLiveData", "Lp2/K;", "f", "Lp2/K;", "singleThread", "", "g", "I", "checkLicenseCount", "Lp2/G;", "Lp2/G;", "checkLicenseTaskId", "checkLicenseGeneration", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogQrLogInViewModel extends ViewModel {

    /* JADX INFO: renamed from: k */
    public static final Logger2 f8110k = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvDialogQrLogInViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final RealTimeLiveData<Configuration> configurationLiveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int checkLicenseCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public ScheduledWork checkLicenseTaskId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int checkLicenseGeneration;

    /* JADX INFO: renamed from: b2.q$b, reason: from toString */
    /* JADX INFO: compiled from: TvDialogQrLogInViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, m19802d2 = {"Lb2/q$b;", "", "", "processed", "", "activateLicenseUrl", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean processed;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String activateLicenseUrl;

        public Configuration(boolean z9, String activateLicenseUrl) {
            Intrinsics.m19859f(activateLicenseUrl, "activateLicenseUrl");
            this.processed = z9;
            this.activateLicenseUrl = activateLicenseUrl;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getActivateLicenseUrl() {
            return this.activateLicenseUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getProcessed() {
            return this.processed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.processed == configuration.processed && Intrinsics.m19854a(this.activateLicenseUrl, configuration.activateLicenseUrl);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.processed) * 31) + this.activateLicenseUrl.hashCode();
        }

        public String toString() {
            return "Configuration(processed=" + this.processed + ", activateLicenseUrl=" + this.activateLicenseUrl + ")";
        }
    }

    /* JADX INFO: renamed from: b2.q$c */
    /* JADX INFO: compiled from: TvDialogQrLogInViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8122a;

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
            f8122a = iArr;
        }
    }

    /* JADX INFO: renamed from: b2.q$d */
    /* JADX INFO: compiled from: TvDialogQrLogInViewModel.kt */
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
            TvDialogQrLogInViewModel.this.m9879i();
        }
    }

    /* JADX INFO: renamed from: b2.q$e */
    /* JADX INFO: compiled from: TvDialogQrLogInViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LoginStrategy f8125i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(LoginStrategy loginStrategy) {
            super(0);
            this.f8125i = loginStrategy;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            boolean z9 = TvDialogQrLogInViewModel.this.m9880j().getValue() != null;
            TvDialogQrLogInViewModel tvDialogQrLogInViewModel = TvDialogQrLogInViewModel.this;
            tvDialogQrLogInViewModel.m9882l(PlusManager.b.m1113a(tvDialogQrLogInViewModel.plusManager, z9 ? PlusManager.a.b.C7663a.f923a : PlusManager.a.C7662a.f922a, null, 2, null), this.f8125i);
            TvDialogQrLogInViewModel.this.m9879i();
            TvDialogQrLogInViewModel.this.m9883m(this.f8125i);
        }
    }

    /* JADX INFO: renamed from: b2.q$f */
    /* JADX INFO: compiled from: TvDialogQrLogInViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f8127i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ LoginStrategy f8128j;

        /* JADX INFO: renamed from: b2.q$f$a */
        /* JADX INFO: compiled from: TvDialogQrLogInViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f8129e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvDialogQrLogInViewModel f8130i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ LoginStrategy f8131j;

            /* JADX INFO: renamed from: b2.q$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvDialogQrLogInViewModel.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class C7761a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f8132a;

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
                    f8132a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i9, TvDialogQrLogInViewModel tvDialogQrLogInViewModel, LoginStrategy loginStrategy) {
                super(0);
                this.f8129e = i9;
                this.f8130i = tvDialogQrLogInViewModel;
                this.f8131j = loginStrategy;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (this.f8129e != this.f8130i.checkLicenseGeneration) {
                    return;
                }
                TvDialogQrLogInViewModel.f8110k.info("Requesting plus state, strategy: " + this.f8131j);
                PlusState plusStateM1113a = PlusManager.b.m1113a(this.f8130i.plusManager, PlusManager.a.b.C7663a.f923a, null, 2, null);
                if (!(plusStateM1113a instanceof PlusState.t) && !(plusStateM1113a instanceof PlusState.Free) && !(plusStateM1113a instanceof PlusState.d) && !(plusStateM1113a instanceof PlusState.ExpiredLicense) && !(plusStateM1113a instanceof PlusState.BlockedLicense) && !(plusStateM1113a instanceof PlusState.BlockedTrial) && !(plusStateM1113a instanceof PlusState.a) && !(plusStateM1113a instanceof PlusState.ExpiredTrial)) {
                    if ((plusStateM1113a instanceof PlusState.Trial) || (plusStateM1113a instanceof PlusState.CachedTrial)) {
                        if (C7761a.f8132a[this.f8131j.ordinal()] == 2) {
                            this.f8130i.m9882l(plusStateM1113a, this.f8131j);
                            return;
                        }
                    } else if ((plusStateM1113a instanceof PlusState.CachedPaid) || (plusStateM1113a instanceof PlusState.PaidLicense) || (plusStateM1113a instanceof PlusState.PaidSubscription) || (plusStateM1113a instanceof PlusState.PastDueSubscription)) {
                        this.f8130i.m9882l(plusStateM1113a, this.f8131j);
                        return;
                    }
                }
                TvDialogQrLogInViewModel.f8110k.info("Reschedule requesting plus state again, it is still free");
                this.f8130i.m9883m(this.f8131j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i9, LoginStrategy loginStrategy) {
            super(0);
            this.f8127i = i9;
            this.f8128j = loginStrategy;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogQrLogInViewModel.this.singleThread.mo22949a(new a(this.f8127i, TvDialogQrLogInViewModel.this, this.f8128j));
        }
    }

    public TvDialogQrLogInViewModel(PlusManager plusManager, Links links, SettingsManager settingsManager, Threading threading) {
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(threading, "threading");
        this.plusManager = plusManager;
        this.links = links;
        this.settingsManager = settingsManager;
        this.threading = threading;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-dialog-qr-log-in-vm");
    }

    /* JADX INFO: renamed from: h */
    public final void m9878h() {
        this.singleThread.mo22949a(new d());
    }

    /* JADX INFO: renamed from: i */
    public final void m9879i() {
        this.checkLicenseCount = 0;
        this.checkLicenseGeneration++;
        ScheduledWork scheduledWork = this.checkLicenseTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.checkLicenseTaskId = null;
    }

    /* JADX INFO: renamed from: j */
    public final RealTimeLiveData<Configuration> m9880j() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: k */
    public final void m9881k(LoginStrategy strategy) {
        Intrinsics.m19859f(strategy, "strategy");
        this.singleThread.mo22949a(new e(strategy));
    }

    /* JADX INFO: renamed from: l */
    public final void m9882l(PlusState plusState, LoginStrategy strategy) {
        String strMo15077r = this.links.mo15077r(this.settingsManager.mo6427A0(), "tv_qr_login");
        boolean z9 = true;
        if (!(plusState instanceof PlusState.CachedPaid) && !(plusState instanceof PlusState.PaidLicense) && !(plusState instanceof PlusState.PaidSubscription) && !(plusState instanceof PlusState.PastDueSubscription)) {
            if ((plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.Trial)) {
                int i9 = c.f8122a[strategy.ordinal()];
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } else if (!(plusState instanceof PlusState.a) && !(plusState instanceof PlusState.BlockedLicense) && !(plusState instanceof PlusState.BlockedTrial) && !(plusState instanceof PlusState.d) && !(plusState instanceof PlusState.ExpiredLicense) && !(plusState instanceof PlusState.ExpiredTrial) && !(plusState instanceof PlusState.Free) && !(plusState instanceof PlusState.t)) {
                throw new NoWhenBranchMatchedException();
            }
            z9 = false;
        }
        this.configurationLiveData.postValue(new Configuration(z9, strMo15077r));
    }

    /* JADX INFO: renamed from: m */
    public final void m9883m(LoginStrategy strategy) {
        int i9 = this.checkLicenseCount + 1;
        this.checkLicenseCount = i9;
        if (i9 > 90) {
            f8110k.info("Too many attempts to check license, break it");
            return;
        }
        ScheduledWork scheduledWork = this.checkLicenseTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        int i10 = this.checkLicenseGeneration + 1;
        this.checkLicenseGeneration = i10;
        this.checkLicenseTaskId = this.threading.getBackground().mo22950d(10000L, new f(i10, strategy));
    }

    @Override // androidx.p516lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        m9878h();
    }
}
