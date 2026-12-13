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
/* JADX INFO: loaded from: classes3.dex */
public final class ActivityFramesTracker {

    /* JADX INFO: renamed from: a */
    public FrameMetricsAggregator f34498a;

    /* JADX INFO: renamed from: b */
    public final SentryAndroidOptions f34499b;

    /* JADX INFO: renamed from: c */
    public final Map<SentryId, Map<String, MeasurementValue>> f34500c;

    /* JADX INFO: renamed from: d */
    public final Map<Activity, b> f34501d;

    /* JADX INFO: renamed from: e */
    public final MainLooperHandler f34502e;

    /* JADX INFO: renamed from: io.sentry.android.core.h$b */
    /* JADX INFO: compiled from: ActivityFramesTracker.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f34503a;

        /* JADX INFO: renamed from: b */
        public final int f34504b;

        /* JADX INFO: renamed from: c */
        public final int f34505c;

        public b(int i10, int i11, int i12) {
            this.f34503a = i10;
            this.f34504b = i11;
            this.f34505c = i12;
        }
    }

    public ActivityFramesTracker(LoadClass loadClass, SentryAndroidOptions sentryAndroidOptions, MainLooperHandler mainLooperHandler) {
        this.f34498a = null;
        this.f34500c = new ConcurrentHashMap();
        this.f34501d = new WeakHashMap();
        if (loadClass.m30924a("androidx.core.app.FrameMetricsAggregator", sentryAndroidOptions.getLogger())) {
            this.f34498a = new FrameMetricsAggregator();
        }
        this.f34499b = sentryAndroidOptions;
        this.f34502e = mainLooperHandler;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m30908e(final Activity activity) {
        if (m30911h()) {
            m30916m(new Runnable() { // from class: io.sentry.android.core.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34483e.m30912i(activity);
                }
            }, "FrameMetricsAggregator.add");
            m30918o(activity);
        }
    }

    /* JADX INFO: renamed from: f */
    public final b m30909f() {
        FrameMetricsAggregator frameMetricsAggregator;
        int i10;
        int i11;
        SparseIntArray sparseIntArray;
        if (!m30911h() || (frameMetricsAggregator = this.f34498a) == null) {
            return null;
        }
        SparseIntArray[] metrics = frameMetricsAggregator.getMetrics();
        int i12 = 0;
        if (metrics == null || metrics.length <= 0 || (sparseIntArray = metrics[0]) == null) {
            i10 = 0;
            i11 = 0;
        } else {
            int i13 = 0;
            i10 = 0;
            i11 = 0;
            while (i12 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i12);
                int iValueAt = sparseIntArray.valueAt(i12);
                i13 += iValueAt;
                if (iKeyAt > 700) {
                    i11 += iValueAt;
                } else if (iKeyAt > 16) {
                    i10 += iValueAt;
                }
                i12++;
            }
            i12 = i13;
        }
        return new b(i12, i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public final b m30910g(Activity activity) {
        b bVarM30909f;
        b bVarRemove = this.f34501d.remove(activity);
        if (bVarRemove == null || (bVarM30909f = m30909f()) == null) {
            return null;
        }
        return new b(bVarM30909f.f34503a - bVarRemove.f34503a, bVarM30909f.f34504b - bVarRemove.f34504b, bVarM30909f.f34505c - bVarRemove.f34505c);
    }

    /* JADX INFO: renamed from: h */
    public boolean m30911h() {
        return (this.f34498a == null || !this.f34499b.isEnableFramesTracking() || this.f34499b.isEnablePerformanceV2()) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m30912i(Activity activity) {
        this.f34498a.add(activity);
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m30913j(Runnable runnable, String str) {
        try {
            runnable.run();
        } catch (Throwable unused) {
            if (str != null) {
                this.f34499b.getLogger().mo30037c(SentryLevel.WARNING, "Failed to execute " + str, new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m30914k(Activity activity) {
        this.f34498a.remove(activity);
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m30915l() {
        this.f34498a.stop();
    }

    /* JADX INFO: renamed from: m */
    public final void m30916m(final Runnable runnable, final String str) {
        try {
            if (AndroidMainThreadChecker.m30991b().mo30992a()) {
                runnable.run();
            } else {
                this.f34502e.m30928b(new Runnable() { // from class: io.sentry.android.core.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34490e.m30913j(runnable, str);
                    }
                });
            }
        } catch (Throwable unused) {
            if (str != null) {
                this.f34499b.getLogger().mo30037c(SentryLevel.WARNING, "Failed to execute " + str, new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public synchronized void m30917n(final Activity activity, SentryId sentryId) {
        try {
            if (m30911h()) {
                m30916m(new Runnable() { // from class: io.sentry.android.core.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34495e.m30914k(activity);
                    }
                }, null);
                b bVarM30910g = m30910g(activity);
                if (bVarM30910g != null && (bVarM30910g.f34503a != 0 || bVarM30910g.f34504b != 0 || bVarM30910g.f34505c != 0)) {
                    MeasurementValue measurementValue = new MeasurementValue(Integer.valueOf(bVarM30910g.f34503a), "none");
                    MeasurementValue measurementValue2 = new MeasurementValue(Integer.valueOf(bVarM30910g.f34504b), "none");
                    MeasurementValue measurementValue3 = new MeasurementValue(Integer.valueOf(bVarM30910g.f34505c), "none");
                    HashMap map = new HashMap();
                    map.put("frames_total", measurementValue);
                    map.put("frames_slow", measurementValue2);
                    map.put("frames_frozen", measurementValue3);
                    this.f34500c.put(sentryId, map);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m30918o(Activity activity) {
        b bVarM30909f = m30909f();
        if (bVarM30909f != null) {
            this.f34501d.put(activity, bVarM30909f);
        }
    }

    /* JADX INFO: renamed from: p */
    public synchronized void m30919p() {
        try {
            if (m30911h()) {
                m30916m(new Runnable() { // from class: io.sentry.android.core.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34489e.m30915l();
                    }
                }, "FrameMetricsAggregator.stop");
                this.f34498a.reset();
            }
            this.f34500c.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    public synchronized Map<String, MeasurementValue> m30920q(SentryId sentryId) {
        if (!m30911h()) {
            return null;
        }
        Map<String, MeasurementValue> map = this.f34500c.get(sentryId);
        this.f34500c.remove(sentryId);
        return map;
    }

    public ActivityFramesTracker(LoadClass loadClass, SentryAndroidOptions sentryAndroidOptions) {
        this(loadClass, sentryAndroidOptions, new MainLooperHandler());
    }
}
