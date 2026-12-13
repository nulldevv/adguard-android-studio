package io.sentry.android.core;

import android.app.Activity;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.util.AndroidMainThreadChecker;
import io.sentry.protocol.MeasurementValue;
import io.sentry.protocol.SentryId;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.android.core.h, reason: use source file name */
/* JADX INFO: compiled from: ActivityFramesTracker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityFramesTracker {

    /* JADX INFO: renamed from: a */
    public FrameMetricsAggregator f14646a;

    /* JADX INFO: renamed from: b */
    public final SentryAndroidOptions f14647b;

    /* JADX INFO: renamed from: c */
    public final Map<SentryId, Map<String, MeasurementValue>> f14648c;

    /* JADX INFO: renamed from: d */
    public final Map<Activity, b> f14649d;

    /* JADX INFO: renamed from: e */
    public final MainLooperHandler f14650e;

    /* JADX INFO: renamed from: io.sentry.android.core.h$b */
    /* JADX INFO: compiled from: ActivityFramesTracker.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f14651a;

        /* JADX INFO: renamed from: b */
        public final int f14652b;

        /* JADX INFO: renamed from: c */
        public final int f14653c;

        public b(int i9, int i10, int i11) {
            this.f14651a = i9;
            this.f14652b = i10;
            this.f14653c = i11;
        }
    }

    public ActivityFramesTracker(LoadClass loadClass, SentryAndroidOptions sentryAndroidOptions, MainLooperHandler mainLooperHandler) {
        this.f14646a = null;
        this.f14648c = new ConcurrentHashMap();
        this.f14649d = new WeakHashMap();
        if (loadClass.m16744a("androidx.core.app.FrameMetricsAggregator", sentryAndroidOptions.getLogger())) {
            this.f14646a = new FrameMetricsAggregator();
        }
        this.f14647b = sentryAndroidOptions;
        this.f14650e = mainLooperHandler;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m16728e(final Activity activity) {
        if (m16731h()) {
            m16736m(new Runnable() { // from class: io.sentry.android.core.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14631e.m16732i(activity);
                }
            }, "FrameMetricsAggregator.add");
            m16738o(activity);
        }
    }

    /* JADX INFO: renamed from: f */
    public final b m16729f() {
        FrameMetricsAggregator frameMetricsAggregator;
        int i9;
        int i10;
        SparseIntArray sparseIntArray;
        if (!m16731h() || (frameMetricsAggregator = this.f14646a) == null) {
            return null;
        }
        SparseIntArray[] metrics = frameMetricsAggregator.getMetrics();
        int i11 = 0;
        if (metrics == null || metrics.length <= 0 || (sparseIntArray = metrics[0]) == null) {
            i9 = 0;
            i10 = 0;
        } else {
            int i12 = 0;
            i9 = 0;
            i10 = 0;
            while (i11 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i11);
                int iValueAt = sparseIntArray.valueAt(i11);
                i12 += iValueAt;
                if (iKeyAt > 700) {
                    i10 += iValueAt;
                } else if (iKeyAt > 16) {
                    i9 += iValueAt;
                }
                i11++;
            }
            i11 = i12;
        }
        return new b(i11, i9, i10);
    }

    /* JADX INFO: renamed from: g */
    public final b m16730g(Activity activity) {
        b bVarM16729f;
        b bVarRemove = this.f14649d.remove(activity);
        if (bVarRemove == null || (bVarM16729f = m16729f()) == null) {
            return null;
        }
        return new b(bVarM16729f.f14651a - bVarRemove.f14651a, bVarM16729f.f14652b - bVarRemove.f14652b, bVarM16729f.f14653c - bVarRemove.f14653c);
    }

    /* JADX INFO: renamed from: h */
    public boolean m16731h() {
        return (this.f14646a == null || !this.f14647b.isEnableFramesTracking() || this.f14647b.isEnablePerformanceV2()) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m16732i(Activity activity) {
        this.f14646a.add(activity);
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m16733j(Runnable runnable, String str) {
        try {
            runnable.run();
        } catch (Throwable unused) {
            if (str != null) {
                this.f14647b.getLogger().mo15857c(SentryLevel.WARNING, "Failed to execute " + str, new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m16734k(Activity activity) {
        this.f14646a.remove(activity);
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m16735l() {
        this.f14646a.stop();
    }

    /* JADX INFO: renamed from: m */
    public final void m16736m(final Runnable runnable, final String str) {
        try {
            if (AndroidMainThreadChecker.m16811b().mo16812a()) {
                runnable.run();
            } else {
                this.f14650e.m16748b(new Runnable() { // from class: io.sentry.android.core.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14638e.m16733j(runnable, str);
                    }
                });
            }
        } catch (Throwable unused) {
            if (str != null) {
                this.f14647b.getLogger().mo15857c(SentryLevel.WARNING, "Failed to execute " + str, new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public synchronized void m16737n(final Activity activity, SentryId sentryId) {
        try {
            if (m16731h()) {
                m16736m(new Runnable() { // from class: io.sentry.android.core.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14643e.m16734k(activity);
                    }
                }, null);
                b bVarM16730g = m16730g(activity);
                if (bVarM16730g != null && (bVarM16730g.f14651a != 0 || bVarM16730g.f14652b != 0 || bVarM16730g.f14653c != 0)) {
                    MeasurementValue measurementValue = new MeasurementValue(Integer.valueOf(bVarM16730g.f14651a), "none");
                    MeasurementValue measurementValue2 = new MeasurementValue(Integer.valueOf(bVarM16730g.f14652b), "none");
                    MeasurementValue measurementValue3 = new MeasurementValue(Integer.valueOf(bVarM16730g.f14653c), "none");
                    HashMap map = new HashMap();
                    map.put("frames_total", measurementValue);
                    map.put("frames_slow", measurementValue2);
                    map.put("frames_frozen", measurementValue3);
                    this.f14648c.put(sentryId, map);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m16738o(Activity activity) {
        b bVarM16729f = m16729f();
        if (bVarM16729f != null) {
            this.f14649d.put(activity, bVarM16729f);
        }
    }

    /* JADX INFO: renamed from: p */
    public synchronized void m16739p() {
        try {
            if (m16731h()) {
                m16736m(new Runnable() { // from class: io.sentry.android.core.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14637e.m16735l();
                    }
                }, "FrameMetricsAggregator.stop");
                this.f14646a.reset();
            }
            this.f14648c.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    public synchronized Map<String, MeasurementValue> m16740q(SentryId sentryId) {
        if (!m16731h()) {
            return null;
        }
        Map<String, MeasurementValue> map = this.f14648c.get(sentryId);
        this.f14648c.remove(sentryId);
        return map;
    }

    public ActivityFramesTracker(LoadClass loadClass, SentryAndroidOptions sentryAndroidOptions) {
        this(loadClass, sentryAndroidOptions, new MainLooperHandler());
    }
}
