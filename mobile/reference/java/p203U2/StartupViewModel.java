package p203U2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p101K0.PlusManager;
import p131N0.PlusState;
import p191T0.ProtectionStarter;
import p241Y0.ProtectionSettingsManager;
import p262a1.SettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p419n4.MigrationManager;
import p419n4.MigrationState;
import p459r0.MigrationOutcomeKeeper;
import p488t7.InterfaceC10177a;
import p504v1.ApplicationSpawnAwaiter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: U2.b, reason: use source file name */
/* JADX INFO: compiled from: StartupViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 =2\u00020\u0001:\u0001/Bs\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u0019J\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\u00020\u0011*\u00020&H\u0002¢\u0006\u0004\b-\u0010)J\u0013\u0010.\u001a\u00020\u0011*\u00020&H\u0002¢\u0006\u0004\b.\u0010)R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00100R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00100R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00100R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00100R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001d0:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R(\u0010D\u001a\u0004\u0018\u00010\u001d2\b\u0010@\u001a\u0004\u0018\u00010\u001d8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010%R$\u0010H\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bE\u00109\u001a\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010JR\u0016\u0010L\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00109R\u0016\u0010M\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00109¨\u0006N"}, m34209d2 = {"LU2/b;", "Landroidx/lifecycle/ViewModel;", "Lkotlin/Function0;", "Ln4/h;", "migrationManager", "Lr0/i;", "migrationOutcomeKeeper", "Lv1/a;", "applicationSpawnAwaiter", "La1/a;", "settingsManager", "LK0/a;", "plusManager", "LY0/c;", "protectionSettingsManager", "LT0/h;", "protectionStarter", "", "androidTv", "Lm3/N;", "threading", "<init>", "(Lt7/a;Lt7/a;Lv1/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;ZLm3/N;)V", "Le7/E;", "u", "()V", "v", "Ln4/k$a;", "finished", "LU2/a;", "l", "(Ln4/k$a;)LU2/a;", "succeeded", "fromReceipt", "p", "(ZZ)LU2/a;", "w", "()LU2/a;", "LN0/k;", "plusState", "q", "(LN0/k;)Z", "step", "t", "(LU2/a;)V", "s", "r", "a", "Lt7/a;", "b", "c", "Lv1/a;", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", "Z", "Lg5/l;", IntegerTokenConverter.CONVERTER_KEY, "Lg5/l;", "o", "()Lg5/l;", "stepLiveData", "<set-?>", "j", "LU2/a;", "n", "lastStep", "k", "m", "()Z", "flowStarted", "Lm3/L;", "Lm3/L;", "singleThread", "migrationScreenShown", "outcomeFromReceipt", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StartupViewModel extends ViewModel {

    /* JADX INFO: renamed from: p */
    public static final Logger2 f10318p = LoggerFactory.f756a.m1215b(Reflection.m34216b(StartupViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC10177a<MigrationManager> migrationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC10177a<MigrationOutcomeKeeper> migrationOutcomeKeeper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ApplicationSpawnAwaiter applicationSpawnAwaiter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC10177a<SettingsManager> settingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC10177a<PlusManager> plusManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final InterfaceC10177a<ProtectionSettingsManager> protectionSettingsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final InterfaceC10177a<ProtectionStarter> protectionStarter;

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

    /* JADX INFO: renamed from: U2.b$b */
    /* JADX INFO: compiled from: StartupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MigrationState migrationStateMo35394b;
            MigrationState.a aVarMo35393a;
            StartupViewModel.this.lastStep = null;
            StartupViewModel.this.migrationScreenShown = false;
            Logger2 logger2 = StartupViewModel.f10318p;
            try {
                migrationStateMo35394b = ((MigrationManager) StartupViewModel.this.migrationManager.invoke()).mo35394b();
            } catch (Throwable th) {
                logger2.error("Failed to read the migration state", th);
                migrationStateMo35394b = null;
            }
            StartupViewModel.f10318p.info("Migration state before waiting: " + (migrationStateMo35394b != null ? migrationStateMo35394b.getExplanation() : null));
            if (!(migrationStateMo35394b instanceof MigrationState.a)) {
                StartupViewModel.this.m11762t(StartupStep.b.f10313a);
            }
            Logger2 logger3 = StartupViewModel.f10318p;
            StartupViewModel startupViewModel = StartupViewModel.this;
            try {
                startupViewModel.applicationSpawnAwaiter.mo38822a();
                aVarMo35393a = ((MigrationManager) startupViewModel.migrationManager.invoke()).mo35393a();
            } catch (Throwable th2) {
                logger3.error("The migration failed to produce an outcome", th2);
                aVarMo35393a = null;
            }
            StartupViewModel.f10318p.info("Migration resolved: " + (aVarMo35393a != null ? aVarMo35393a.getExplanation() : null));
            StartupViewModel startupViewModel2 = StartupViewModel.this;
            startupViewModel2.m11762t(startupViewModel2.m11754l(aVarMo35393a));
        }
    }

    /* JADX INFO: renamed from: U2.b$c */
    /* JADX INFO: compiled from: StartupViewModel.kt */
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
            if (StartupViewModel.this.outcomeFromReceipt) {
                Logger2 logger2 = StartupViewModel.f10318p;
                StartupViewModel startupViewModel = StartupViewModel.this;
                try {
                    ((MigrationOutcomeKeeper) startupViewModel.migrationOutcomeKeeper.invoke()).mo37711b();
                    startupViewModel.outcomeFromReceipt = false;
                } catch (Throwable th) {
                    logger2.error("Failed to retire the migration receipt", th);
                }
            }
            StartupViewModel startupViewModel2 = StartupViewModel.this;
            startupViewModel2.m11762t(startupViewModel2.m11765w());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StartupViewModel(InterfaceC10177a<? extends MigrationManager> migrationManager, InterfaceC10177a<? extends MigrationOutcomeKeeper> migrationOutcomeKeeper, ApplicationSpawnAwaiter applicationSpawnAwaiter, InterfaceC10177a<? extends SettingsManager> settingsManager, InterfaceC10177a<? extends PlusManager> plusManager, InterfaceC10177a<? extends ProtectionSettingsManager> protectionSettingsManager, InterfaceC10177a<? extends ProtectionStarter> protectionStarter, boolean z9, Threading threading) {
        Intrinsics3.m34267g(migrationManager, "migrationManager");
        Intrinsics3.m34267g(migrationOutcomeKeeper, "migrationOutcomeKeeper");
        Intrinsics3.m34267g(applicationSpawnAwaiter, "applicationSpawnAwaiter");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(protectionStarter, "protectionStarter");
        Intrinsics3.m34267g(threading, "threading");
        this.migrationManager = migrationManager;
        this.migrationOutcomeKeeper = migrationOutcomeKeeper;
        this.applicationSpawnAwaiter = applicationSpawnAwaiter;
        this.settingsManager = settingsManager;
        this.plusManager = plusManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.protectionStarter = protectionStarter;
        this.androidTv = z9;
        this.stepLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("startup-view-model");
    }

    /* JADX INFO: renamed from: l */
    public final StartupStep m11754l(MigrationState.a finished) {
        Boolean boolMo37710a;
        Logger2 logger2 = f10318p;
        try {
            boolMo37710a = this.migrationOutcomeKeeper.invoke().mo37710a();
        } catch (Throwable th) {
            logger2.error("Failed to read the migration receipt", th);
            boolMo37710a = null;
        }
        f10318p.info("Migration outcome owed by the receipt: " + boolMo37710a);
        if (boolMo37710a != null) {
            return m11758p(boolMo37710a.booleanValue(), true);
        }
        return finished == null ? m11758p(false, false) : m11765w();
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
    public final RealTimeLiveData<StartupStep> m11757o() {
        return this.stepLiveData;
    }

    /* JADX INFO: renamed from: p */
    public final StartupStep m11758p(boolean succeeded, boolean fromReceipt) {
        this.migrationScreenShown = true;
        this.outcomeFromReceipt = fromReceipt;
        return new StartupStep.MigrationOutcome(succeeded);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m11759q(PlusState plusState) {
        return this.migrationScreenShown ? m11760r(plusState) : m11761s(plusState);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m11760r(PlusState plusState) {
        return plusState instanceof PlusState.Free;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m11761s(PlusState plusState) {
        if ((plusState instanceof PlusState.t) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.d) || (plusState instanceof PlusState.ExpiredLicense) || (plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.a) || (plusState instanceof PlusState.ExpiredTrial)) {
            return true;
        }
        if ((plusState instanceof PlusState.Trial) || (plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.CachedPaid) || (plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription)) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: t */
    public final void m11762t(StartupStep step) {
        if (step instanceof StartupStep.b) {
            this.migrationScreenShown = true;
        }
        this.lastStep = step;
        this.stepLiveData.postValue(step);
    }

    /* JADX INFO: renamed from: u */
    public final void m11763u() {
        this.flowStarted = true;
        this.lastStep = null;
        this.singleThread.mo34931d(new b());
    }

    /* JADX INFO: renamed from: v */
    public final void m11764v() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: w */
    public final StartupStep m11765w() {
        if (this.protectionSettingsManager.invoke().mo13707d0()) {
            f10318p.info("Trying to start protection on the start-up flow");
            ProtectionStarter.a.m11396a(this.protectionStarter.invoke(), null, 1, null);
        }
        boolean z9 = this.androidTv && m11759q(PlusManager.b.m7019a(this.plusManager.invoke(), null, null, 3, null));
        if (this.settingsManager.invoke().mo14301z3()) {
            return z9 ? StartupStep.e.f10316a : StartupStep.a.f10312a;
        }
        return StartupStep.d.f10315a;
    }
}
