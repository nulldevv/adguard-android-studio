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

/* JADX INFO: loaded from: classes2.dex */
public final class SentryPerformanceProvider extends EmptySecureContentProvider {

    /* JADX INFO: renamed from: m */
    public static final long f14555m = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: i */
    public Application f14556i;

    /* JADX INFO: renamed from: j */
    public Application.ActivityLifecycleCallbacks f14557j;

    /* JADX INFO: renamed from: k */
    public final ILogger f14558k;

    /* JADX INFO: renamed from: l */
    public final BuildInfoProvider f14559l;

    /* JADX INFO: renamed from: io.sentry.android.core.SentryPerformanceProvider$a */
    public class C5767a extends ActivityLifecycleCallbacksAdapter {

        /* JADX INFO: renamed from: e */
        public final WeakHashMap<Activity, ActivityLifecycleTimeSpan> f14560e = new WeakHashMap<>();

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppStartMetrics f14561i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AtomicBoolean f14562j;

        public C5767a(AppStartMetrics appStartMetrics, AtomicBoolean atomicBoolean) {
            this.f14561i = appStartMetrics;
            this.f14562j = atomicBoolean;
        }

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ void m16617b(AtomicBoolean atomicBoolean) {
            if (atomicBoolean.compareAndSet(false, true)) {
                SentryPerformanceProvider.this.m16615c();
            }
        }

        @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
            if (this.f14561i.m16891j() == AppStartMetrics.a.UNKNOWN) {
                this.f14561i.m16901u(bundle == null ? AppStartMetrics.a.COLD : AppStartMetrics.a.WARM);
            }
        }

