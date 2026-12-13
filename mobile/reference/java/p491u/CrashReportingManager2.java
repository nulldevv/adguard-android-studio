package p491u;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.CoreLibs;
import java.util.Map;
import p032D1.Configurations;
import p116L5.ExceptionOccurred;
import p320e4.StorageChanged;
import p323e7.Unit;
import p334f7.MapsJVM;
import p407m3.Bus;
import p407m3.Threading;
import p440p3.Subscription2;
import p484t3.CrashReportingManager;
import p484t3.CrashReportingManagerStorage;
import p484t3.SentryApi;
import p530x5.Android2;
import p530x5.BuildAuthenticity;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: u.a, reason: use source file name */
/* JADX INFO: compiled from: CrashReportingManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 22\u00020\u0001:\u0001\u001dB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012H\u0014¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u0017\u0010!\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, m34209d2 = {"Lu/a;", "Lt3/b;", "Lt3/c;", "storage", "Lt3/e;", "sentryApi", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/e;", "bus", "LD1/a;", "configurations", "Lx5/c;", "buildAuthenticity", "Lm3/N;", "threading", "<init>", "(Lt3/c;Lt3/e;Landroid/content/Context;Lm3/e;LD1/a;Lx5/c;Lm3/N;)V", "", "", "j", "()Ljava/util/Map;", "m", "", "p", "()Z", "Le7/E;", "a", "()V", "b", "s", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "u", "(Le4/b;)V", "LL5/c;", "exception", "t", "(LL5/c;)V", "g", "Landroid/content/Context;", "h", "Lm3/e;", IntegerTokenConverter.CONVERTER_KEY, "LD1/a;", "Lx5/c;", "Lp3/a;", "k", "Lp3/a;", "exceptionSubscription", "l", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CrashReportingManager2 extends CrashReportingManager {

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

    /* JADX INFO: renamed from: u.a$a */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public a(Object obj) {
            super(1, obj, CrashReportingManager2.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m38247b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((CrashReportingManager2) this.receiver).m38246u(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m38247b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: u.a$c */
    /* JADX INFO: compiled from: CrashReportingManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<ExceptionOccurred, Unit> {
        public c(Object obj) {
            super(1, obj, CrashReportingManager2.class, "onExceptionReceived", "onExceptionReceived(Lcom/adguard/mobile/multikit/common/utils/time/ExceptionOccurred;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m38248b(ExceptionOccurred p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((CrashReportingManager2) this.receiver).m38245t(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ExceptionOccurred exceptionOccurred) {
            m38248b(exceptionOccurred);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrashReportingManager2(CrashReportingManagerStorage storage, SentryApi sentryApi, Context context, Bus bus, Configurations configurations, BuildAuthenticity buildAuthenticity, Threading threading) {
        super(sentryApi, storage, threading);
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(sentryApi, "sentryApi");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(buildAuthenticity, "buildAuthenticity");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.bus = bus;
        this.configurations = configurations;
        this.buildAuthenticity = buildAuthenticity;
        bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new a(this));
    }

    @Override // p484t3.CrashReportingManager
    /* JADX INFO: renamed from: a */
    public void mo38058a() {
        this.exceptionSubscription = this.bus.mo35002b(Reflection.m34216b(ExceptionOccurred.class), false, false, true, new c(this));
    }

    @Override // p484t3.CrashReportingManager
    /* JADX INFO: renamed from: b */
    public void mo38059b() {
        Bus.a.m35007b(this.bus, this.exceptionSubscription, false, 2, null);
        this.exceptionSubscription = null;
    }

    @Override // p484t3.CrashReportingManager
    /* JADX INFO: renamed from: j */
    public Map<String, String> mo38062j() {
        Map mapM28273c = MapsJVM.m28273c();
        mapM28273c.put("serial_codes.matched", String.valueOf(m38244s()));
        mapM28273c.put("version.app", this.configurations.getAppVersion());
        mapM28273c.put("version.dnslibs", "2.10.2");
        CoreLibs.Versions coreLibsVersions = CoreLibs.getCoreLibsVersions();
        String core = coreLibsVersions.core;
        Intrinsics3.m34266f(core, "core");
        mapM28273c.put("version.cl", core);
        String contentScript = coreLibsVersions.contentScript;
        Intrinsics3.m34266f(contentScript, "contentScript");
        mapM28273c.put("version.cl.contentScript", contentScript);
        String scriptletsLibrary = coreLibsVersions.scriptletsLibrary;
        Intrinsics3.m34266f(scriptletsLibrary, "scriptletsLibrary");
        mapM28273c.put("version.cl.scriptletsLibrary", scriptletsLibrary);
        String stealthScript = coreLibsVersions.stealthScript;
        Intrinsics3.m34266f(stealthScript, "stealthScript");
        mapM28273c.put("version.cl.stealthScript", stealthScript);
        String userScriptWrapper = coreLibsVersions.userScriptWrapper;
        Intrinsics3.m34266f(userScriptWrapper, "userScriptWrapper");
        mapM28273c.put("version.cl.userScriptWrapper", userScriptWrapper);
        return MapsJVM.m28272b(mapM28273c);
    }

    @Override // p484t3.CrashReportingManager
    /* JADX INFO: renamed from: m */
    public Map<String, String> mo38065m() {
        Map mapM28273c = MapsJVM.m28273c();
        mapM28273c.putAll(super.mo38065m());
        mapM28273c.putAll(this.buildAuthenticity.mo39883b());
        String strM39874b = Android2.m39874b(this.context);
        if (strM39874b == null) {
            strM39874b = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        mapM28273c.put("APK size in Mb", strM39874b);
        return MapsJVM.m28272b(mapM28273c);
    }

    @Override // p484t3.CrashReportingManager
    /* JADX INFO: renamed from: p */
    public boolean mo38068p() {
        return m38244s();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m38244s() {
        return Intrinsics3.m34262b(this.buildAuthenticity.mo39882a(), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: t */
    public final void m38245t(ExceptionOccurred exception) {
        SentryApiImpl2.m38255a(get_sentryApi(), exception.getError());
    }

    /* JADX INFO: renamed from: u */
    public final void m38246u(StorageChanged event) {
        if (event.getStorageKey() != StorageKey2.AutomaticCrashReporting) {
            return;
        }
        m38060c();
    }
}
