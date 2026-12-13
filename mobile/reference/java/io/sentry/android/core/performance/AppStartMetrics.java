package io.sentry.android.core.performance;

import android.app.Activity;
import android.app.Application;
import android.content.ContentProvider;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.sentry.ITransactionProfiler;
import io.sentry.SentryDate;
import io.sentry.SentryNanotimeDate;
import io.sentry.TracesSamplingDecision;
import io.sentry.android.core.ContextUtils2;
import io.sentry.android.core.SentryAndroidOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.performance.e, reason: use source file name */
/* JADX INFO: compiled from: AppStartMetrics.java */
/* JADX INFO: loaded from: classes3.dex */
public class AppStartMetrics extends ActivityLifecycleCallbacksAdapter {

    /* JADX INFO: renamed from: t */
    public static long f34655t = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: u */
    @Nullable
    public static volatile AppStartMetrics f34656u;

    /* JADX INFO: renamed from: i */
    public boolean f34658i;

    /* JADX INFO: renamed from: e */
    public a f34657e = a.UNKNOWN;

    /* JADX INFO: renamed from: o */
    @Nullable
    public ITransactionProfiler f34664o = null;

    /* JADX INFO: renamed from: p */
    @Nullable
    public TracesSamplingDecision f34665p = null;

    /* JADX INFO: renamed from: q */
    @Nullable
    public SentryDate f34666q = null;

    /* JADX INFO: renamed from: r */
    public boolean f34667r = false;

    /* JADX INFO: renamed from: s */
    public boolean f34668s = false;

    /* JADX INFO: renamed from: j */
    public final TimeSpan f34659j = new TimeSpan();

    /* JADX INFO: renamed from: k */
    public final TimeSpan f34660k = new TimeSpan();

    /* JADX INFO: renamed from: l */
    public final TimeSpan f34661l = new TimeSpan();

    /* JADX INFO: renamed from: m */
    public final Map<ContentProvider, TimeSpan> f34662m = new HashMap();

    /* JADX INFO: renamed from: n */
    public final List<ActivityLifecycleTimeSpan> f34663n = new ArrayList();

    /* JADX INFO: renamed from: io.sentry.android.core.performance.e$a */
    /* JADX INFO: compiled from: AppStartMetrics.java */
    public enum a {
        UNKNOWN,
        COLD,
        WARM
    }

    public AppStartMetrics() {
        this.f34658i = false;
        this.f34658i = ContextUtils2.m30837n();
    }

    /* JADX INFO: renamed from: n */
    public static AppStartMetrics m31062n() {
        if (f34656u == null) {
            synchronized (AppStartMetrics.class) {
                try {
                    if (f34656u == null) {
                        f34656u = new AppStartMetrics();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f34656u;
    }

    /* JADX INFO: renamed from: c */
    public void m31063c(ActivityLifecycleTimeSpan activityLifecycleTimeSpan) {
        this.f34663n.add(activityLifecycleTimeSpan);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void m31076q(final Application application) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.performance.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f34653e.m31075p(application);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public List<ActivityLifecycleTimeSpan> m31065e() {
        ArrayList arrayList = new ArrayList(this.f34663n);
        Collections.sort(arrayList);
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public ITransactionProfiler m31066f() {
        return this.f34664o;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public TracesSamplingDecision m31067g() {
        return this.f34665p;
    }

    /* JADX INFO: renamed from: h */
    public TimeSpan m31068h() {
        return this.f34659j;
    }

    /* JADX INFO: renamed from: i */
    public TimeSpan m31069i(SentryAndroidOptions sentryAndroidOptions) {
        if (sentryAndroidOptions.isEnablePerformanceV2()) {
            TimeSpan timeSpanM31068h = m31068h();
            if (timeSpanM31068h.m31094q()) {
                return m31081v(timeSpanM31068h);
            }
        }
        return m31081v(m31074o());
    }

    /* JADX INFO: renamed from: j */
    public a m31070j() {
        return this.f34657e;
    }

    /* JADX INFO: renamed from: k */
    public TimeSpan m31071k() {
        return this.f34661l;
    }

    /* JADX INFO: renamed from: l */
    public long m31072l() {
        return f34655t;
    }

    /* JADX INFO: renamed from: m */
    public List<TimeSpan> m31073m() {
        ArrayList arrayList = new ArrayList(this.f34662m.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public TimeSpan m31074o() {
        return this.f34660k;
    }

    @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        if (this.f34658i && this.f34666q == null) {
            this.f34666q = new SentryNanotimeDate();
            if ((this.f34659j.m31095r() ? this.f34659j.m31086i() : System.currentTimeMillis()) - this.f34659j.m31089l() > TimeUnit.MINUTES.toMillis(1L)) {
                this.f34667r = true;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m31075p(Application application) {
        if (this.f34666q == null) {
            this.f34658i = false;
            ITransactionProfiler iTransactionProfiler = this.f34664o;
            if (iTransactionProfiler != null && iTransactionProfiler.isRunning()) {
                this.f34664o.close();
                this.f34664o = null;
            }
        }
        application.unregisterActivityLifecycleCallbacks(f34656u);
    }

    /* JADX INFO: renamed from: r */
    public void m31077r(final Application application) {
        if (this.f34668s) {
            return;
        }
        boolean z9 = true;
        this.f34668s = true;
        if (!this.f34658i && !ContextUtils2.m30837n()) {
            z9 = false;
        }
        this.f34658i = z9;
        application.registerActivityLifecycleCallbacks(f34656u);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.performance.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f34651e.m31076q(application);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public void m31078s(@Nullable ITransactionProfiler iTransactionProfiler) {
        this.f34664o = iTransactionProfiler;
    }

    /* JADX INFO: renamed from: t */
    public void m31079t(@Nullable TracesSamplingDecision tracesSamplingDecision) {
        this.f34665p = tracesSamplingDecision;
    }

    /* JADX INFO: renamed from: u */
    public void m31080u(a aVar) {
        this.f34657e = aVar;
    }

    /* JADX INFO: renamed from: v */
    public final TimeSpan m31081v(TimeSpan timeSpan) {
        return (this.f34667r || !this.f34658i) ? new TimeSpan() : timeSpan;
    }
}
