package com.adguard.android;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.p562lifecycle.Lifecycle;
import androidx.p562lifecycle.LifecycleEventObserver;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.ProcessLifecycleOwner;
import androidx.work.Configuration;
import androidx.work.impl.utils.C4068b;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p094J3.EventEntity2;
import p094J3.EventsManager;
import p114L3.WorkManagerConfigurationProvider;
import p224W3.RespawnConfigurator;
import p224W3.Respawner;
import p315e.AdguardApplication2;
import p315e.C7997m;
import p323e7.Unit;
import p334f7._Collections;
import p385k3.AndroidVersion;
import p407m3.C9593m;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p504v1.BaseRespawnConfigurator;
import p506v3.DI;
import p544z.EventName2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AdguardApplication.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m34209d2 = {"Lcom/adguard/android/AdguardApplication;", "Landroid/app/Application;", "Landroidx/lifecycle/LifecycleEventObserver;", "LL3/d;", "<init>", "()V", "Le7/E;", "logLastExitReason", "onCreate", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Lm3/N;", "threading", "Lm3/N;", "getThreading", "()Lm3/N;", "LW3/e;", "respawnConfigurator", "LW3/e;", "getRespawnConfigurator", "()LW3/e;", "Lcom/adguard/mobile/multikit/common/telemetry/a;", "telemetryAssistant", "Lcom/adguard/mobile/multikit/common/telemetry/a;", "Lm3/L;", "singleThread", "Lm3/L;", "Companion", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class AdguardApplication extends Application implements LifecycleEventObserver, WorkManagerConfigurationProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(AdguardApplication.class)));

    @Keep
    private static Context context;
    private final RespawnConfigurator respawnConfigurator;
    private final SerialWorkExecutor singleThread;
    private final TelemetryAssistant telemetryAssistant;
    private final Threading threading;

    /* JADX INFO: renamed from: com.adguard.android.AdguardApplication$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AdguardApplication.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/AdguardApplication$a;", "", "<init>", "()V", "Landroid/content/Context;", "<set-?>", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "a", "()Landroid/content/Context;", "getContext$annotations", "LC3/a;", "LOG", "LC3/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Context m16437a() {
            return AdguardApplication.context;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.AdguardApplication$b */
    /* JADX INFO: compiled from: AdguardApplication.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4367b extends Lambda implements InterfaceC10177a<Unit> {
        public C4367b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                ((EventsManager) DI.f41138a.m39276f(Reflection.m34216b(EventsManager.class), null)).mo6794c(new EventEntity2(EventName2.SentToBackground.getEventName(), AdguardApplication.this.telemetryAssistant.m23798c()));
            } catch (Throwable th) {
                AdguardApplication.LOG.error("Failed to process page view event for background state", th);
            }
        }
    }

    public AdguardApplication() {
        C9593m c9593mM27549b = AdguardApplication2.m27549b();
        this.threading = c9593mM27549b;
        this.respawnConfigurator = new BaseRespawnConfigurator(this, c9593mM27549b, null, 4, null);
        this.telemetryAssistant = new TelemetryAssistant();
        this.singleThread = c9593mM27549b.mo34954b("adguard-application");
    }

    public static final Context getContext() {
        return INSTANCE.m16437a();
    }

    @TargetApi(30)
    private final void logLastExitReason() {
        List historicalProcessExitReasons;
        ApplicationExitInfo applicationExitInfoM15221a;
        ActivityManager activityManager = (ActivityManager) ContextCompat.getSystemService(this, ActivityManager.class);
        if (activityManager == null || (historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(getPackageName(), 0, 1)) == null || (applicationExitInfoM15221a = C4068b.m15221a(_Collections.m28216n0(historicalProcessExitReasons))) == null) {
            LOG.info("Failed to get information about an application process's last death");
            return;
        }
        LOG.info("Information about an application process's last death: " + applicationExitInfoM15221a);
    }

    public RespawnConfigurator getRespawnConfigurator() {
        return this.respawnConfigurator;
    }

    public final Threading getThreading() {
        return this.threading;
    }

    @Override // androidx.work.Configuration.Provider
    public Configuration getWorkManagerConfiguration() {
        return WorkManagerConfigurationProvider.b.m7696e(this);
    }

    @Override // android.app.Application
    public void onCreate() {
        context = this;
        super.onCreate();
        Respawner.f11701a.m12970g(getRespawnConfigurator());
        this.telemetryAssistant.m23799d();
        setTheme(C7997m.f30758i);
        if (AndroidVersion.f36465a.m33750g()) {
            logLastExitReason();
        }
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(this);
        LOG.info("AdGuard application created.");
    }

    @Override // androidx.p562lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(event, "event");
        if (event != Lifecycle.Event.ON_STOP) {
            return;
        }
        this.singleThread.mo34931d(new C4367b());
    }
}
