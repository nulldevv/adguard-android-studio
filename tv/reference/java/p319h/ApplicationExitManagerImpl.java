package p319h;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.service.StartOnBootService;
import com.adguard.android.service.protectionstate.ProtectionStateForegroundService;
import p010B0.NotificationManager;
import p016B6.InterfaceC0107a;
import p036E.FilteringLogManager;
import p118N0.ProtectionManager;
import p199W0.StatisticsManager;
import p376m6.Unit;
import p379n.BatteryManager;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p509F2.LoggerManager;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h.b, reason: use source file name */
/* JADX INFO: compiled from: ApplicationExitManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, m19802d2 = {"Lh/b;", "Lh/a;", "Ln/a;", "batteryManager", "LN0/g;", "protectionManager", "LW0/d;", "statisticsManager", "LE/l;", "filteringLogManager", "LB0/c;", "notificationManager", "Lp2/M;", "threading", "<init>", "(Ln/a;LN0/g;LW0/d;LE/l;LB0/c;Lp2/M;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(Landroid/content/Context;)V", "Ln/a;", "b", "LN0/g;", "c", "LW0/d;", DateTokenConverter.CONVERTER_KEY, "LE/l;", "e", "LB0/c;", "Lp2/K;", "f", "Lp2/K;", "singleThread", "g", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ApplicationExitManagerImpl implements ApplicationExitManager {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f13626h = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ApplicationExitManagerImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BatteryManager batteryManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ProtectionManager protectionManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: h.b$b */
    /* JADX INFO: compiled from: ApplicationExitManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f13634i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.f13634i = context;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws InterruptedException {
            ApplicationExitManagerImpl.f13626h.info("Request `exit from the AdGuard application` received");
            ApplicationExitManagerImpl.this.protectionManager.m4409g1();
            ApplicationExitManagerImpl.this.batteryManager.m21741m().m23065c();
            ApplicationExitManagerImpl.this.statisticsManager.m7280G().m23065c();
            ApplicationExitManagerImpl.this.filteringLogManager.m1052g2().m23065c();
            ProtectionStateForegroundService.INSTANCE.mo10783k(this.f13634i);
            StartOnBootService.INSTANCE.mo10783k(this.f13634i);
            ApplicationExitManagerImpl.this.notificationManager.m233H();
            LoggerManager.f1321a.m1585c();
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }

    public ApplicationExitManagerImpl(BatteryManager batteryManager, ProtectionManager protectionManager, StatisticsManager statisticsManager, FilteringLogManager filteringLogManager, NotificationManager notificationManager, Threading threading) {
        Intrinsics.m19859f(batteryManager, "batteryManager");
        Intrinsics.m19859f(protectionManager, "protectionManager");
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        Intrinsics.m19859f(filteringLogManager, "filteringLogManager");
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(threading, "threading");
        this.batteryManager = batteryManager;
        this.protectionManager = protectionManager;
        this.statisticsManager = statisticsManager;
        this.filteringLogManager = filteringLogManager;
        this.notificationManager = notificationManager;
        this.singleThread = threading.mo22973b("application-exit");
    }

    @Override // p319h.ApplicationExitManager
    /* JADX INFO: renamed from: a */
    public void mo15248a(Context context) {
        Intrinsics.m19859f(context, "context");
        this.singleThread.mo22949a(new b(context));
    }
}
