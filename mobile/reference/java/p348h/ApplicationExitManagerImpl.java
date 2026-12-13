package p348h;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.service.StartOnBootService;
import com.adguard.android.service.protectionstate.ProtectionStateForegroundService;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import kotlin.LoggerManager;
import p060G.FilteringLogManager;
import p061G0.NotificationManager;
import p191T0.ProtectionManager;
import p288c1.StatisticsManager;
import p323e7.Unit;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p436p.BatteryManager;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h.b, reason: use source file name */
/* JADX INFO: compiled from: ApplicationExitManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, m34209d2 = {"Lh/b;", "Lh/a;", "Lp/a;", "batteryManager", "LT0/g;", "protectionManager", "Lc1/n;", "statisticsManager", "LG/n;", "filteringLogManager", "LG0/c;", "notificationManager", "Lm3/N;", "threading", "<init>", "(Lp/a;LT0/g;Lc1/n;LG/n;LG0/c;Lm3/N;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(Landroid/content/Context;)V", "Lp/a;", "b", "LT0/g;", "c", "Lc1/n;", DateTokenConverter.CONVERTER_KEY, "LG/n;", "e", "LG0/c;", "Lm3/L;", "f", "Lm3/L;", "singleThread", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApplicationExitManagerImpl implements ApplicationExitManager {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f32518h = LoggerFactory.f756a.m1215b(Reflection.m34216b(ApplicationExitManagerImpl.class));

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
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f32526i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.f32526i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws InterruptedException {
            ApplicationExitManagerImpl.f32518h.info("Request `exit from the AdGuard application` received");
            ApplicationExitManagerImpl.this.protectionManager.m11313g1();
            ApplicationExitManagerImpl.this.batteryManager.m37129w().m35048c();
            ApplicationExitManagerImpl.this.statisticsManager.m16137R().m35048c();
            ApplicationExitManagerImpl.this.filteringLogManager.m3583Sb().m35048c();
            ProtectionStateForegroundService.INSTANCE.mo16904k(this.f32526i);
            StartOnBootService.INSTANCE.mo16904k(this.f32526i);
            ApplicationExitManagerImpl.this.notificationManager.m3668H();
            LoggerManager.f758a.m1218c();
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }

    public ApplicationExitManagerImpl(BatteryManager batteryManager, ProtectionManager protectionManager, StatisticsManager statisticsManager, FilteringLogManager filteringLogManager, NotificationManager notificationManager, Threading threading) {
        Intrinsics3.m34267g(batteryManager, "batteryManager");
        Intrinsics3.m34267g(protectionManager, "protectionManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(threading, "threading");
        this.batteryManager = batteryManager;
        this.protectionManager = protectionManager;
        this.statisticsManager = statisticsManager;
        this.filteringLogManager = filteringLogManager;
        this.notificationManager = notificationManager;
        this.singleThread = threading.mo34954b("application-exit");
    }

    @Override // p348h.ApplicationExitManager
    /* JADX INFO: renamed from: a */
    public void mo29353a(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.singleThread.mo34931d(new b(context));
    }
}
