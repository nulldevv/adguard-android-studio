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
/* JADX INFO: loaded from: classes2.dex */
public class AppStartMetrics extends ActivityLifecycleCallbacksAdapter {

    /* JADX INFO: renamed from: t */
    public static long f14803t = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: u */
    @Nullable
    public static volatile AppStartMetrics f14804u;

    /* JADX INFO: renamed from: i */
    public boolean f14806i;

    /* JADX INFO: renamed from: e */
    public a f14805e = a.UNKNOWN;

    /* JADX INFO: renamed from: o */
    @Nullable
    public ITransactionProfiler f14812o = null;

    /* JADX INFO: renamed from: p */
    @Nullable
    public TracesSamplingDecision f14813p = null;

    /* JADX INFO: renamed from: q */
    @Nullable
    public SentryDate f14814q = null;

    /* JADX INFO: renamed from: r */
    public boolean f14815r = false;

    /* JADX INFO: renamed from: s */
    public boolean f14816s = false;

    /* JADX INFO: renamed from: j */
    public final TimeSpan f14807j = new TimeSpan();

    /* JADX INFO: renamed from: k */
    public final TimeSpan f14808k = new TimeSpan();

    /* JADX INFO: renamed from: l */
    public final TimeSpan f14809l = new TimeSpan();

    /* JADX INFO: renamed from: m */
    public final Map<ContentProvider, TimeSpan> f14810m = new HashMap();

    /* JADX INFO: renamed from: n */
    public final List<ActivityLifecycleTimeSpan> f14811n = new ArrayList();

    /* JADX INFO: renamed from: io.sentry.android.core.performance.e$a */
    /* JADX INFO: compiled from: AppStartMetrics.java */
    public enum a {
        UNKNOWN,
        COLD,
        WARM
    }

    public AppStartMetrics() {
        this.f14806i = false;
        this.f14806i = ContextUtils2.m16657n();
    }

    /* JADX INFO: renamed from: n */
    public static AppStartMetrics m16883n() {
        if (f14804u == null) {
            synchronized (AppStartMetrics.class) {
                try {
                    if (f14804u == null) {
                        f14804u = new AppStartMetrics();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14804u;
    }

    /* JADX INFO: renamed from: c */
    public void m16884c(ActivityLifecycleTimeSpan activityLifecycleTimeSpan) {
        this.f14811n.add(activityLifecycleTimeSpan);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void m16897q(final Application application) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.performance.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f14801e.m16896p(application);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public List<ActivityLifecycleTimeSpan> m16886e() {
        ArrayList arrayList = new ArrayList(this.f14811n);
        Collections.sort(arrayList);
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public ITransactionProfiler m16887f() {
        return this.f14812o;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public TracesSamplingDecision m16888g() {
        return this.f14813p;
    }

    /* JADX INFO: renamed from: h */
    public TimeSpan m16889h() {
        return this.f14807j;
    }

    /* JADX INFO: renamed from: i */
    public TimeSpan m16890i(SentryAndroidOptions sentryAndroidOptions) {
        if (sentryAndroidOptions.isEnablePerformanceV2()) {
            TimeSpan timeSpanM16889h = m16889h();
            if (timeSpanM16889h.m16915q()) {
                return m16902v(timeSpanM16889h);
            }
        }
        return m16902v(m16895o());
    }

    /* JADX INFO: renamed from: j */
    public a m16891j() {
        return this.f14805e;
    }

    /* JADX INFO: renamed from: k */
    public TimeSpan m16892k() {
        return this.f14809l;
    }

    /* JADX INFO: renamed from: l */
    public long m16893l() {
        return f14803t;
    }

    /* JADX INFO: renamed from: m */
    public List<TimeSpan> m16894m() {
        ArrayList arrayList = new ArrayList(this.f14810m.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public TimeSpan m16895o() {
        return this.f14808k;
    }

    @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        if (this.f14806i && this.f14814q == null) {
            this.f14814q = new SentryNanotimeDate();
            if ((this.f14807j.m16916r() ? this.f14807j.m16907i() : System.currentTimeMillis()) - this.f14807j.m16910l() > TimeUnit.MINUTES.toMillis(1L)) {
                this.f14815r = true;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m16896p(Application application) {
        if (this.f14814q == null) {
            this.f14806i = false;
            ITransactionProfiler iTransactionProfiler = this.f14812o;
            if (iTransactionProfiler != null && iTransactionProfiler.isRunning()) {
                this.f14812o.close();
                this.f14812o = null;
            }
        }
        application.unregisterActivityLifecycleCallbacks(f14804u);
    }

    /* JADX INFO: renamed from: r */
    public void m16898r(final Application application) {
        if (this.f14816s) {
            return;
        }
        boolean z9 = true;
        this.f14816s = true;
        if (!this.f14806i && !ContextUtils2.m16657n()) {
            z9 = false;
        }
        this.f14806i = z9;
        application.registerActivityLifecycleCallbacks(f14804u);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.performance.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f14799e.m16897q(application);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public void m16899s(@Nullable ITransactionProfiler iTransactionProfiler) {
        this.f14812o = iTransactionProfiler;
    }

    /* JADX INFO: renamed from: t */
    public void m16900t(@Nullable TracesSamplingDecision tracesSamplingDecision) {
        this.f14813p = tracesSamplingDecision;
    }

    /* JADX INFO: renamed from: u */
    public void m16901u(a aVar) {
        this.f14805e = aVar;
    }

    /* JADX INFO: renamed from: v */
    public final TimeSpan m16902v(TimeSpan timeSpan) {
        return (this.f14815r || !this.f14806i) ? new TimeSpan() : timeSpan;
    }
}
