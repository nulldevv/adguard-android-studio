package p429s;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.CoreLibs;
import java.util.Map;
import p068H4.ExceptionOccurred;
import p323h3.StorageChanged;
import p376m6.Unit;
import p386n6.MapsJVM;
import p391o1.StorageKey2;
import p402p2.Bus;
import p402p2.Threading;
import p431s1.Configurations;
import p432s2.Subscription2;
import p444t4.Android2;
import p444t4.BuildAuthenticity;
import p472w2.CrashReportingManager2;
import p472w2.CrashReportingManagerStorage;
import p472w2.SentryApi;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: s.a, reason: use source file name */
/* JADX INFO: compiled from: CrashReportingManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 22\u00020\u0001:\u0001\u001dB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012H\u0014¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u0017\u0010!\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, m19802d2 = {"Ls/a;", "Lw2/b;", "Lw2/c;", "storage", "Lw2/e;", "sentryApi", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/e;", "bus", "Ls1/a;", "configurations", "Lt4/c;", "buildAuthenticity", "Lp2/M;", "threading", "<init>", "(Lw2/c;Lw2/e;Landroid/content/Context;Lp2/e;Ls1/a;Lt4/c;Lp2/M;)V", "", "", "j", "()Ljava/util/Map;", "m", "", "p", "()Z", "Lm6/E;", "a", "()V", "b", "s", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, "u", "(Lh3/b;)V", "LH4/c;", "exception", "t", "(LH4/c;)V", "g", "Landroid/content/Context;", "h", "Lp2/e;", IntegerTokenConverter.CONVERTER_KEY, "Ls1/a;", "Lt4/c;", "Ls2/a;", "k", "Ls2/a;", "exceptionSubscription", "l", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CrashReportingManager extends CrashReportingManager2 {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final BuildAuthenticity buildAuthenticity;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Subscription2 exceptionSubscription;

    /* JADX INFO: renamed from: s.a$a */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public a(Object obj) {
            super(1, obj, CrashReportingManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m23827t(storageChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m23827t(StorageChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((CrashReportingManager) this.receiver).m23826u(p9);
        }
    }

    /* JADX INFO: renamed from: s.a$c */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<ExceptionOccurred, Unit> {
        public c(Object obj) {
            super(1, obj, CrashReportingManager.class, "onExceptionReceived", "onExceptionReceived(Lcom/adguard/mobile/multikit/common/utils/time/ExceptionOccurred;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ExceptionOccurred exceptionOccurred) {
            m23828t(exceptionOccurred);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m23828t(ExceptionOccurred p9) {
            Intrinsics.m19859f(p9, "p0");
            ((CrashReportingManager) this.receiver).m23825t(p9);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrashReportingManager(CrashReportingManagerStorage storage, SentryApi sentryApi, Context context, Bus bus, Configurations configurations, BuildAuthenticity buildAuthenticity, Threading threading) {
        super(sentryApi, storage, threading);
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(sentryApi, "sentryApi");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(buildAuthenticity, "buildAuthenticity");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.bus = bus;
        this.configurations = configurations;
        this.buildAuthenticity = buildAuthenticity;
        bus.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new a(this));
    }

    @Override // p472w2.CrashReportingManager2
    /* JADX INFO: renamed from: a */
    public void mo23819a() {
        this.exceptionSubscription = this.bus.mo23021c(Reflection.m19809b(ExceptionOccurred.class), false, false, true, new c(this));
    }

    @Override // p472w2.CrashReportingManager2
    /* JADX INFO: renamed from: b */
    public void mo23820b() {
        Bus.a.m23024a(this.bus, this.exceptionSubscription, false, 2, null);
        this.exceptionSubscription = null;
    }

    @Override // p472w2.CrashReportingManager2
    /* JADX INFO: renamed from: j */
    public Map<String, String> mo23821j() {
        Map mapM21981c = MapsJVM.m21981c();
        mapM21981c.put("serial_codes.matched", String.valueOf(m23824s()));
        mapM21981c.put("version.app", this.configurations.getAppVersion());
        mapM21981c.put("version.dnslibs", "2.10.2");
        CoreLibs.Versions coreLibsVersions = CoreLibs.getCoreLibsVersions();
        String core = coreLibsVersions.core;
        Intrinsics.m19858e(core, "core");
        mapM21981c.put("version.cl", core);
        String contentScript = coreLibsVersions.contentScript;
        Intrinsics.m19858e(contentScript, "contentScript");
        mapM21981c.put("version.cl.contentScript", contentScript);
        String scriptletsLibrary = coreLibsVersions.scriptletsLibrary;
        Intrinsics.m19858e(scriptletsLibrary, "scriptletsLibrary");
        mapM21981c.put("version.cl.scriptletsLibrary", scriptletsLibrary);
        String stealthScript = coreLibsVersions.stealthScript;
        Intrinsics.m19858e(stealthScript, "stealthScript");
        mapM21981c.put("version.cl.stealthScript", stealthScript);
        String userScriptWrapper = coreLibsVersions.userScriptWrapper;
        Intrinsics.m19858e(userScriptWrapper, "userScriptWrapper");
        mapM21981c.put("version.cl.userScriptWrapper", userScriptWrapper);
        return MapsJVM.m21980b(mapM21981c);
    }

    @Override // p472w2.CrashReportingManager2
    /* JADX INFO: renamed from: m */
    public Map<String, String> mo23822m() {
        Map mapM21981c = MapsJVM.m21981c();
        mapM21981c.putAll(super.mo23822m());
        mapM21981c.putAll(this.buildAuthenticity.mo24707b());
        String strM24698b = Android2.m24698b(this.context);
        if (strM24698b == null) {
            strM24698b = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        mapM21981c.put("APK size in Mb", strM24698b);
        return MapsJVM.m21980b(mapM21981c);
    }

    @Override // p472w2.CrashReportingManager2
    /* JADX INFO: renamed from: p */
    public boolean mo23823p() {
        return m23824s();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m23824s() {
        return Intrinsics.m19854a(this.buildAuthenticity.mo24706a(), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: t */
    public final void m23825t(ExceptionOccurred exception) {
        SentryApiImpl2.m23846a(get_sentryApi(), exception.getError());
    }

    /* JADX INFO: renamed from: u */
    public final void m23826u(StorageChanged event) {
        if (event.getStorageKey() != StorageKey2.AutomaticCrashReporting) {
            return;
        }
        m25629c();
    }
}
