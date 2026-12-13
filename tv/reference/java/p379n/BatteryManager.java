package p379n;

import android.content.Context;
import android.content.res.Resources;
import android.os.Process;
import android.os.health.HealthStats;
import android.os.health.SystemHealthManager;
import android.system.Os;
import android.system.OsConstants;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.ApplicationLifecycleManager;
import com.adguard.corelibs.proxy.BrowserApiRequestEvent;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p016B6.InterfaceC0107a;
import p075I2.ConnectivityManager;
import p174T2.HttpDataUsage;
import p174T2.HttpDataUsage2;
import p323h3.StorageChanged;
import p376m6.Unit;
import p389o.PowerProfilePropertiesCollector;
import p389o.PowerProfilePropertiesFallbackCollector;
import p389o.PowerProfileXmlPropertiesCollector;
import p391o1.StorageKey2;
import p401p1.BatteryStatisticsStorage;
import p402p2.Bus;
import p402p2.Future;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: n.a, reason: use source file name */
/* JADX INFO: compiled from: BatteryManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \"2\u00020\u0001:\u00014B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010\u0017J\u0019\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\u00020%*\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020 H\u0002¢\u0006\u0004\b/\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010:R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010<R\u0014\u0010?\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010>R\u0016\u0010B\u001a\u0004\u0018\u00010@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010AR\u0016\u0010C\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010>R\u0016\u0010D\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010>R\u0016\u0010G\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010FR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010FR\u0016\u0010K\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010M¨\u0006O"}, m19802d2 = {"Ln/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp1/a;", "storage", "Lcom/adguard/android/management/ApplicationLifecycleManager;", "applicationLifecycleManager", "LI2/e;", "connectivityManager", "Lp2/e;", "bus", "LT2/d;", "httpDataUsageMonitor", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lp1/a;Lcom/adguard/android/management/ApplicationLifecycleManager;LI2/e;Lp2/e;LT2/d;Lp2/M;)V", "Lp2/r;", "Lm6/E;", "m", "()Lp2/r;", "n", "()V", "h", "Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;", NotificationCompat.CATEGORY_EVENT, "k", "(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V", "Lcom/adguard/android/management/ApplicationLifecycleManager$b;", "j", "(Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V", "", "delay", "p", "(J)V", IntegerTokenConverter.CONVERTER_KEY, "", "foreground", "Ln/b;", "g", "(Z)Ln/b;", "f", "(Ln/b;)Z", "o", "(Z)V", "bytesTransmitted", "l", "a", "Lp1/a;", "b", "Lcom/adguard/android/management/ApplicationLifecycleManager;", "c", "LI2/e;", DateTokenConverter.CONVERTER_KEY, "Lp2/e;", "e", "LT2/d;", "Lp2/M;", "Lo/a;", "Lo/a;", "powerProfilePropertiesCollector", "J", "userHz", "Landroid/os/health/SystemHealthManager;", "Landroid/os/health/SystemHealthManager;", "systemHealthManager", "lastCpuTime", "lastChildCpuTime", "", "I", "mobileBytesTransmitted", "wifiBytesTransmitted", "", "D", "jiffyMillis", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BatteryManager {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f18638q = LoggerFactory.f1319a.m1582b(Reflection.m19809b(BatteryManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BatteryStatisticsStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ApplicationLifecycleManager applicationLifecycleManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpDataUsage2 httpDataUsageMonitor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public PowerProfilePropertiesCollector powerProfilePropertiesCollector;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final long userHz;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SystemHealthManager systemHealthManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public long lastCpuTime;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long lastChildCpuTime;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int mobileBytesTransmitted;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int wifiBytesTransmitted;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public double jiffyMillis;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: n.a$a */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ApplicationLifecycleManager.C3555b, Unit> {
        public a(Object obj) {
            super(1, obj, BatteryManager.class, "onForegroundStateChanged", "onForegroundStateChanged(Lcom/adguard/android/management/ApplicationLifecycleManager$ApplicationState;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ApplicationLifecycleManager.C3555b c3555b) {
            m21745t(c3555b);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m21745t(ApplicationLifecycleManager.C3555b p9) {
            Intrinsics.m19859f(p9, "p0");
            ((BatteryManager) this.receiver).m21738j(p9);
        }
    }

    /* JADX INFO: renamed from: n.a$b */
    /* JADX INFO: compiled from: BatteryManager.kt */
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
            BatteryManager.this.m21744p(0L);
        }
    }

    /* JADX INFO: renamed from: n.a$d */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18655a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            try {
                iArr[NetworkType.WiFi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f18655a = iArr;
        }
    }

    /* JADX INFO: renamed from: n.a$e */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"n/a$e", "LT2/c;", "", "url", "", "bytesTransmitted", "Lm6/E;", "a", "(Ljava/lang/String;J)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e implements HttpDataUsage {
        public e() {
        }

        @Override // p174T2.HttpDataUsage
        /* JADX INFO: renamed from: a */
        public void mo6235a(String url, long bytesTransmitted) {
            Intrinsics.m19859f(url, "url");
            BatteryManager.this.m21740l(bytesTransmitted);
        }
    }

    /* JADX INFO: renamed from: n.a$f */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ApplicationLifecycleManager.C3555b f18658i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ApplicationLifecycleManager.C3555b c3555b) {
            super(0);
            this.f18658i = c3555b;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BatteryManager.this.m21743o(this.f18658i.getInForeground());
        }
    }

    /* JADX INFO: renamed from: n.a$g */
    /* JADX INFO: compiled from: BatteryManager.kt */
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
            BatteryManager batteryManager = BatteryManager.this;
            batteryManager.m21743o(batteryManager.applicationLifecycleManager.m10453a());
        }
    }

    /* JADX INFO: renamed from: n.a$h */
    /* JADX INFO: compiled from: BatteryManager.kt */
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
            BatteryManager batteryManager = BatteryManager.this;
            batteryManager.m21743o(batteryManager.applicationLifecycleManager.m10453a());
        }
    }

    /* JADX INFO: renamed from: n.a$i */
    /* JADX INFO: compiled from: BatteryManager.kt */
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
            BatteryManager.this.m21742n();
            BatteryManager.this.m21744p(600000L);
        }
    }

    public BatteryManager(Context context, BatteryStatisticsStorage storage, ApplicationLifecycleManager applicationLifecycleManager, ConnectivityManager connectivityManager, Bus bus, HttpDataUsage2 httpDataUsageMonitor, Threading threading) {
        PowerProfilePropertiesCollector powerProfilePropertiesFallbackCollector;
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(applicationLifecycleManager, "applicationLifecycleManager");
        Intrinsics.m19859f(connectivityManager, "connectivityManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(httpDataUsageMonitor, "httpDataUsageMonitor");
        Intrinsics.m19859f(threading, "threading");
        this.storage = storage;
        this.applicationLifecycleManager = applicationLifecycleManager;
        this.connectivityManager = connectivityManager;
        this.bus = bus;
        this.httpDataUsageMonitor = httpDataUsageMonitor;
        this.threading = threading;
        long jSysconf = Os.sysconf(OsConstants._SC_CLK_TCK);
        this.userHz = jSysconf;
        Object systemService = context.getSystemService("systemhealth");
        this.systemHealthManager = systemService instanceof SystemHealthManager ? (SystemHealthManager) systemService : null;
        this.jiffyMillis = jSysconf / 1000.0d;
        this.singleThread = threading.mo22973b("battery-manager");
        bus.mo23021c(Reflection.m19809b(ApplicationLifecycleManager.C3555b.class), false, true, true, new a(this));
        try {
            powerProfilePropertiesFallbackCollector = new PowerProfileXmlPropertiesCollector(context, Resources.getSystem().getIdentifier("power_profile", "xml", "android"));
        } catch (Throwable unused) {
            f18638q.warn("Failed to create PowerProfileProxy, using fallback instead");
            powerProfilePropertiesFallbackCollector = new PowerProfilePropertiesFallbackCollector();
        }
        this.powerProfilePropertiesCollector = powerProfilePropertiesFallbackCollector;
        m21737i();
        this.threading.getBackground().mo22950d(600000L, new b());
    }

    /* JADX INFO: renamed from: f */
    public final boolean m21734f(BatteryUsageStatHistoryItem batteryUsageStatHistoryItem) {
        Logger2 logger2 = f18638q;
        HealthStats healthStatsTakeMyUidSnapshot = null;
        try {
            SystemHealthManager systemHealthManager = this.systemHealthManager;
            if (systemHealthManager != null) {
                healthStatsTakeMyUidSnapshot = systemHealthManager.takeMyUidSnapshot();
            }
        } catch (Throwable th) {
            logger2.error("Failed to get health stats for current snapshot", th);
        }
        if (healthStatsTakeMyUidSnapshot == null) {
            return false;
        }
        long measurement = healthStatsTakeMyUidSnapshot.hasMeasurement(10063) ? healthStatsTakeMyUidSnapshot.getMeasurement(10063) : 0L;
        if (healthStatsTakeMyUidSnapshot.hasMeasurement(10062)) {
            measurement += healthStatsTakeMyUidSnapshot.getMeasurement(10062);
        }
        batteryUsageStatHistoryItem.m21751f((long) (measurement * this.jiffyMillis));
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final BatteryUsageStatHistoryItem m21735g(boolean foreground) {
        BatteryUsageStatHistoryItem batteryUsageStatHistoryItem = new BatteryUsageStatHistoryItem(false, 0, 0L, 0L, 0L, 0L, 0L, 127, null);
        batteryUsageStatHistoryItem.m21752g(foreground);
        batteryUsageStatHistoryItem.m21754i(Process.myPid());
        batteryUsageStatHistoryItem.m21755j(System.currentTimeMillis());
        if (!m21734f(batteryUsageStatHistoryItem)) {
            return null;
        }
        if (batteryUsageStatHistoryItem.getCpuTime() < this.lastCpuTime) {
            this.lastCpuTime = batteryUsageStatHistoryItem.getCpuTime();
            this.lastChildCpuTime = batteryUsageStatHistoryItem.getChildCpuTime();
        }
        if (this.lastCpuTime == 0) {
            this.lastCpuTime = batteryUsageStatHistoryItem.getCpuTime();
        }
        if (this.lastChildCpuTime == 0) {
            this.lastChildCpuTime = batteryUsageStatHistoryItem.getChildCpuTime();
        }
        batteryUsageStatHistoryItem.m21751f(batteryUsageStatHistoryItem.getCpuTime() - this.lastCpuTime);
        batteryUsageStatHistoryItem.m21750e(batteryUsageStatHistoryItem.getChildCpuTime() - this.lastChildCpuTime);
        batteryUsageStatHistoryItem.m21756k(this.wifiBytesTransmitted);
        batteryUsageStatHistoryItem.m21753h(this.mobileBytesTransmitted);
        this.wifiBytesTransmitted = 0;
        this.mobileBytesTransmitted = 0;
        this.lastCpuTime += batteryUsageStatHistoryItem.getCpuTime();
        this.lastChildCpuTime += batteryUsageStatHistoryItem.getChildCpuTime();
        return batteryUsageStatHistoryItem;
    }

    /* JADX INFO: renamed from: h */
    public final void m21736h() {
        this.storage.mo22900b();
        this.bus.mo23020b(Reflection.m19809b(StorageChanged.class), new StorageChanged(StorageKey2.BatteryStatistics));
    }

    /* JADX INFO: renamed from: i */
    public final void m21737i() {
        this.httpDataUsageMonitor.mo6236a(new e());
    }

    /* JADX INFO: renamed from: j */
    public final void m21738j(ApplicationLifecycleManager.C3555b event) {
        this.singleThread.mo22949a(new f(event));
    }

    /* JADX INFO: renamed from: k */
    public final void m21739k(BrowserApiRequestEvent event) {
        Intrinsics.m19859f(event, "event");
        long remoteBytesSent = ((long) event.getRemoteBytesSent()) + ((long) event.getRemoteBytesReceived());
        if (remoteBytesSent > 0) {
            m21740l(remoteBytesSent);
        }
        if (remoteBytesSent > 512000) {
            f18638q.error("Bytes count is too huge, most likely this is a bug: " + event);
        }
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m21740l(long bytesTransmitted) {
        try {
            if (d.f18655a[this.connectivityManager.getConnectivityState().getNetworkType().ordinal()] == 1) {
                this.wifiBytesTransmitted += (int) bytesTransmitted;
            } else {
                this.mobileBytesTransmitted += (int) bytesTransmitted;
            }
            if (this.wifiBytesTransmitted > 512000 || this.mobileBytesTransmitted > 512000) {
                m21742n();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public final Future<Unit> m21741m() {
        f18638q.info("Request 'save statistics' received");
        return WorkExecutor2.m23010a(this.singleThread, new g());
    }

    /* JADX INFO: renamed from: n */
    public final void m21742n() {
        f18638q.info("Request 'save statistics' received");
        this.singleThread.mo22949a(new h());
    }

    /* JADX INFO: renamed from: o */
    public final void m21743o(boolean foreground) {
        BatteryUsageStatHistoryItem batteryUsageStatHistoryItemM21735g = m21735g(foreground);
        if (batteryUsageStatHistoryItemM21735g == null) {
            f18638q.warn("Cannot calculate battery usage");
            return;
        }
        f18638q.info("Calculated battery usage: " + batteryUsageStatHistoryItemM21735g);
        this.storage.mo22899a(48, batteryUsageStatHistoryItemM21735g);
        this.bus.mo23020b(Reflection.m19809b(StorageChanged.class), new StorageChanged(StorageKey2.BatteryStatistics));
    }

    /* JADX INFO: renamed from: p */
    public final void m21744p(long delay) {
        this.threading.getBackground().mo22950d(delay, new i());
    }
}
