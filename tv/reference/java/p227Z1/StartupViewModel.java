package p227Z1;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p064H0.PlusState;
import p118N0.ProtectionStarter;
import p163S0.ProtectionSettingsManager;
import p181U0.SettingsManager;
import p263c4.RealTimeLiveData;
import p370m0.MigrationOutcomeKeeper;
import p371m1.ApplicationSpawnAwaiter;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p413q3.MigrationManager;
import p413q3.MigrationState;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Z1.b, reason: use source file name */
/* JADX INFO: compiled from: StartupViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 =2\u00020\u0001:\u0001/Bs\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u0019J\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\u00020\u0011*\u00020&H\u0002¢\u0006\u0004\b-\u0010)J\u0013\u0010.\u001a\u00020\u0011*\u00020&H\u0002¢\u0006\u0004\b.\u0010)R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00100R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00100R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00100R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00100R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001d0:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R(\u0010D\u001a\u0004\u0018\u00010\u001d2\b\u0010@\u001a\u0004\u0018\u00010\u001d8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010%R$\u0010H\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bE\u00109\u001a\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010JR\u0016\u0010L\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00109R\u0016\u0010M\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00109¨\u0006N"}, m19802d2 = {"LZ1/b;", "Landroidx/lifecycle/ViewModel;", "Lkotlin/Function0;", "Lq3/h;", "migrationManager", "Lm0/i;", "migrationOutcomeKeeper", "Lm1/a;", "applicationSpawnAwaiter", "LU0/a;", "settingsManager", "LE0/a;", "plusManager", "LS0/a;", "protectionSettingsManager", "LN0/h;", "protectionStarter", "", "androidTv", "Lp2/M;", "threading", "<init>", "(LB6/a;LB6/a;Lm1/a;LB6/a;LB6/a;LB6/a;LB6/a;ZLp2/M;)V", "Lm6/E;", "u", "()V", "v", "Lq3/k$a;", "finished", "LZ1/a;", "l", "(Lq3/k$a;)LZ1/a;", "succeeded", "fromReceipt", "p", "(ZZ)LZ1/a;", "w", "()LZ1/a;", "LH0/i;", "plusState", "q", "(LH0/i;)Z", "step", "t", "(LZ1/a;)V", "s", "r", "a", "LB6/a;", "b", "c", "Lm1/a;", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", "Z", "Lc4/h;", IntegerTokenConverter.CONVERTER_KEY, "Lc4/h;", "o", "()Lc4/h;", "stepLiveData", "<set-?>", "j", "LZ1/a;", "n", "lastStep", "k", "m", "()Z", "flowStarted", "Lp2/K;", "Lp2/K;", "singleThread", "migrationScreenShown", "outcomeFromReceipt", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StartupViewModel extends ViewModel {

    /* JADX INFO: renamed from: p */
    public static final Logger2 f6691p = LoggerFactory.f1319a.m1582b(Reflection.m19809b(StartupViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0107a<MigrationManager> migrationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC0107a<MigrationOutcomeKeeper> migrationOutcomeKeeper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ApplicationSpawnAwaiter applicationSpawnAwaiter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC0107a<SettingsManager> settingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC0107a<PlusManager> plusManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final InterfaceC0107a<ProtectionSettingsManager> protectionSettingsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final InterfaceC0107a<ProtectionStarter> protectionStarter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean androidTv;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RealTimeLiveData<StartupStep> stepLiveData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public volatile StartupStep lastStep;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public volatile boolean flowStarted;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean migrationScreenShown;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean outcomeFromReceipt;

    /* JADX INFO: renamed from: Z1.b$b */
    /* JADX INFO: compiled from: StartupViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MigrationState migrationStateMo21186b;
            MigrationState.a aVarMo21185a;
            StartupViewModel.this.lastStep = null;
            StartupViewModel.this.migrationScreenShown = false;
            Logger2 logger2 = StartupViewModel.f6691p;
            try {
                migrationStateMo21186b = ((MigrationManager) StartupViewModel.this.migrationManager.invoke()).mo21186b();
            } catch (Throwable th) {
                logger2.error("Failed to read the migration state", th);
                migrationStateMo21186b = null;
            }
            StartupViewModel.f6691p.info("Migration state before waiting: " + (migrationStateMo21186b != null ? migrationStateMo21186b.getExplanation() : null));
            if (!(migrationStateMo21186b instanceof MigrationState.a)) {
                StartupViewModel.this.m8345t(StartupStep.b.f6686a);
            }
            Logger2 logger3 = StartupViewModel.f6691p;
            StartupViewModel startupViewModel = StartupViewModel.this;
            try {
                startupViewModel.applicationSpawnAwaiter.mo21188a();
                aVarMo21185a = ((MigrationManager) startupViewModel.migrationManager.invoke()).mo21185a();
            } catch (Throwable th2) {
                logger3.error("The migration failed to produce an outcome", th2);
                aVarMo21185a = null;
            }
            StartupViewModel.f6691p.info("Migration resolved: " + (aVarMo21185a != null ? aVarMo21185a.getExplanation() : null));
            StartupViewModel startupViewModel2 = StartupViewModel.this;
            startupViewModel2.m8345t(startupViewModel2.m8337l(aVarMo21185a));
        }
    }

    /* JADX INFO: renamed from: Z1.b$c */
    /* JADX INFO: compiled from: StartupViewModel.kt */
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
            if (StartupViewModel.this.outcomeFromReceipt) {
                Logger2 logger2 = StartupViewModel.f6691p;
                StartupViewModel startupViewModel = StartupViewModel.this;
                try {
                    ((MigrationOutcomeKeeper) startupViewModel.migrationOutcomeKeeper.invoke()).mo21183b();
                    startupViewModel.outcomeFromReceipt = false;
                } catch (Throwable th) {
                    logger2.error("Failed to retire the migration receipt", th);
                }
            }
            StartupViewModel startupViewModel2 = StartupViewModel.this;
            startupViewModel2.m8345t(startupViewModel2.m8348w());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StartupViewModel(InterfaceC0107a<? extends MigrationManager> migrationManager, InterfaceC0107a<? extends MigrationOutcomeKeeper> migrationOutcomeKeeper, ApplicationSpawnAwaiter applicationSpawnAwaiter, InterfaceC0107a<? extends SettingsManager> settingsManager, InterfaceC0107a<? extends PlusManager> plusManager, InterfaceC0107a<? extends ProtectionSettingsManager> protectionSettingsManager, InterfaceC0107a<? extends ProtectionStarter> protectionStarter, boolean z9, Threading threading) {
        Intrinsics.m19859f(migrationManager, "migrationManager");
        Intrinsics.m19859f(migrationOutcomeKeeper, "migrationOutcomeKeeper");
        Intrinsics.m19859f(applicationSpawnAwaiter, "applicationSpawnAwaiter");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics.m19859f(protectionStarter, "protectionStarter");
        Intrinsics.m19859f(threading, "threading");
        this.migrationManager = migrationManager;
        this.migrationOutcomeKeeper = migrationOutcomeKeeper;
        this.applicationSpawnAwaiter = applicationSpawnAwaiter;
        this.settingsManager = settingsManager;
        this.plusManager = plusManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.protectionStarter = protectionStarter;
        this.androidTv = z9;
        this.stepLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("startup-view-model");
    }

    /* JADX INFO: renamed from: l */
    public final StartupStep m8337l(MigrationState.a finished) {
        Boolean boolMo21182a;
        Logger2 logger2 = f6691p;
        try {
            boolMo21182a = this.migrationOutcomeKeeper.invoke().mo21182a();
        } catch (Throwable th) {
            logger2.error("Failed to read the migration receipt", th);
            boolMo21182a = null;
        }
        f6691p.info("Migration outcome owed by the receipt: " + boolMo21182a);
        if (boolMo21182a != null) {
            return m8341p(boolMo21182a.booleanValue(), true);
        }
        return finished == null ? m8341p(false, false) : m8348w();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getFlowStarted() {
        return this.flowStarted;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final StartupStep getLastStep() {
        return this.lastStep;
    }

    /* JADX INFO: renamed from: o */
    public final RealTimeLiveData<StartupStep> m8340o() {
        return this.stepLiveData;
    }

    /* JADX INFO: renamed from: p */
    public final StartupStep m8341p(boolean succeeded, boolean fromReceipt) {
        this.migrationScreenShown = true;
        this.outcomeFromReceipt = fromReceipt;
        return new StartupStep.MigrationOutcome(succeeded);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m8342q(PlusState plusState) {
        return this.migrationScreenShown ? m8343r(plusState) : m8344s(plusState);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m8343r(PlusState plusState) {
        return plusState instanceof PlusState.Free;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m8344s(PlusState plusState) {
        if ((plusState instanceof PlusState.t) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.d) || (plusState instanceof PlusState.ExpiredLicense) || (plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.a) || (plusState instanceof PlusState.ExpiredTrial)) {
            return true;
        }
        if ((plusState instanceof PlusState.Trial) || (plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.CachedPaid) || (plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription)) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: t */
    public final void m8345t(StartupStep step) {
        if (step instanceof StartupStep.b) {
            this.migrationScreenShown = true;
        }
        this.lastStep = step;
        this.stepLiveData.postValue(step);
    }

    /* JADX INFO: renamed from: u */
    public final void m8346u() {
        this.flowStarted = true;
        this.lastStep = null;
        this.singleThread.mo22949a(new b());
    }

    /* JADX INFO: renamed from: v */
    public final void m8347v() {
        this.singleThread.mo22949a(new c());
    }

    /* JADX INFO: renamed from: w */
    public final StartupStep m8348w() {
        if (this.protectionSettingsManager.invoke().mo5915r()) {
            f6691p.info("Trying to start protection on the start-up flow");
            ProtectionStarter.a.m4492a(this.protectionStarter.invoke(), null, 1, null);
        }
        boolean z9 = this.androidTv && m8342q(PlusManager.b.m1113a(this.plusManager.invoke(), null, null, 3, null));
        if (this.settingsManager.invoke().mo6459s0()) {
            return z9 ? StartupStep.e.f6689a : StartupStep.a.f6685a;
        }
        return StartupStep.d.f6688a;
    }
}
