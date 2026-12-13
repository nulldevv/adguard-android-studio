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
/* JADX INFO: loaded from: classes2.dex */
public final class PerformanceAndroidEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public boolean f14782e = false;

    /* JADX INFO: renamed from: i */
    public final ActivityFramesTracker f14783i;

    /* JADX INFO: renamed from: j */
    public final SentryAndroidOptions f14784j;

    public PerformanceAndroidEventProcessor(SentryAndroidOptions sentryAndroidOptions, ActivityFramesTracker activityFramesTracker) {
        this.f14784j = (SentryAndroidOptions) Objects.m18574c(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f14783i = (ActivityFramesTracker) Objects.m18574c(activityFramesTracker, "ActivityFramesTracker is required");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m16873c(double d9, SentrySpan sentrySpan) {
        return d9 >= sentrySpan.m18027f().doubleValue() && (sentrySpan.m18028g() == null || d9 <= sentrySpan.m18028g().doubleValue());
    }

    /* JADX INFO: renamed from: e */
    public static SentrySpan m16874e(TimeSpan timeSpan, SpanId spanId, SentryId sentryId, String str) {
        HashMap map = new HashMap(2);
        map.put("thread.id", Long.valueOf(Looper.getMainLooper().getThread().getId()));
        map.put("thread.name", "main");
        Boolean bool = Boolean.TRUE;
        map.put("ui.contributes_to_ttid", bool);
        map.put("ui.contributes_to_ttfd", bool);
        return new SentrySpan(Double.valueOf(timeSpan.m16911m()), Double.valueOf(timeSpan.m16908j()), sentryId, new SpanId(), spanId, str, timeSpan.m16904e(), SpanStatus.OK, "auto.ui", new ConcurrentHashMap(), new ConcurrentHashMap(), null, map);
    }

    /* JADX INFO: renamed from: a */
    public final void m16875a(AppStartMetrics appStartMetrics, SentryTransaction sentryTransaction) {
        SpanContext spanContextM17804e;
        SpanId spanIdM18026e;
        if (appStartMetrics.m16891j() == AppStartMetrics.a.COLD && (spanContextM17804e = sentryTransaction.m18490C().m17804e()) != null) {
            SentryId sentryIdM16086k = spanContextM17804e.m16086k();
            Iterator<SentrySpan> it = sentryTransaction.m18107q0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    spanIdM18026e = null;
                    break;
                }
                SentrySpan next = it.next();
                if (next.m18025d().contentEquals("app.start.cold")) {
                    spanIdM18026e = next.m18026e();
                    break;
                }
            }
            long jM16893l = appStartMetrics.m16893l();
            TimeSpan timeSpanM16889h = appStartMetrics.m16889h();
            if (timeSpanM16889h.m16915q() && Math.abs(jM16893l - timeSpanM16889h.m16912n()) <= 10000) {
                TimeSpan timeSpan = new TimeSpan();
                timeSpan.m16919u(timeSpanM16889h.m16912n());
                timeSpan.m16918t(timeSpanM16889h.m16910l());
                timeSpan.m16920v(jM16893l);
                timeSpan.m16917s("Process Initialization");
                sentryTransaction.m18107q0().add(m16874e(timeSpan, spanIdM18026e, sentryIdM16086k, "process.load"));
            }
            List<TimeSpan> listM16894m = appStartMetrics.m16894m();
            if (!listM16894m.isEmpty()) {
                Iterator<TimeSpan> it2 = listM16894m.iterator();
                while (it2.hasNext()) {
                    sentryTransaction.m18107q0().add(m16874e(it2.next(), spanIdM18026e, sentryIdM16086k, "contentprovider.load"));
                }
            }
            TimeSpan timeSpanM16892k = appStartMetrics.m16892k();
            if (timeSpanM16892k.m16916r()) {
                sentryTransaction.m18107q0().add(m16874e(timeSpanM16892k, spanIdM18026e, sentryIdM16086k, "application.load"));
            }
            List<ActivityLifecycleTimeSpan> listM16886e = appStartMetrics.m16886e();
            if (listM16886e.isEmpty()) {
                return;
            }
            for (ActivityLifecycleTimeSpan activityLifecycleTimeSpan : listM16886e) {
                if (activityLifecycleTimeSpan.m16879e().m16915q() && activityLifecycleTimeSpan.m16879e().m16916r()) {
                    sentryTransaction.m18107q0().add(m16874e(activityLifecycleTimeSpan.m16879e(), spanIdM18026e, sentryIdM16086k, "activity.load"));
                }
                if (activityLifecycleTimeSpan.m16880f().m16915q() && activityLifecycleTimeSpan.m16880f().m16916r()) {
                    sentryTransaction.m18107q0().add(m16874e(activityLifecycleTimeSpan.m16880f(), spanIdM18026e, sentryIdM16086k, "activity.load"));
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m16876b(SentryTransaction sentryTransaction) {
        for (SentrySpan sentrySpan : sentryTransaction.m18107q0()) {
            if (sentrySpan.m18025d().contentEquals("app.start.cold") || sentrySpan.m18025d().contentEquals("app.start.warm")) {
                return true;
            }
        }
        SpanContext spanContextM17804e = sentryTransaction.m18490C().m17804e();
        return spanContextM17804e != null && (spanContextM17804e.m16077b().equals("app.start.cold") || spanContextM17804e.m16077b().equals("app.start.warm"));
    }

    /* JADX INFO: renamed from: d */
    public final void m16877d(SentryTransaction sentryTransaction) {
        Object obj;
        SentrySpan sentrySpan = null;
        SentrySpan sentrySpan2 = null;
        for (SentrySpan sentrySpan3 : sentryTransaction.m18107q0()) {
            if ("ui.load.initial_display".equals(sentrySpan3.m18025d())) {
                sentrySpan = sentrySpan3;
            } else if ("ui.load.full_display".equals(sentrySpan3.m18025d())) {
                sentrySpan2 = sentrySpan3;
            }
            if (sentrySpan != null && sentrySpan2 != null) {
                break;
            }
        }
        if (sentrySpan == null && sentrySpan2 == null) {
            return;
        }
        for (SentrySpan sentrySpan4 : sentryTransaction.m18107q0()) {
            if (sentrySpan4 != sentrySpan && sentrySpan4 != sentrySpan2) {
                Map<String, Object> mapM18023b = sentrySpan4.m18023b();
                boolean z9 = false;
                boolean z10 = sentrySpan != null && m16873c(sentrySpan4.m18027f().doubleValue(), sentrySpan) && (mapM18023b == null || (obj = mapM18023b.get("thread.name")) == null || "main".equals(obj));
                if (sentrySpan2 != null && m16873c(sentrySpan4.m18027f().doubleValue(), sentrySpan2)) {
                    z9 = true;
                }
                if (z10 || z9) {
                    Map<String, Object> mapM18023b2 = sentrySpan4.m18023b();
                    if (mapM18023b2 == null) {
                        mapM18023b2 = new ConcurrentHashMap<>();
                        sentrySpan4.m18029h(mapM18023b2);
                    }
                    if (z10) {
                        mapM18023b2.put("ui.contributes_to_ttid", Boolean.TRUE);
                    }
                    if (z9) {
                        mapM18023b2.put("ui.contributes_to_ttfd", Boolean.TRUE);
                    }
                }
            }
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: m */
    public synchronized SentryTransaction mo16568m(SentryTransaction sentryTransaction, Hint hint) {
        Map<String, MeasurementValue> mapM16740q;
        try {
            if (!this.f14784j.isTracingEnabled()) {
                return sentryTransaction;
            }
            if (m16876b(sentryTransaction)) {
                if (!this.f14782e) {
                    long jM16905f = AppStartMetrics.m16883n().m16890i(this.f14784j).m16905f();
                    if (jM16905f != 0) {
                        sentryTransaction.m18105o0().put(AppStartMetrics.m16883n().m16891j() == AppStartMetrics.a.COLD ? "app_start_cold" : "app_start_warm", new MeasurementValue(Float.valueOf(jM16905f), MeasurementUnit.a.MILLISECOND.apiName()));
                        m16875a(AppStartMetrics.m16883n(), sentryTransaction);
                        this.f14782e = true;
                    }
                }
                App appM17800a = sentryTransaction.m18490C().m17800a();
                if (appM17800a == null) {
                    appM17800a = new App();
                    sentryTransaction.m18490C().m17805f(appM17800a);
                }
                appM17800a.m17792s(AppStartMetrics.m16883n().m16891j() == AppStartMetrics.a.COLD ? "cold" : "warm");
            }
            m16877d(sentryTransaction);
            SentryId sentryIdM18494G = sentryTransaction.m18494G();
            SpanContext spanContextM17804e = sentryTransaction.m18490C().m17804e();
            if (sentryIdM18494G != null && spanContextM17804e != null && spanContextM17804e.m16077b().contentEquals("ui.load") && (mapM16740q = this.f14783i.m16740q(sentryIdM18494G)) != null) {
                sentryTransaction.m18105o0().putAll(mapM16740q);
            }
            return sentryTransaction;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo16564i(SentryEvent sentryEvent, Hint hint) {
        return sentryEvent;
    }
}
