package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.Integration;
import io.sentry.OptionsContainer;
import io.sentry.ScopeCallback;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.android.core.t0, reason: use source file name */
/* JADX INFO: compiled from: SentryAndroid.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryAndroid {

    /* JADX INFO: renamed from: a */
    public static final long f14844a = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: d */
    public static void m16928d(SentryOptions sentryOptions, boolean z9, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Integration integration : sentryOptions.getIntegrations()) {
            if (z9 && (integration instanceof FragmentLifecycleIntegration)) {
                arrayList2.add(integration);
            }
            if (z10 && (integration instanceof SentryTimberIntegration)) {
                arrayList.add(integration);
            }
        }
        if (arrayList2.size() > 1) {
            for (int i9 = 0; i9 < arrayList2.size() - 1; i9++) {
                sentryOptions.getIntegrations().remove((Integration) arrayList2.get(i9));
            }
        }
        if (arrayList.size() > 1) {
            for (int i10 = 0; i10 < arrayList.size() - 1; i10++) {
                sentryOptions.getIntegrations().remove((Integration) arrayList.get(i10));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m16929e(Context context, ILogger iLogger) {
        m16930f(context, iLogger, new Sentry.a() { // from class: io.sentry.android.core.q0
            @Override // io.sentry.Sentry.a
            /* JADX INFO: renamed from: a */
            public final void mo16922a(SentryOptions sentryOptions) {
                SentryAndroid.m16932h((SentryAndroidOptions) sentryOptions);
            }
        });
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: f */
    public static synchronized void m16930f(final Context context, final ILogger iLogger, final Sentry.a<SentryAndroidOptions> aVar) {
        try {
            try {
                try {
                    Sentry.m18165s(OptionsContainer.m16139a(SentryAndroidOptions.class), new Sentry.a() { // from class: io.sentry.android.core.r0
                        @Override // io.sentry.Sentry.a
                        /* JADX INFO: renamed from: a */
                        public final void mo16922a(SentryOptions sentryOptions) {
                            SentryAndroid.m16933i(iLogger, context, aVar, (SentryAndroidOptions) sentryOptions);
                        }
                    }, true);
                    IHub iHubM18162p = Sentry.m18162p();
                    if (ContextUtils2.m16657n()) {
                        if (iHubM18162p.mo16036v().isEnableAutoSessionTracking()) {
                            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                            iHubM18162p.mo16033s(new ScopeCallback() { // from class: io.sentry.android.core.s0
                                @Override // io.sentry.ScopeCallback
                                /* JADX INFO: renamed from: a */
                                public final void mo15867a(IScope iScope) {
                                    SentryAndroid.m16934j(atomicBoolean, iScope);
                                }
                            });
                            if (!atomicBoolean.get()) {
                                iHubM18162p.mo16031p();
                            }
                        }
                        iHubM18162p.mo16036v().getReplayController().start();
                    }
                } catch (IllegalAccessException e9) {
                    iLogger.mo15856b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e9);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e9);
                } catch (InvocationTargetException e10) {
                    iLogger.mo15856b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e10);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e10);
                }
            } catch (InstantiationException e11) {
                iLogger.mo15856b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e11);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e11);
            } catch (NoSuchMethodException e12) {
                iLogger.mo15856b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e12);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e12);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m16931g(Context context, Sentry.a<SentryAndroidOptions> aVar) {
        m16930f(context, new AndroidLogger2(), aVar);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m16933i(ILogger iLogger, Context context, Sentry.a aVar, SentryAndroidOptions sentryAndroidOptions) {
        LoadClass loadClass = new LoadClass();
        boolean zM16745b = loadClass.m16745b("timber.log.Timber", sentryAndroidOptions);
        boolean z9 = loadClass.m16745b("androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks", sentryAndroidOptions) && loadClass.m16745b("io.sentry.android.fragment.FragmentLifecycleIntegration", sentryAndroidOptions);
        boolean z10 = zM16745b && loadClass.m16745b("io.sentry.android.timber.SentryTimberIntegration", sentryAndroidOptions);
        boolean zM16745b2 = loadClass.m16745b("io.sentry.android.replay.ReplayIntegration", sentryAndroidOptions);
        BuildInfoProvider buildInfoProvider = new BuildInfoProvider(iLogger);
        LoadClass loadClass2 = new LoadClass();
        ActivityFramesTracker activityFramesTracker = new ActivityFramesTracker(loadClass2, sentryAndroidOptions);
        AndroidOptionsInitializer.m16963k(sentryAndroidOptions, context, iLogger, buildInfoProvider);
        AndroidOptionsInitializer.m16959g(context, sentryAndroidOptions, buildInfoProvider, loadClass2, activityFramesTracker, z9, z10, zM16745b2);
        try {
            aVar.mo16922a(sentryAndroidOptions);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo15856b(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
        AppStartMetrics appStartMetricsM16883n = AppStartMetrics.m16883n();
        if (sentryAndroidOptions.isEnablePerformanceV2() && buildInfoProvider.m16628d() >= 24) {
            TimeSpan timeSpanM16889h = appStartMetricsM16883n.m16889h();
            if (timeSpanM16889h.m16913o()) {
                timeSpanM16889h.m16919u(Process.getStartUptimeMillis());
            }
        }
        if (context.getApplicationContext() instanceof Application) {
            appStartMetricsM16883n.m16898r((Application) context.getApplicationContext());
        }
        TimeSpan timeSpanM16895o = appStartMetricsM16883n.m16895o();
        if (timeSpanM16895o.m16913o()) {
            timeSpanM16895o.m16919u(f14844a);
        }
        AndroidOptionsInitializer.m16958f(sentryAndroidOptions, context, buildInfoProvider, loadClass2, activityFramesTracker);
        m16928d(sentryAndroidOptions, z9, z10);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m16934j(AtomicBoolean atomicBoolean, IScope iScope) {
        Session sessionMo16211f = iScope.mo16211f();
        if (sessionMo16211f == null || sessionMo16211f.m15989k() == null) {
            return;
        }
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m16932h(SentryAndroidOptions sentryAndroidOptions) {
    }
}
