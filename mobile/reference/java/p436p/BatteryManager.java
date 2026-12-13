package p436p;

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
import com.fasterxml.jackson.core.JsonLocation;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import kotlinx.datetime.internal.dateCalculations;
import p002A1.BatteryStatisticsStorage;
import p054F3.ConnectivityManager;
import p116L5.TimeRangeUnit6;
import p164Q3.HttpDataUsage;
import p164Q3.HttpDataUsage2;
import p320e4.StorageChanged;
import p323e7.Unit;
import p334f7.Collections4;
import p407m3.Bus;
import p407m3.Future;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p447q.PowerProfilePropertiesCollector;
import p447q.PowerProfilePropertiesFallbackCollector;
import p447q.PowerProfileXmlPropertiesCollector;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: p.a, reason: use source file name */
/* JADX INFO: compiled from: BatteryManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 A2\u00020\u0001:\u0002NPB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010\u0017J\u0015\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010$\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00132\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0013H\u0002¢\u0006\u0004\b.\u0010\u0017J\u001f\u0010/\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u0013\u00106\u001a\u000201*\u000203H\u0002¢\u0006\u0004\b6\u00107J/\u0010=\u001a\u00020<2\u0006\u00108\u001a\u00020*2\u0006\u00109\u001a\u00020*2\u0006\u0010:\u001a\u00020*2\u0006\u0010;\u001a\u00020*H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020<H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020<H\u0002¢\u0006\u0004\bA\u0010@J\u001f\u0010D\u001a\u00020\u00132\u0006\u0010B\u001a\u0002032\u0006\u0010C\u001a\u00020\u001fH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00132\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00132\u0006\u0010H\u001a\u00020*H\u0002¢\u0006\u0004\bI\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010[\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010ZR\u0016\u0010^\u001a\u0004\u0018\u00010\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010]R\u0016\u0010_\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010ZR\u0016\u0010`\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010ZR\u0016\u0010c\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010bR\u0016\u0010e\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010bR\u0016\u0010g\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010fR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0011\u0010l\u001a\u00020<8F¢\u0006\u0006\u001a\u0004\bd\u0010@R\u001a\u0010o\u001a\b\u0012\u0004\u0012\u0002030m8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010n¨\u0006p"}, m34209d2 = {"Lp/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LA1/a;", "storage", "Lcom/adguard/android/management/ApplicationLifecycleManager;", "applicationLifecycleManager", "LF3/e;", "connectivityManager", "Lm3/e;", "bus", "LQ3/d;", "httpDataUsageMonitor", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LA1/a;Lcom/adguard/android/management/ApplicationLifecycleManager;LF3/e;Lm3/e;LQ3/d;Lm3/N;)V", "Lm3/s;", "Le7/E;", "w", "()Lm3/s;", "x", "()V", "Ljava/util/Date;", "startTime", "endTime", "v", "(Ljava/util/Date;Ljava/util/Date;)V", "LL5/l;", "timeRange", "Lp/b;", "t", "(LL5/l;)Lp/b;", "k", "Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;", NotificationCompat.CATEGORY_EVENT, "s", "(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V", "Lcom/adguard/android/management/ApplicationLifecycleManager$b;", "r", "(Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V", "", "delay", "z", "(J)V", "q", "l", "(Ljava/util/Date;Ljava/util/Date;)Lp/b;", "", "foreground", "Lp/c;", "j", "(Z)Lp/c;", "h", "(Lp/c;)Z", "cpuTime", "foregroundCpuTime", "mobileBytes", "wifiBytes", "", "A", "(JJJJ)D", "n", "()D", "p", "item", "batteryUsage", IntegerTokenConverter.CONVERTER_KEY, "(Lp/c;Lp/b;)V", "y", "(Z)V", "bytesTransmitted", "u", "a", "LA1/a;", "b", "Lcom/adguard/android/management/ApplicationLifecycleManager;", "c", "LF3/e;", DateTokenConverter.CONVERTER_KEY, "Lm3/e;", "e", "LQ3/d;", "f", "Lm3/N;", "Lq/a;", "g", "Lq/a;", "powerProfilePropertiesCollector", "J", "userHz", "Landroid/os/health/SystemHealthManager;", "Landroid/os/health/SystemHealthManager;", "systemHealthManager", "lastCpuTime", "lastChildCpuTime", "", "I", "mobileBytesTransmitted", "m", "wifiBytesTransmitted", "D", "jiffyMillis", "Lm3/L;", "o", "Lm3/L;", "singleThread", "capacity", "", "()Ljava/util/List;", "statistics", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BatteryManager {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f39024q = LoggerFactory.f756a.m1215b(Reflection.m34216b(BatteryManager.class));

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

    /* JADX INFO: renamed from: p.a$a */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ApplicationLifecycleManager.C4369b, Unit> {
        public a(Object obj) {
            super(1, obj, BatteryManager.class, "onForegroundStateChanged", "onForegroundStateChanged(Lcom/adguard/android/management/ApplicationLifecycleManager$ApplicationState;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m37133b(ApplicationLifecycleManager.C4369b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((BatteryManager) this.receiver).m37124r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ApplicationLifecycleManager.C4369b c4369b) {
            m37133b(c4369b);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: p.a$b */
    /* JADX INFO: compiled from: BatteryManager.kt */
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
            BatteryManager.this.m37132z(0L);
        }
    }

    /* JADX INFO: renamed from: p.a$c */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lp/a$c;", "", "", "Ljava/util/Date;", "Lp/b;", "timeLine", "usage", "<init>", "(Ljava/util/Map;Lp/b;)V", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "b", "Lp/b;", "()Lp/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Map<Date, BatteryUsage> timeLine;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final BatteryUsage usage;

        public c(Map<Date, BatteryUsage> timeLine, BatteryUsage usage) {
            Intrinsics3.m34267g(timeLine, "timeLine");
            Intrinsics3.m34267g(usage, "usage");
            this.timeLine = timeLine;
            this.usage = usage;
        }

        /* JADX INFO: renamed from: a */
        public final Map<Date, BatteryUsage> m37134a() {
            return this.timeLine;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final BatteryUsage getUsage() {
            return this.usage;
        }
    }

    /* JADX INFO: renamed from: p.a$e */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39043a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            try {
                iArr[NetworkType.WiFi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f39043a = iArr;
        }
    }

    /* JADX INFO: renamed from: p.a$f */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"p/a$f", "LQ3/c;", "", "url", "", "bytesTransmitted", "Le7/E;", "a", "(Ljava/lang/String;J)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f implements HttpDataUsage {
        public f() {
        }

        @Override // p164Q3.HttpDataUsage
        /* JADX INFO: renamed from: a */
        public void mo10172a(String url, long bytesTransmitted) {
            Intrinsics3.m34267g(url, "url");
            BatteryManager.this.m37127u(bytesTransmitted);
        }
    }

    /* JADX INFO: renamed from: p.a$g */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ApplicationLifecycleManager.C4369b f39046i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ApplicationLifecycleManager.C4369b c4369b) {
            super(0);
            this.f39046i = c4369b;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BatteryManager.this.m37131y(this.f39046i.getInForeground());
        }
    }

    /* JADX INFO: renamed from: p.a$h */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Date f39047e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BatteryManager f39048i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Date f39049j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Date date, BatteryManager batteryManager, Date date2) {
            super(0);
            this.f39047e = date;
            this.f39048i = batteryManager;
            this.f39049j = date2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TreeMap treeMap = new TreeMap();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(this.f39049j);
            calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(11), 0);
            while (calendar.getTime().before(this.f39047e)) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(calendar.getTime());
                calendar2.add(10, 1);
                BatteryManager batteryManager = this.f39048i;
                Date time = calendar.getTime();
                Intrinsics3.m34266f(time, "getTime(...)");
                Date time2 = calendar2.getTime();
                Intrinsics3.m34266f(time2, "getTime(...)");
                BatteryUsage batteryUsageM37118l = batteryManager.m37118l(time, time2);
                Date time3 = calendar.getTime();
                Intrinsics3.m34266f(time3, "getTime(...)");
                treeMap.put(time3, batteryUsageM37118l);
                calendar.setTime(calendar2.getTime());
            }
            BatteryUsage batteryUsageM37118l2 = this.f39048i.m37118l(this.f39049j, this.f39047e);
            this.f39048i.bus.mo35001a(Reflection.m34216b(c.class), new c(treeMap, batteryUsageM37118l2));
        }
    }

    /* JADX INFO: renamed from: p.a$i */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {
        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BatteryManager batteryManager = BatteryManager.this;
            batteryManager.m37131y(batteryManager.applicationLifecycleManager.m16439a());
        }
    }

    /* JADX INFO: renamed from: p.a$j */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {
        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BatteryManager batteryManager = BatteryManager.this;
            batteryManager.m37131y(batteryManager.applicationLifecycleManager.m16439a());
        }
    }

    /* JADX INFO: renamed from: p.a$k */
    /* JADX INFO: compiled from: BatteryManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BatteryManager.this.m37130x();
            BatteryManager.this.m37132z(600000L);
        }
    }

    public BatteryManager(Context context, BatteryStatisticsStorage storage, ApplicationLifecycleManager applicationLifecycleManager, ConnectivityManager connectivityManager, Bus bus, HttpDataUsage2 httpDataUsageMonitor, Threading threading) {
        PowerProfilePropertiesCollector powerProfilePropertiesFallbackCollector;
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(applicationLifecycleManager, "applicationLifecycleManager");
        Intrinsics3.m34267g(connectivityManager, "connectivityManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(httpDataUsageMonitor, "httpDataUsageMonitor");
        Intrinsics3.m34267g(threading, "threading");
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
        this.singleThread = threading.mo34954b("battery-manager");
        bus.mo35002b(Reflection.m34216b(ApplicationLifecycleManager.C4369b.class), false, true, true, new a(this));
        try {
            powerProfilePropertiesFallbackCollector = new PowerProfileXmlPropertiesCollector(context, Resources.getSystem().getIdentifier("power_profile", "xml", "android"));
        } catch (Throwable unused) {
            f39024q.warn("Failed to create PowerProfileProxy, using fallback instead");
            powerProfilePropertiesFallbackCollector = new PowerProfilePropertiesFallbackCollector();
        }
        this.powerProfilePropertiesCollector = powerProfilePropertiesFallbackCollector;
        m37123q();
        this.threading.getBackground().mo34930a(600000L, new b());
    }

    /* JADX INFO: renamed from: A */
    public final double m37113A(long cpuTime, long foregroundCpuTime, long mobileBytes, long wifiBytes) {
        double parsedCpuActive = this.powerProfilePropertiesCollector.getParsedCpuActive();
        double d10 = dateCalculations.SECONDS_PER_HOUR;
        double d11 = ((cpuTime * parsedCpuActive) / d10) + 0.0d + ((foregroundCpuTime * parsedCpuActive) / d10);
        double dM37120n = mobileBytes * m37120n();
        double d12 = JsonLocation.MAX_CONTENT_SNIPPET;
        return d11 + (dM37120n / d12) + ((wifiBytes * m37122p()) / d12);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m37114h(BatteryUsageStatHistoryItem batteryUsageStatHistoryItem) {
        Logger2 logger2 = f39024q;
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
        batteryUsageStatHistoryItem.m37168i((long) (measurement * this.jiffyMillis));
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m37115i(BatteryUsageStatHistoryItem item, BatteryUsage batteryUsage) {
        if (item.getForeground()) {
            batteryUsage.m37157v(batteryUsage.getProcessForegroundCpuTime() + item.getCpuTime());
            batteryUsage.m37151p(batteryUsage.getChildForegroundCpuTime() + item.getChildCpuTime());
        } else {
            batteryUsage.m37154s(batteryUsage.getProcessBackgroundCpuTime() + item.getCpuTime());
            batteryUsage.m37148m(batteryUsage.getChildBackgroundCpuTime() + item.getChildCpuTime());
        }
        batteryUsage.m37153r(batteryUsage.getMobileBytesTransmitted() + item.getMobileBytesTransmitted());
        batteryUsage.m37159x(batteryUsage.getWifiBytesTransmitted() + item.getWifiBytesTransmitted());
    }

    /* JADX INFO: renamed from: j */
    public final BatteryUsageStatHistoryItem m37116j(boolean foreground) {
        BatteryUsageStatHistoryItem batteryUsageStatHistoryItem = new BatteryUsageStatHistoryItem(false, 0, 0L, 0L, 0L, 0L, 0L, 127, null);
        batteryUsageStatHistoryItem.m37169j(foreground);
        batteryUsageStatHistoryItem.m37171l(Process.myPid());
        batteryUsageStatHistoryItem.m37172m(System.currentTimeMillis());
        if (!m37114h(batteryUsageStatHistoryItem)) {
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
        batteryUsageStatHistoryItem.m37168i(batteryUsageStatHistoryItem.getCpuTime() - this.lastCpuTime);
        batteryUsageStatHistoryItem.m37167h(batteryUsageStatHistoryItem.getChildCpuTime() - this.lastChildCpuTime);
        batteryUsageStatHistoryItem.m37173n(this.wifiBytesTransmitted);
        batteryUsageStatHistoryItem.m37170k(this.mobileBytesTransmitted);
        this.wifiBytesTransmitted = 0;
        this.mobileBytesTransmitted = 0;
        this.lastCpuTime += batteryUsageStatHistoryItem.getCpuTime();
        this.lastChildCpuTime += batteryUsageStatHistoryItem.getChildCpuTime();
        return batteryUsageStatHistoryItem;
    }

    /* JADX INFO: renamed from: k */
    public final void m37117k() {
        this.storage.mo22b();
        this.bus.mo35001a(Reflection.m34216b(StorageChanged.class), new StorageChanged(StorageKey2.BatteryStatistics));
    }

    /* JADX INFO: renamed from: l */
    public final BatteryUsage m37118l(Date startTime, Date endTime) {
        BatteryUsage batteryUsage = new BatteryUsage(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0.0d, 0.0d, 4095, null);
        for (BatteryUsageStatHistoryItem batteryUsageStatHistoryItem : m37121o()) {
            long time = startTime.getTime();
            long time2 = endTime.getTime();
            long timestamp = batteryUsageStatHistoryItem.getTimestamp();
            if (time <= timestamp && timestamp < time2) {
                m37115i(batteryUsageStatHistoryItem, batteryUsage);
            }
        }
        long processBackgroundCpuTime = batteryUsage.getProcessBackgroundCpuTime() / this.userHz;
        long childBackgroundCpuTime = batteryUsage.getChildBackgroundCpuTime() / this.userHz;
        long processForegroundCpuTime = batteryUsage.getProcessForegroundCpuTime() / this.userHz;
        long childForegroundCpuTimeSeconds = batteryUsage.getChildForegroundCpuTimeSeconds() / this.userHz;
        batteryUsage.m37155t(processBackgroundCpuTime);
        batteryUsage.m37149n(childBackgroundCpuTime);
        batteryUsage.m37158w(processForegroundCpuTime);
        batteryUsage.m37152q(childForegroundCpuTimeSeconds);
        batteryUsage.m37156u(m37113A(processBackgroundCpuTime, processForegroundCpuTime, batteryUsage.getMobileBytesTransmitted(), batteryUsage.getWifiBytesTransmitted()));
        batteryUsage.m37150o(m37113A(childBackgroundCpuTime, childForegroundCpuTimeSeconds, 0L, 0L));
        return batteryUsage;
    }

    /* JADX INFO: renamed from: m */
    public final double m37119m() {
        return this.powerProfilePropertiesCollector.getParsedBatteryCapacity();
    }

    /* JADX INFO: renamed from: n */
    public final double m37120n() {
        double parsedRadioActive = this.powerProfilePropertiesCollector.getParsedRadioActive();
        double d10 = dateCalculations.SECONDS_PER_HOUR;
        return ((parsedRadioActive / d10) / ((200000 / ((double) 8)) / ((double) 2048))) / d10;
    }

    /* JADX INFO: renamed from: o */
    public final List<BatteryUsageStatHistoryItem> m37121o() {
        List<BatteryUsageStatHistoryItem> listMo21a = this.storage.mo21a();
        return listMo21a == null ? Collections4.m28624m() : listMo21a;
    }

    /* JADX INFO: renamed from: p */
    public final double m37122p() {
        double parsedWifiActive = this.powerProfilePropertiesCollector.getParsedWifiActive();
        double d10 = dateCalculations.SECONDS_PER_HOUR;
        return ((parsedWifiActive / d10) / ((1000000 / ((double) 8)) / ((double) 2048))) / d10;
    }

    /* JADX INFO: renamed from: q */
    public final void m37123q() {
        this.httpDataUsageMonitor.mo10173a(new f());
    }

    /* JADX INFO: renamed from: r */
    public final void m37124r(ApplicationLifecycleManager.C4369b event) {
        this.singleThread.mo34931d(new g(event));
    }

    /* JADX INFO: renamed from: s */
    public final void m37125s(BrowserApiRequestEvent event) {
        Intrinsics3.m34267g(event, "event");
        long remoteBytesSent = ((long) event.getRemoteBytesSent()) + ((long) event.getRemoteBytesReceived());
        if (remoteBytesSent > 0) {
            m37127u(remoteBytesSent);
        }
        if (remoteBytesSent > 512000) {
            f39024q.error("Bytes count is too huge, most likely this is a bug: " + event);
        }
    }

    /* JADX INFO: renamed from: t */
    public final BatteryUsage m37126t(TimeRangeUnit6 timeRange) {
        Intrinsics3.m34267g(timeRange, "timeRange");
        return m37118l(new Date(timeRange.getFrom()), new Date(timeRange.getTo()));
    }

    /* JADX INFO: renamed from: u */
    public final synchronized void m37127u(long bytesTransmitted) {
        try {
            if (e.f39043a[this.connectivityManager.getConnectivityState().getNetworkType().ordinal()] == 1) {
                this.wifiBytesTransmitted += (int) bytesTransmitted;
            } else {
                this.mobileBytesTransmitted += (int) bytesTransmitted;
            }
            if (this.wifiBytesTransmitted > 512000 || this.mobileBytesTransmitted > 512000) {
                m37130x();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m37128v(Date startTime, Date endTime) {
        Intrinsics3.m34267g(startTime, "startTime");
        Intrinsics3.m34267g(endTime, "endTime");
        this.singleThread.mo34931d(new h(endTime, this, startTime));
    }

    /* JADX INFO: renamed from: w */
    public final Future<Unit> m37129w() {
        f39024q.info("Request 'save statistics' received");
        return WorkExecutor2.m34992a(this.singleThread, new i());
    }

    /* JADX INFO: renamed from: x */
    public final void m37130x() {
        f39024q.info("Request 'save statistics' received");
        this.singleThread.mo34931d(new j());
    }

    /* JADX INFO: renamed from: y */
    public final void m37131y(boolean foreground) {
        BatteryUsageStatHistoryItem batteryUsageStatHistoryItemM37116j = m37116j(foreground);
        if (batteryUsageStatHistoryItemM37116j == null) {
            f39024q.warn("Cannot calculate battery usage");
            return;
        }
        f39024q.info("Calculated battery usage: " + batteryUsageStatHistoryItemM37116j);
        this.storage.mo23c(48, batteryUsageStatHistoryItemM37116j);
        this.bus.mo35001a(Reflection.m34216b(StorageChanged.class), new StorageChanged(StorageKey2.BatteryStatistics));
    }

    /* JADX INFO: renamed from: z */
    public final void m37132z(long delay) {
        this.threading.getBackground().mo34930a(delay, new k());
    }
}
