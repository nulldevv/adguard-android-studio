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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryAndroid {

    /* JADX INFO: renamed from: a */
    public static final long f34696a = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: d */
    public static void m31107d(SentryOptions sentryOptions, boolean z9, boolean z10) {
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
            for (int i10 = 0; i10 < arrayList2.size() - 1; i10++) {
                sentryOptions.getIntegrations().remove((Integration) arrayList2.get(i10));
            }
        }
        if (arrayList.size() > 1) {
            for (int i11 = 0; i11 < arrayList.size() - 1; i11++) {
                sentryOptions.getIntegrations().remove((Integration) arrayList.get(i11));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m31108e(Context context, ILogger iLogger) {
        m31109f(context, iLogger, new Sentry.a() { // from class: io.sentry.android.core.q0
            @Override // io.sentry.Sentry.a
            /* JADX INFO: renamed from: a */
            public final void mo31101a(SentryOptions sentryOptions) {
                SentryAndroid.m31111h((SentryAndroidOptions) sentryOptions);
            }
        });
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: f */
    public static synchronized void m31109f(final Context context, final ILogger iLogger, final Sentry.a<SentryAndroidOptions> aVar) {
        try {
            try {
                try {
                    Sentry.m32345s(OptionsContainer.m30319a(SentryAndroidOptions.class), new Sentry.a() { // from class: io.sentry.android.core.r0
                        @Override // io.sentry.Sentry.a
                        /* JADX INFO: renamed from: a */
                        public final void mo31101a(SentryOptions sentryOptions) {
                            SentryAndroid.m31112i(iLogger, context, aVar, (SentryAndroidOptions) sentryOptions);
                        }
                    }, true);
                    IHub iHubM32342p = Sentry.m32342p();
                    if (ContextUtils2.m30837n()) {
                        if (iHubM32342p.mo30216v().isEnableAutoSessionTracking()) {
                            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                            iHubM32342p.mo30213s(new ScopeCallback() { // from class: io.sentry.android.core.s0
                                @Override // io.sentry.ScopeCallback
                                /* JADX INFO: renamed from: a */
                                public final void mo30047a(IScope iScope) {
                                    SentryAndroid.m31113j(atomicBoolean, iScope);
                                }
                            });
                            if (!atomicBoolean.get()) {
                                iHubM32342p.mo30211p();
                            }
                        }
                        iHubM32342p.mo30216v().getReplayController().start();
                    }
                } catch (IllegalAccessException e10) {
                    iLogger.mo30036b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e10);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e10);
                } catch (InvocationTargetException e11) {
                    iLogger.mo30036b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e11);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e11);
                }
            } catch (InstantiationException e12) {
                iLogger.mo30036b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e12);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e12);
            } catch (NoSuchMethodException e13) {
                iLogger.mo30036b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e13);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e13);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m31110g(Context context, Sentry.a<SentryAndroidOptions> aVar) {
        m31109f(context, new AndroidLogger2(), aVar);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m31112i(ILogger iLogger, Context context, Sentry.a aVar, SentryAndroidOptions sentryAndroidOptions) {
        LoadClass loadClass = new LoadClass();
        boolean zM30925b = loadClass.m30925b("timber.log.Timber", sentryAndroidOptions);
        boolean z9 = loadClass.m30925b("androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks", sentryAndroidOptions) && loadClass.m30925b("io.sentry.android.fragment.FragmentLifecycleIntegration", sentryAndroidOptions);
        boolean z10 = zM30925b && loadClass.m30925b("io.sentry.android.timber.SentryTimberIntegration", sentryAndroidOptions);
        boolean zM30925b2 = loadClass.m30925b("io.sentry.android.replay.ReplayIntegration", sentryAndroidOptions);
        BuildInfoProvider buildInfoProvider = new BuildInfoProvider(iLogger);
        LoadClass loadClass2 = new LoadClass();
        ActivityFramesTracker activityFramesTracker = new ActivityFramesTracker(loadClass2, sentryAndroidOptions);
        AndroidOptionsInitializer.m31142k(sentryAndroidOptions, context, iLogger, buildInfoProvider);
        AndroidOptionsInitializer.m31138g(context, sentryAndroidOptions, buildInfoProvider, loadClass2, activityFramesTracker, z9, z10, zM30925b2);
        try {
            aVar.mo31101a(sentryAndroidOptions);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30036b(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
        AppStartMetrics appStartMetricsM31062n = AppStartMetrics.m31062n();
        if (sentryAndroidOptions.isEnablePerformanceV2() && buildInfoProvider.m30808d() >= 24) {
            TimeSpan timeSpanM31068h = appStartMetricsM31062n.m31068h();
            if (timeSpanM31068h.m31092o()) {
                timeSpanM31068h.m31098u(Process.getStartUptimeMillis());
            }
        }
        if (context.getApplicationContext() instanceof Application) {
            appStartMetricsM31062n.m31077r((Application) context.getApplicationContext());
        }
        TimeSpan timeSpanM31074o = appStartMetricsM31062n.m31074o();
        if (timeSpanM31074o.m31092o()) {
            timeSpanM31074o.m31098u(f34696a);
        }
        AndroidOptionsInitializer.m31137f(sentryAndroidOptions, context, buildInfoProvider, loadClass2, activityFramesTracker);
        m31107d(sentryAndroidOptions, z9, z10);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m31113j(AtomicBoolean atomicBoolean, IScope iScope) {
        Session sessionMo30391f = iScope.mo30391f();
        if (sessionMo30391f == null || sessionMo30391f.m30169k() == null) {
            return;
        }
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m31111h(SentryAndroidOptions sentryAndroidOptions) {
    }
}
