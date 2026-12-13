package p484t3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p528x3.StringExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t3.b, reason: use source file name */
/* JADX INFO: compiled from: CrashReportingManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 *2\u00020\u0001:\u0001\u001aB3\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010$R&\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, m34209d2 = {"Lt3/b;", "", "Lt3/e;", "_sentryApi", "Lt3/c;", "storage", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "runSerially", "<init>", "(Lt3/e;Lt3/c;Lkotlin/jvm/functions/Function1;)V", "Lm3/N;", "threading", "(Lt3/e;Lt3/c;Lm3/N;)V", "", "", "j", "()Ljava/util/Map;", "m", "", "p", "()Z", "c", "()V", "a", "b", "o", "Lt3/a;", "k", "()Lt3/a;", "l", IntegerTokenConverter.CONVERTER_KEY, "Lt3/e;", "n", "()Lt3/e;", "Lt3/c;", "Lkotlin/jvm/functions/Function1;", "Lt3/d;", DateTokenConverter.CONVERTER_KEY, "Lt3/d;", "logPagesCollector", "e", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class CrashReportingManager {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f39855f = LoggerFactory.f756a.m1215b(Reflection.m34216b(CrashReportingManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SentryApi _sentryApi;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CrashReportingManagerStorage storage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> runSerially;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final LogPagesCollector logPagesCollector;

    /* JADX INFO: renamed from: t3.b$a */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC10177a<? extends Unit>, Unit> {
        public a(Object obj) {
            super(1, obj, SerialWorkExecutor.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m38069b(InterfaceC10177a<Unit> p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((SerialWorkExecutor) this.receiver).mo34931d(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m38069b(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: t3.b$c */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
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
            boolean zMo38080i = CrashReportingManager.this.storage.mo38080i();
            if (zMo38080i == CrashReportingManager.this.get_sentryApi().isEnabled()) {
                CrashReportingManager.f39855f.debug("Sentry is already " + (zMo38080i ? "enabled" : "disabled") + ". Do nothing");
                return;
            }
            if (zMo38080i) {
                Logger2 logger2 = CrashReportingManager.f39855f;
                try {
                    CrashReportingManager.this.m38067o();
                    return;
                } catch (Throwable th) {
                    logger2.error("Sentry can't be initialized", th);
                    return;
                }
            }
            Logger2 logger3 = CrashReportingManager.f39855f;
            try {
                CrashReportingManager.this.m38061i();
            } catch (Throwable th2) {
                logger3.error("Sentry can't be closed", th2);
            }
        }
    }

    /* JADX INFO: renamed from: t3.b$d */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lt3/f;", "options", "Le7/E;", "a", "(Lt3/f;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<SentryStartOptionsConfig, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m38070a(SentryStartOptionsConfig options) {
            Intrinsics3.m34267g(options, "options");
            options.mo38091f(CrashReportingManager.this.storage.mo38075d());
            options.mo38086a(CrashReportingManager.this.storage.mo38079h());
            options.mo38089d(CrashReportingManager.this.storage.mo38077f());
            options.mo38087b(true);
            options.mo38090e(true);
            options.mo38088c(false);
            options.mo38092g(false);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SentryStartOptionsConfig sentryStartOptionsConfig) {
            m38070a(sentryStartOptionsConfig);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: t3.b$e */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lt3/a;", "a", "()Lt3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<BeforeSendData> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BeforeSendData invoke() {
            return CrashReportingManager.this.m38063k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CrashReportingManager(SentryApi sentryApi, CrashReportingManagerStorage crashReportingManagerStorage, Function1<? super InterfaceC10177a<Unit>, Unit> function1) {
        this._sentryApi = sentryApi;
        this.storage = crashReportingManagerStorage;
        this.runSerially = function1;
        this.logPagesCollector = new LogPagesCollector(null, 1, null);
        f39855f.info("Crash Reporting Manager is initialized");
        m38060c();
    }

    /* JADX INFO: renamed from: c */
    public final void m38060c() {
        this.runSerially.invoke(new c());
    }

    /* JADX INFO: renamed from: i */
    public final void m38061i() {
        Logger2 logger2 = f39855f;
        logger2.info("Sentry is being closed");
        mo38059b();
        this._sentryApi.close();
        logger2.info("Sentry closed successfully");
    }

    /* JADX INFO: renamed from: j */
    public Map<String, String> mo38062j() {
        return Maps2.m28278h();
    }

    /* JADX INFO: renamed from: k */
    public final BeforeSendData m38063k() {
        String str;
        Map mapM28273c = MapsJVM.m28273c();
        String strMo38072a = this.storage.mo38072a();
        if (strMo38072a != null && (str = (String) StringExtensions3.m39841e(strMo38072a)) != null) {
            mapM28273c.put("developer.name", str);
        }
        return new BeforeSendData(MapsJVM.m28272b(mapM28273c), LogPagesCollector.m38081b(this.logPagesCollector, this.storage.mo38073b(), 0, 2, null));
    }

    /* JADX INFO: renamed from: l */
    public final Map<String, String> m38064l() {
        Map mapM28273c = MapsJVM.m28273c();
        mapM28273c.put("version.title", this.storage.mo38074c());
        mapM28273c.put("version.code", this.storage.mo38076e());
        mapM28273c.put("version.multikit", this.storage.mo38078g());
        return MapsJVM.m28272b(mapM28273c);
    }

    /* JADX INFO: renamed from: m */
    public Map<String, String> mo38065m() {
        return Maps2.m28278h();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final SentryApi get_sentryApi() {
        return this._sentryApi;
    }

    /* JADX INFO: renamed from: o */
    public final void m38067o() {
        if (!mo38068p()) {
            f39855f.info("Sentry initialization skipped by platform validation");
            return;
        }
        Logger2 logger2 = f39855f;
        logger2.info("Initializing Sentry");
        this._sentryApi.mo38085b(new d(), new e());
        this._sentryApi.mo38084a(Maps2.m28286p(m38064l(), mo38062j()), mo38065m());
        mo38058a();
        logger2.info("Sentry initialized successfully");
    }

    /* JADX INFO: renamed from: p */
    public boolean mo38068p() {
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CrashReportingManager(SentryApi _sentryApi, CrashReportingManagerStorage storage, Threading threading) {
        this(_sentryApi, storage, new a(threading.mo34954b("crash-reporting-manager")));
        Intrinsics3.m34267g(_sentryApi, "_sentryApi");
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(threading, "threading");
    }

    /* JADX INFO: renamed from: a */
    public void mo38058a() {
    }

    /* JADX INFO: renamed from: b */
    public void mo38059b() {
    }
}
