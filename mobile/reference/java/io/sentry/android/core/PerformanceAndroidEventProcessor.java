package io.sentry.android.core;

import android.os.Looper;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.MeasurementUnit;
import io.sentry.SentryEvent;
import io.sentry.SpanContext;
import io.sentry.SpanId;
import io.sentry.SpanStatus;
import io.sentry.android.core.performance.ActivityLifecycleTimeSpan;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.protocol.App;
import io.sentry.protocol.MeasurementValue;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentrySpan;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.Objects;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.android.core.n0, reason: use source file name */
/* JADX INFO: compiled from: PerformanceAndroidEventProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PerformanceAndroidEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public boolean f34634e = false;

    /* JADX INFO: renamed from: i */
    public final ActivityFramesTracker f34635i;

    /* JADX INFO: renamed from: j */
    public final SentryAndroidOptions f34636j;

    public PerformanceAndroidEventProcessor(SentryAndroidOptions sentryAndroidOptions, ActivityFramesTracker activityFramesTracker) {
        this.f34636j = (SentryAndroidOptions) Objects.m32754c(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f34635i = (ActivityFramesTracker) Objects.m32754c(activityFramesTracker, "ActivityFramesTracker is required");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m31052c(double d10, SentrySpan sentrySpan) {
        return d10 >= sentrySpan.m32207f().doubleValue() && (sentrySpan.m32208g() == null || d10 <= sentrySpan.m32208g().doubleValue());
    }

    /* JADX INFO: renamed from: e */
    public static SentrySpan m31053e(TimeSpan timeSpan, SpanId spanId, SentryId sentryId, String str) {
        HashMap map = new HashMap(2);
        map.put("thread.id", Long.valueOf(Looper.getMainLooper().getThread().getId()));
        map.put("thread.name", "main");
        Boolean bool = Boolean.TRUE;
        map.put("ui.contributes_to_ttid", bool);
        map.put("ui.contributes_to_ttfd", bool);
        return new SentrySpan(Double.valueOf(timeSpan.m31090m()), Double.valueOf(timeSpan.m31087j()), sentryId, new SpanId(), spanId, str, timeSpan.m31083d(), SpanStatus.OK, "auto.ui", new ConcurrentHashMap(), new ConcurrentHashMap(), null, map);
    }

    /* JADX INFO: renamed from: a */
    public final void m31054a(AppStartMetrics appStartMetrics, SentryTransaction sentryTransaction) {
        SpanContext spanContextM31984e;
        SpanId spanIdM32206e;
        if (appStartMetrics.m31070j() == AppStartMetrics.a.COLD && (spanContextM31984e = sentryTransaction.m32670C().m31984e()) != null) {
            SentryId sentryIdM30266k = spanContextM31984e.m30266k();
            Iterator<SentrySpan> it = sentryTransaction.m32287q0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    spanIdM32206e = null;
                    break;
                }
                SentrySpan next = it.next();
                if (next.m32205d().contentEquals("app.start.cold")) {
                    spanIdM32206e = next.m32206e();
                    break;
                }
            }
            long jM31072l = appStartMetrics.m31072l();
            TimeSpan timeSpanM31068h = appStartMetrics.m31068h();
            if (timeSpanM31068h.m31094q() && Math.abs(jM31072l - timeSpanM31068h.m31091n()) <= 10000) {
                TimeSpan timeSpan = new TimeSpan();
                timeSpan.m31098u(timeSpanM31068h.m31091n());
                timeSpan.m31097t(timeSpanM31068h.m31089l());
                timeSpan.m31099v(jM31072l);
                timeSpan.m31096s("Process Initialization");
                sentryTransaction.m32287q0().add(m31053e(timeSpan, spanIdM32206e, sentryIdM30266k, "process.load"));
            }
            List<TimeSpan> listM31073m = appStartMetrics.m31073m();
            if (!listM31073m.isEmpty()) {
                Iterator<TimeSpan> it2 = listM31073m.iterator();
                while (it2.hasNext()) {
                    sentryTransaction.m32287q0().add(m31053e(it2.next(), spanIdM32206e, sentryIdM30266k, "contentprovider.load"));
                }
            }
            TimeSpan timeSpanM31071k = appStartMetrics.m31071k();
            if (timeSpanM31071k.m31095r()) {
                sentryTransaction.m32287q0().add(m31053e(timeSpanM31071k, spanIdM32206e, sentryIdM30266k, "application.load"));
            }
            List<ActivityLifecycleTimeSpan> listM31065e = appStartMetrics.m31065e();
            if (listM31065e.isEmpty()) {
                return;
            }
            for (ActivityLifecycleTimeSpan activityLifecycleTimeSpan : listM31065e) {
                if (activityLifecycleTimeSpan.m31058d().m31094q() && activityLifecycleTimeSpan.m31058d().m31095r()) {
                    sentryTransaction.m32287q0().add(m31053e(activityLifecycleTimeSpan.m31058d(), spanIdM32206e, sentryIdM30266k, "activity.load"));
                }
                if (activityLifecycleTimeSpan.m31059e().m31094q() && activityLifecycleTimeSpan.m31059e().m31095r()) {
                    sentryTransaction.m32287q0().add(m31053e(activityLifecycleTimeSpan.m31059e(), spanIdM32206e, sentryIdM30266k, "activity.load"));
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31055b(SentryTransaction sentryTransaction) {
        for (SentrySpan sentrySpan : sentryTransaction.m32287q0()) {
            if (sentrySpan.m32205d().contentEquals("app.start.cold") || sentrySpan.m32205d().contentEquals("app.start.warm")) {
                return true;
            }
        }
        SpanContext spanContextM31984e = sentryTransaction.m32670C().m31984e();
        return spanContextM31984e != null && (spanContextM31984e.m30257b().equals("app.start.cold") || spanContextM31984e.m30257b().equals("app.start.warm"));
    }

    /* JADX INFO: renamed from: d */
    public final void m31056d(SentryTransaction sentryTransaction) {
        Object obj;
        SentrySpan sentrySpan = null;
        SentrySpan sentrySpan2 = null;
        for (SentrySpan sentrySpan3 : sentryTransaction.m32287q0()) {
            if ("ui.load.initial_display".equals(sentrySpan3.m32205d())) {
                sentrySpan = sentrySpan3;
            } else if ("ui.load.full_display".equals(sentrySpan3.m32205d())) {
                sentrySpan2 = sentrySpan3;
            }
            if (sentrySpan != null && sentrySpan2 != null) {
                break;
            }
        }
        if (sentrySpan == null && sentrySpan2 == null) {
            return;
        }
        for (SentrySpan sentrySpan4 : sentryTransaction.m32287q0()) {
            if (sentrySpan4 != sentrySpan && sentrySpan4 != sentrySpan2) {
                Map<String, Object> mapM32203b = sentrySpan4.m32203b();
                boolean z9 = false;
                boolean z10 = sentrySpan != null && m31052c(sentrySpan4.m32207f().doubleValue(), sentrySpan) && (mapM32203b == null || (obj = mapM32203b.get("thread.name")) == null || "main".equals(obj));
                if (sentrySpan2 != null && m31052c(sentrySpan4.m32207f().doubleValue(), sentrySpan2)) {
                    z9 = true;
                }
                if (z10 || z9) {
                    Map<String, Object> mapM32203b2 = sentrySpan4.m32203b();
                    if (mapM32203b2 == null) {
                        mapM32203b2 = new ConcurrentHashMap<>();
                        sentrySpan4.m32209h(mapM32203b2);
                    }
                    if (z10) {
                        mapM32203b2.put("ui.contributes_to_ttid", Boolean.TRUE);
                    }
                    if (z9) {
                        mapM32203b2.put("ui.contributes_to_ttfd", Boolean.TRUE);
                    }
                }
            }
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: n */
    public synchronized SentryTransaction mo30749n(SentryTransaction sentryTransaction, Hint hint) {
        Map<String, MeasurementValue> mapM30920q;
        try {
            if (!this.f34636j.isTracingEnabled()) {
                return sentryTransaction;
            }
            if (m31055b(sentryTransaction)) {
                if (!this.f34634e) {
                    long jM31084e = AppStartMetrics.m31062n().m31069i(this.f34636j).m31084e();
                    if (jM31084e != 0) {
                        sentryTransaction.m32285o0().put(AppStartMetrics.m31062n().m31070j() == AppStartMetrics.a.COLD ? "app_start_cold" : "app_start_warm", new MeasurementValue(Float.valueOf(jM31084e), MeasurementUnit.a.MILLISECOND.apiName()));
                        m31054a(AppStartMetrics.m31062n(), sentryTransaction);
                        this.f34634e = true;
                    }
                }
                App appM31980a = sentryTransaction.m32670C().m31980a();
                if (appM31980a == null) {
                    appM31980a = new App();
                    sentryTransaction.m32670C().m31985f(appM31980a);
                }
                appM31980a.m31972s(AppStartMetrics.m31062n().m31070j() == AppStartMetrics.a.COLD ? "cold" : "warm");
            }
            m31056d(sentryTransaction);
            SentryId sentryIdM32674G = sentryTransaction.m32674G();
            SpanContext spanContextM31984e = sentryTransaction.m32670C().m31984e();
            if (sentryIdM32674G != null && spanContextM31984e != null && spanContextM31984e.m30257b().contentEquals("ui.load") && (mapM30920q = this.f34635i.m30920q(sentryIdM32674G)) != null) {
                sentryTransaction.m32285o0().putAll(mapM30920q);
            }
            return sentryTransaction;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo30744i(SentryEvent sentryEvent, Hint hint) {
        return sentryEvent;
    }
}
