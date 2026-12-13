package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import io.sentry.ILogger;
import io.sentry.ITransactionProfiler;
import io.sentry.JsonSerializer3;
import io.sentry.NoOpLogger;
import io.sentry.SentryAppStartProfilingOptions;
import io.sentry.SentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.TracesSamplingDecision;
import io.sentry.android.core.internal.util.FirstDrawDoneListener;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter;
import io.sentry.android.core.performance.ActivityLifecycleTimeSpan;
import io.sentry.android.core.performance.AppStartMetrics;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class SentryPerformanceProvider extends EmptySecureContentProvider {

    /* JADX INFO: renamed from: m */
    public static final long f34407m = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: i */
    public Application f34408i;

    /* JADX INFO: renamed from: j */
    public Application.ActivityLifecycleCallbacks f34409j;

    /* JADX INFO: renamed from: k */
    public final ILogger f34410k;

    /* JADX INFO: renamed from: l */
    public final BuildInfoProvider f34411l;

    /* JADX INFO: renamed from: io.sentry.android.core.SentryPerformanceProvider$a */
    public class C8682a extends ActivityLifecycleCallbacksAdapter {

        /* JADX INFO: renamed from: e */
        public final WeakHashMap<Activity, ActivityLifecycleTimeSpan> f34412e = new WeakHashMap<>();

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppStartMetrics f34413i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AtomicBoolean f34414j;

        public C8682a(AppStartMetrics appStartMetrics, AtomicBoolean atomicBoolean) {
            this.f34413i = appStartMetrics;
            this.f34414j = atomicBoolean;
        }

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ void m30797b(AtomicBoolean atomicBoolean) {
            if (atomicBoolean.compareAndSet(false, true)) {
                SentryPerformanceProvider.this.m30795c();
            }
        }

        @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
            if (this.f34413i.m31070j() == AppStartMetrics.a.UNKNOWN) {
                this.f34413i.m31080u(bundle == null ? AppStartMetrics.a.COLD : AppStartMetrics.a.WARM);
            }
        }

        @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
            this.f34412e.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(@NonNull Activity activity, Bundle bundle) {
            ActivityLifecycleTimeSpan activityLifecycleTimeSpan;
            if (this.f34413i.m31068h().m31095r() || (activityLifecycleTimeSpan = this.f34412e.get(activity)) == null) {
                return;
            }
            activityLifecycleTimeSpan.m31058d().m31100w();
            activityLifecycleTimeSpan.m31058d().m31096s(activity.getClass().getName() + ".onCreate");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(@NonNull Activity activity) {
            ActivityLifecycleTimeSpan activityLifecycleTimeSpanRemove = this.f34412e.remove(activity);
            if (this.f34413i.m31068h().m31095r() || activityLifecycleTimeSpanRemove == null) {
                return;
            }
            activityLifecycleTimeSpanRemove.m31059e().m31100w();
            activityLifecycleTimeSpanRemove.m31059e().m31096s(activity.getClass().getName() + ".onStart");
            this.f34413i.m31063c(activityLifecycleTimeSpanRemove);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@NonNull Activity activity, Bundle bundle) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.f34413i.m31068h().m31095r()) {
                return;
            }
            ActivityLifecycleTimeSpan activityLifecycleTimeSpan = new ActivityLifecycleTimeSpan();
            activityLifecycleTimeSpan.m31058d().m31098u(jUptimeMillis);
            this.f34412e.put(activity, activityLifecycleTimeSpan);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStarted(@NonNull Activity activity) {
            ActivityLifecycleTimeSpan activityLifecycleTimeSpan;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.f34413i.m31068h().m31095r() || (activityLifecycleTimeSpan = this.f34412e.get(activity)) == null) {
                return;
            }
            activityLifecycleTimeSpan.m31059e().m31098u(jUptimeMillis);
        }

        @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
            if (this.f34414j.get()) {
                return;
            }
            final AtomicBoolean atomicBoolean = this.f34414j;
            FirstDrawDoneListener.m31007f(activity, new Runnable() { // from class: io.sentry.android.core.x0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34707e.m30797b(atomicBoolean);
                }
            }, new BuildInfoProvider(NoOpLogger.m30034e()));
        }
    }

    public SentryPerformanceProvider() {
        AndroidLogger2 androidLogger2 = new AndroidLogger2();
        this.f34410k = androidLogger2;
        this.f34411l = new BuildInfoProvider(androidLogger2);
    }

    /* JADX INFO: renamed from: a */
    public final void m30793a(AppStartMetrics appStartMetrics) {
        Context context = getContext();
        if (context == null) {
            this.f34410k.mo30037c(SentryLevel.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return;
        }
        if (this.f34411l.m30808d() < 21) {
            return;
        }
        File file = new File(AndroidOptionsInitializer.m31135d(context), "app_start_profiling_config");
        if (file.exists() && file.canRead()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    SentryAppStartProfilingOptions sentryAppStartProfilingOptions = (SentryAppStartProfilingOptions) new JsonSerializer3(SentryOptions.empty()).mo30181c(bufferedReader, SentryAppStartProfilingOptions.class);
                    if (sentryAppStartProfilingOptions == null) {
                        this.f34410k.mo30037c(SentryLevel.WARNING, "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", new Object[0]);
                        bufferedReader.close();
                        return;
                    }
                    if (!sentryAppStartProfilingOptions.m32510f()) {
                        this.f34410k.mo30037c(SentryLevel.INFO, "Profiling is not enabled. App start profiling will not start.", new Object[0]);
                        bufferedReader.close();
                        return;
                    }
                    TracesSamplingDecision tracesSamplingDecision = new TracesSamplingDecision(Boolean.valueOf(sentryAppStartProfilingOptions.m32511g()), sentryAppStartProfilingOptions.m32508d(), Boolean.valueOf(sentryAppStartProfilingOptions.m32509e()), sentryAppStartProfilingOptions.m32505a());
                    appStartMetrics.m31079t(tracesSamplingDecision);
                    if (tracesSamplingDecision.m30501b().booleanValue() && tracesSamplingDecision.m30503d().booleanValue()) {
                        this.f34410k.mo30037c(SentryLevel.DEBUG, "App start profiling started.", new Object[0]);
                        AndroidTransactionProfiler androidTransactionProfiler = new AndroidTransactionProfiler(context, this.f34411l, new SentryFrameMetricsCollector(context, this.f34410k, this.f34411l), this.f34410k, sentryAppStartProfilingOptions.m32506b(), sentryAppStartProfilingOptions.m32510f(), sentryAppStartProfilingOptions.m32507c(), new SentryExecutorService());
                        appStartMetrics.m31078s(androidTransactionProfiler);
                        androidTransactionProfiler.start();
                        bufferedReader.close();
                        return;
                    }
                    this.f34410k.mo30037c(SentryLevel.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                this.f34410k.mo30036b(SentryLevel.ERROR, "App start profiling config file not found. ", e10);
            } catch (Throwable th3) {
                this.f34410k.mo30036b(SentryLevel.ERROR, "Error reading app start profiling config file. ", th3);
            }
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (SentryPerformanceProvider.class.getName().equals(providerInfo.authority)) {
            throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
        }
        super.attachInfo(context, providerInfo);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public final void m30794b(Context context, AppStartMetrics appStartMetrics) {
        appStartMetrics.m31074o().m31098u(f34407m);
        if (this.f34411l.m30808d() < 24) {
            return;
        }
        if (context instanceof Application) {
            this.f34408i = (Application) context;
        }
        if (this.f34408i == null) {
            return;
        }
        appStartMetrics.m31068h().m31098u(Process.getStartUptimeMillis());
        appStartMetrics.m31077r(this.f34408i);
        C8682a c8682a = new C8682a(appStartMetrics, new AtomicBoolean(false));
        this.f34409j = c8682a;
        this.f34408i.registerActivityLifecycleCallbacks(c8682a);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m30795c() {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
        AppStartMetrics appStartMetricsM31062n = AppStartMetrics.m31062n();
        appStartMetricsM31062n.m31074o().m31100w();
        appStartMetricsM31062n.m31068h().m31100w();
        Application application = this.f34408i;
        if (application != null && (activityLifecycleCallbacks = this.f34409j) != null) {
            application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        AppStartMetrics appStartMetricsM31062n = AppStartMetrics.m31062n();
        m30794b(getContext(), appStartMetricsM31062n);
        m30793a(appStartMetricsM31062n);
        return true;
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        synchronized (AppStartMetrics.m31062n()) {
            try {
                ITransactionProfiler iTransactionProfilerM31066f = AppStartMetrics.m31062n().m31066f();
                if (iTransactionProfilerM31066f != null) {
                    iTransactionProfilerM31066f.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
