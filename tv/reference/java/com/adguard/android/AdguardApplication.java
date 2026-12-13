package com.adguard.android;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleEventObserver;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.ProcessLifecycleOwner;
import androidx.work.Configuration;
import androidx.work.impl.utils.C3347b;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant;
import java.util.List;
import p016B6.InterfaceC0107a;
import p111M2.EventEntity;
import p111M2.EventsManager;
import p129O2.WorkManagerConfigurationProvider;
import p228Z2.RespawnConfigurator;
import p228Z2.Respawner;
import p289e.AdguardApplication2;
import p289e.C5316k;
import p371m1.BaseRespawnConfigurator;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p386n6._Collections;
import p402p2.C6871l;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p479x.EventName;
import p492y2.DI;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AdguardApplication.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m19802d2 = {"Lcom/adguard/android/AdguardApplication;", "Landroid/app/Application;", "Landroidx/lifecycle/LifecycleEventObserver;", "LO2/d;", "<init>", "()V", "Lm6/E;", "logLastExitReason", "onCreate", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Lp2/M;", "threading", "Lp2/M;", "getThreading", "()Lp2/M;", "LZ2/e;", "respawnConfigurator", "LZ2/e;", "getRespawnConfigurator", "()LZ2/e;", "Lcom/adguard/mobile/multikit/common/telemetry/a;", "telemetryAssistant", "Lcom/adguard/mobile/multikit/common/telemetry/a;", "Lp2/K;", "singleThread", "Lp2/K;", "Companion", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public class AdguardApplication extends Application implements LifecycleEventObserver, WorkManagerConfigurationProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(AdguardApplication.class)));

    @Keep
    private static Context context;
    private final RespawnConfigurator respawnConfigurator;
    private final SerialWorkExecutor singleThread;
    private final TelemetryAssistant telemetryAssistant;
    private final Threading threading;

    /* JADX INFO: renamed from: com.adguard.android.AdguardApplication$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AdguardApplication.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lcom/adguard/android/AdguardApplication$a;", "", "<init>", "()V", "Landroid/content/Context;", "<set-?>", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "a", "()Landroid/content/Context;", "getContext$annotations", "LF2/a;", "LOG", "LF2/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Context m10452a() {
            return AdguardApplication.context;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.AdguardApplication$b */
    /* JADX INFO: compiled from: AdguardApplication.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3553b extends Lambda implements InterfaceC0107a<Unit> {
        public C3553b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                ((EventsManager) DI.f21784a.m26163f(Reflection.m19809b(EventsManager.class), null)).mo4042b(new EventEntity(EventName.SentToBackground.getEventName(), AdguardApplication.this.telemetryAssistant.m11867c()));
            } catch (Throwable th) {
                AdguardApplication.LOG.error("Failed to process page view event for background state", th);
            }
        }
    }

    public AdguardApplication() {
        C6871l c6871lM14437b = AdguardApplication2.m14437b();
        this.threading = c6871lM14437b;
        this.respawnConfigurator = new BaseRespawnConfigurator(this, c6871lM14437b, null, 4, null);
        this.telemetryAssistant = new TelemetryAssistant();
        this.singleThread = c6871lM14437b.mo22973b("adguard-application");
    }

    public static final Context getContext() {
        return INSTANCE.m10452a();
    }

    @TargetApi(30)
    private final void logLastExitReason() {
        List historicalProcessExitReasons;
        ApplicationExitInfo applicationExitInfoM9571a;
        ActivityManager activityManager = (ActivityManager) ContextCompat.getSystemService(this, ActivityManager.class);
        if (activityManager == null || (historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(getPackageName(), 0, 1)) == null || (applicationExitInfoM9571a = C3347b.m9571a(_Collections.m21925o0(historicalProcessExitReasons))) == null) {
            LOG.info("Failed to get information about an application process's last death");
            return;
        }
        LOG.info("Information about an application process's last death: " + applicationExitInfoM9571a);
    }

    public RespawnConfigurator getRespawnConfigurator() {
        return this.respawnConfigurator;
    }

    public final Threading getThreading() {
        return this.threading;
    }

    @Override // androidx.work.Configuration.Provider
    public Configuration getWorkManagerConfiguration() {
        return WorkManagerConfigurationProvider.b.m4727e(this);
    }

    @Override // android.app.Application
    public void onCreate() {
        context = this;
        super.onCreate();
        Respawner.f6781a.m8434g(getRespawnConfigurator());
        this.telemetryAssistant.m11868d();
        setTheme(C5316k.f12817a);
        if (AndroidVersion.f18740a.m21834g()) {
            logLastExitReason();
        }
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(this);
        LOG.info("AdGuard application created.");
    }

    @Override // androidx.p516lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.m19859f(source, "source");
        Intrinsics.m19859f(event, "event");
        if (event != Lifecycle.Event.ON_STOP) {
            return;
        }
        this.singleThread.mo22949a(new C3553b());
    }
}
