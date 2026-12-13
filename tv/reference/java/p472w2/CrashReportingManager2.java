package p472w2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p003A2.StringExtensions;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: w2.b, reason: use source file name */
/* JADX INFO: compiled from: CrashReportingManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 *2\u00020\u0001:\u0001\u001aB3\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010$R&\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, m19802d2 = {"Lw2/b;", "", "Lw2/e;", "_sentryApi", "Lw2/c;", "storage", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lm6/E;", "runSerially", "<init>", "(Lw2/e;Lw2/c;Lkotlin/jvm/functions/Function1;)V", "Lp2/M;", "threading", "(Lw2/e;Lw2/c;Lp2/M;)V", "", "", "j", "()Ljava/util/Map;", "m", "", "p", "()Z", "c", "()V", "a", "b", "o", "Lw2/a;", "k", "()Lw2/a;", "l", IntegerTokenConverter.CONVERTER_KEY, "Lw2/e;", "n", "()Lw2/e;", "Lw2/c;", "Lkotlin/jvm/functions/Function1;", "Lw2/d;", DateTokenConverter.CONVERTER_KEY, "Lw2/d;", "logPagesCollector", "e", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class CrashReportingManager2 {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f21261f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(CrashReportingManager2.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SentryApi _sentryApi;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CrashReportingManagerStorage storage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<InterfaceC0107a<Unit>, Unit> runSerially;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final LogPagesCollector logPagesCollector;

    /* JADX INFO: renamed from: w2.b$a */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC0107a<? extends Unit>, Unit> {
        public a(Object obj) {
            super(1, obj, SerialWorkExecutor.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m25635t(interfaceC0107a);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m25635t(InterfaceC0107a<Unit> p9) {
            Intrinsics.m19859f(p9, "p0");
            ((SerialWorkExecutor) this.receiver).mo22949a(p9);
        }
    }

    /* JADX INFO: renamed from: w2.b$c */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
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
            boolean zMo23837i = CrashReportingManager2.this.storage.mo23837i();
            if (zMo23837i == CrashReportingManager2.this.get_sentryApi().isEnabled()) {
                CrashReportingManager2.f21261f.debug("Sentry is already " + (zMo23837i ? "enabled" : "disabled") + ". Do nothing");
                return;
            }
            if (zMo23837i) {
                Logger2 logger2 = CrashReportingManager2.f21261f;
                try {
                    CrashReportingManager2.this.m25634o();
                    return;
                } catch (Throwable th) {
                    logger2.error("Sentry can't be initialized", th);
                    return;
                }
            }
            Logger2 logger3 = CrashReportingManager2.f21261f;
            try {
                CrashReportingManager2.this.m25630i();
            } catch (Throwable th2) {
                logger3.error("Sentry can't be closed", th2);
            }
        }
    }

    /* JADX INFO: renamed from: w2.b$d */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lw2/f;", "options", "Lm6/E;", "a", "(Lw2/f;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<SentryStartOptionsConfig, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m25636a(SentryStartOptionsConfig options) {
            Intrinsics.m19859f(options, "options");
            options.mo23852f(CrashReportingManager2.this.storage.mo23832d());
            options.mo23847a(CrashReportingManager2.this.storage.mo23836h());
            options.mo23850d(CrashReportingManager2.this.storage.mo23834f());
            options.mo23848b(true);
            options.mo23851e(true);
            options.mo23849c(false);
            options.mo23853g(false);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SentryStartOptionsConfig sentryStartOptionsConfig) {
            m25636a(sentryStartOptionsConfig);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: w2.b$e */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lw2/a;", "a", "()Lw2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<BeforeSendData> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BeforeSendData invoke() {
            return CrashReportingManager2.this.m25631k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CrashReportingManager2(SentryApi sentryApi, CrashReportingManagerStorage crashReportingManagerStorage, Function1<? super InterfaceC0107a<Unit>, Unit> function1) {
        this._sentryApi = sentryApi;
        this.storage = crashReportingManagerStorage;
        this.runSerially = function1;
        this.logPagesCollector = new LogPagesCollector(null, 1, null);
        f21261f.info("Crash Reporting Manager is initialized");
        m25629c();
    }

    /* JADX INFO: renamed from: c */
    public final void m25629c() {
        this.runSerially.invoke(new c());
    }

    /* JADX INFO: renamed from: i */
    public final void m25630i() {
        Logger2 logger2 = f21261f;
        logger2.info("Sentry is being closed");
        mo23820b();
        this._sentryApi.close();
        logger2.info("Sentry closed successfully");
    }

    /* JADX INFO: renamed from: j */
    public Map<String, String> mo23821j() {
        return Maps2.m21986h();
    }

    /* JADX INFO: renamed from: k */
    public final BeforeSendData m25631k() {
        String str;
        Map mapM21981c = MapsJVM.m21981c();
        String strMo23829a = this.storage.mo23829a();
        if (strMo23829a != null && (str = (String) StringExtensions.m110e(strMo23829a)) != null) {
            mapM21981c.put("developer.name", str);
        }
        return new BeforeSendData(MapsJVM.m21980b(mapM21981c), LogPagesCollector.m25638b(this.logPagesCollector, this.storage.mo23830b(), 0, 2, null));
    }

    /* JADX INFO: renamed from: l */
    public final Map<String, String> m25632l() {
        Map mapM21981c = MapsJVM.m21981c();
        mapM21981c.put("version.title", this.storage.mo23831c());
        mapM21981c.put("version.code", this.storage.mo23833e());
        mapM21981c.put("version.multikit", this.storage.mo23835g());
        return MapsJVM.m21980b(mapM21981c);
    }

    /* JADX INFO: renamed from: m */
    public Map<String, String> mo23822m() {
        return Maps2.m21986h();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final SentryApi get_sentryApi() {
        return this._sentryApi;
    }

    /* JADX INFO: renamed from: o */
    public final void m25634o() {
        if (!mo23823p()) {
            f21261f.info("Sentry initialization skipped by platform validation");
            return;
        }
        Logger2 logger2 = f21261f;
        logger2.info("Initializing Sentry");
        this._sentryApi.mo23845b(new d(), new e());
        this._sentryApi.mo23844a(Maps2.m21993o(m25632l(), mo23821j()), mo23822m());
        mo23819a();
        logger2.info("Sentry initialized successfully");
    }

    /* JADX INFO: renamed from: p */
    public boolean mo23823p() {
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CrashReportingManager2(SentryApi _sentryApi, CrashReportingManagerStorage storage, Threading threading) {
        this(_sentryApi, storage, new a(threading.mo22973b("crash-reporting-manager")));
        Intrinsics.m19859f(_sentryApi, "_sentryApi");
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(threading, "threading");
    }

    /* JADX INFO: renamed from: a */
    public void mo23819a() {
    }

    /* JADX INFO: renamed from: b */
    public void mo23820b() {
    }
}