        @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
            this.f14560e.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(@NonNull Activity activity, Bundle bundle) {
            ActivityLifecycleTimeSpan activityLifecycleTimeSpan;
            if (this.f14561i.m16889h().m16916r() || (activityLifecycleTimeSpan = this.f14560e.get(activity)) == null) {
                return;
            }
            activityLifecycleTimeSpan.m16879e().m16921w();
            activityLifecycleTimeSpan.m16879e().m16917s(activity.getClass().getName() + ".onCreate");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(@NonNull Activity activity) {
            ActivityLifecycleTimeSpan activityLifecycleTimeSpanRemove = this.f14560e.remove(activity);
            if (this.f14561i.m16889h().m16916r() || activityLifecycleTimeSpanRemove == null) {
                return;
            }
            activityLifecycleTimeSpanRemove.m16880f().m16921w();
            activityLifecycleTimeSpanRemove.m16880f().m16917s(activity.getClass().getName() + ".onStart");
            this.f14561i.m16884c(activityLifecycleTimeSpanRemove);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@NonNull Activity activity, Bundle bundle) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.f14561i.m16889h().m16916r()) {
                return;
            }
            ActivityLifecycleTimeSpan activityLifecycleTimeSpan = new ActivityLifecycleTimeSpan();
            activityLifecycleTimeSpan.m16879e().m16919u(jUptimeMillis);
            this.f14560e.put(activity, activityLifecycleTimeSpan);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStarted(@NonNull Activity activity) {
            ActivityLifecycleTimeSpan activityLifecycleTimeSpan;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.f14561i.m16889h().m16916r() || (activityLifecycleTimeSpan = this.f14560e.get(activity)) == null) {
                return;
            }
            activityLifecycleTimeSpan.m16880f().m16919u(jUptimeMillis);
        }

        @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
            if (this.f14562j.get()) {
                return;
            }
            final AtomicBoolean atomicBoolean = this.f14562j;
            FirstDrawDoneListener.m16827f(activity, new Runnable() { // from class: io.sentry.android.core.x0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14855e.m16617b(atomicBoolean);
                }
            }, new BuildInfoProvider(NoOpLogger.m15854e()));
        }
    }

    public SentryPerformanceProvider() {
        AndroidLogger2 androidLogger2 = new AndroidLogger2();
        this.f14558k = androidLogger2;
        this.f14559l = new BuildInfoProvider(androidLogger2);
    }

    /* JADX INFO: renamed from: a */
    public final void m16613a(AppStartMetrics appStartMetrics) {
        Context context = getContext();
        if (context == null) {
            this.f14558k.mo15857c(SentryLevel.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return;
        }
        if (this.f14559l.m16628d() < 21) {
            return;
        }
        File file = new File(AndroidOptionsInitializer.m16956d(context), "app_start_profiling_config");
        if (file.exists() && file.canRead()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    SentryAppStartProfilingOptions sentryAppStartProfilingOptions = (SentryAppStartProfilingOptions) new JsonSerializer3(SentryOptions.empty()).mo16001c(bufferedReader, SentryAppStartProfilingOptions.class);
                    if (sentryAppStartProfilingOptions == null) {
                        this.f14558k.mo15857c(SentryLevel.WARNING, "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", new Object[0]);
                        bufferedReader.close();
                        return;
                    }
                    if (!sentryAppStartProfilingOptions.m18330f()) {
                        this.f14558k.mo15857c(SentryLevel.INFO, "Profiling is not enabled. App start profiling will not start.", new Object[0]);
                        bufferedReader.close();
                        return;
                    }
                    TracesSamplingDecision tracesSamplingDecision = new TracesSamplingDecision(Boolean.valueOf(sentryAppStartProfilingOptions.m18331g()), sentryAppStartProfilingOptions.m18328d(), Boolean.valueOf(sentryAppStartProfilingOptions.m18329e()), sentryAppStartProfilingOptions.m18325a());
                    appStartMetrics.m16900t(tracesSamplingDecision);
                    if (tracesSamplingDecision.m16321b().booleanValue() && tracesSamplingDecision.m16323d().booleanValue()) {
                        this.f14558k.mo15857c(SentryLevel.DEBUG, "App start profiling started.", new Object[0]);
                        AndroidTransactionProfiler androidTransactionProfiler = new AndroidTransactionProfiler(context, this.f14559l, new SentryFrameMetricsCollector(context, this.f14558k, this.f14559l), this.f14558k, sentryAppStartProfilingOptions.m18326b(), sentryAppStartProfilingOptions.m18330f(), sentryAppStartProfilingOptions.m18327c(), new SentryExecutorService());
                        appStartMetrics.m16899s(androidTransactionProfiler);
                        androidTransactionProfiler.start();
                        bufferedReader.close();
                        return;
                    }
                    this.f14558k.mo15857c(SentryLevel.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e9) {
                this.f14558k.mo15856b(SentryLevel.ERROR, "App start profiling config file not found. ", e9);
            } catch (Throwable th3) {
                this.f14558k.mo15856b(SentryLevel.ERROR, "Error reading app start profiling config file. ", th3);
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
    public final void m16614b(Context context, AppStartMetrics appStartMetrics) {
        appStartMetrics.m16895o().m16919u(f14555m);
        if (this.f14559l.m16628d() < 24) {
            return;
        }
        if (context instanceof Application) {
            this.f14556i = (Application) context;
        }
        if (this.f14556i == null) {
            return;
        }
        appStartMetrics.m16889h().m16919u(Process.getStartUptimeMillis());
        appStartMetrics.m16898r(this.f14556i);
        C5767a c5767a = new C5767a(appStartMetrics, new AtomicBoolean(false));
        this.f14557j = c5767a;
        this.f14556i.registerActivityLifecycleCallbacks(c5767a);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m16615c() {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
        AppStartMetrics appStartMetricsM16883n = AppStartMetrics.m16883n();
        appStartMetricsM16883n.m16895o().m16921w();
        appStartMetricsM16883n.m16889h().m16921w();
        Application application = this.f14556i;
        if (application != null && (activityLifecycleCallbacks = this.f14557j) != null) {
            application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        AppStartMetrics appStartMetricsM16883n = AppStartMetrics.m16883n();
        m16614b(getContext(), appStartMetricsM16883n);
        m16613a(appStartMetricsM16883n);
        return true;
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        synchronized (AppStartMetrics.m16883n()) {
            try {
                ITransactionProfiler iTransactionProfilerM16887f = AppStartMetrics.m16883n().m16887f();
                if (iTransactionProfilerM16887f != null) {
                    iTransactionProfilerM16887f.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
