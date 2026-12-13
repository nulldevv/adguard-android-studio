package io.sentry.android.core;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import io.sentry.FullyDisplayedReporter;
import io.sentry.IHub;
import io.sentry.IScope;
import io.sentry.ISpan;
import io.sentry.ITransaction;
import io.sentry.Instrumenter;
import io.sentry.Integration;
import io.sentry.MeasurementUnit;
import io.sentry.NoOpTransaction;
import io.sentry.Scope2;
import io.sentry.ScopeCallback;
import io.sentry.SentryDate;
import io.sentry.SentryLevel;
import io.sentry.SentryNanotimeDate;
import io.sentry.SentryOptions;
import io.sentry.SpanStatus;
import io.sentry.TracesSamplingDecision;
import io.sentry.TransactionContext;
import io.sentry.TransactionFinishedCallback;
import io.sentry.TransactionOptions;
import io.sentry.android.core.internal.util.ClassUtil2;
import io.sentry.android.core.internal.util.FirstDrawDoneListener;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import io.sentry.util.TracingUtils;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityLifecycleIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: e */
    public final Application f34226e;

    /* JADX INFO: renamed from: i */
    public final BuildInfoProvider f34227i;

    /* JADX INFO: renamed from: j */
    public IHub f34228j;

    /* JADX INFO: renamed from: k */
    public SentryAndroidOptions f34229k;

    /* JADX INFO: renamed from: n */
    public boolean f34232n;

    /* JADX INFO: renamed from: q */
    public ISpan f34235q;

    /* JADX INFO: renamed from: x */
    public final ActivityFramesTracker f34242x;

    /* JADX INFO: renamed from: l */
    public boolean f34230l = false;

    /* JADX INFO: renamed from: m */
    public boolean f34231m = false;

    /* JADX INFO: renamed from: o */
    public boolean f34233o = false;

    /* JADX INFO: renamed from: p */
    public FullyDisplayedReporter f34234p = null;

    /* JADX INFO: renamed from: r */
    public final WeakHashMap<Activity, ISpan> f34236r = new WeakHashMap<>();

    /* JADX INFO: renamed from: s */
    public final WeakHashMap<Activity, ISpan> f34237s = new WeakHashMap<>();

    /* JADX INFO: renamed from: t */
    public SentryDate f34238t = new SentryNanotimeDate(new Date(0), 0);

    /* JADX INFO: renamed from: u */
    public final Handler f34239u = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: v */
    public Future<?> f34240v = null;

    /* JADX INFO: renamed from: w */
    public final WeakHashMap<Activity, ITransaction> f34241w = new WeakHashMap<>();

    public ActivityLifecycleIntegration(Application application, BuildInfoProvider buildInfoProvider, ActivityFramesTracker activityFramesTracker) {
        this.f34226e = (Application) Objects.m32754c(application, "Application is required");
        this.f34227i = (BuildInfoProvider) Objects.m32754c(buildInfoProvider, "BuildInfoProvider is required");
        this.f34242x = (ActivityFramesTracker) Objects.m32754c(activityFramesTracker, "ActivityFramesTracker is required");
        if (buildInfoProvider.m30808d() >= 29) {
            this.f34232n = true;
        }
    }

    /* JADX INFO: renamed from: S0 */
    private String m30628S0(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: b1 */
    public static /* synthetic */ void m30630b1(ITransaction iTransaction, IScope iScope, ITransaction iTransaction2) {
        if (iTransaction2 == iTransaction) {
            iScope.mo30390e();
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m30636E0(ISpan iSpan) {
        if (iSpan == null || iSpan.mo30110d()) {
            return;
        }
        iSpan.mo30122j();
    }

    /* JADX INFO: renamed from: I0 */
    public final void m30637I0(ISpan iSpan, SentryDate sentryDate) {
        m30638P0(iSpan, sentryDate, null);
    }

    /* JADX INFO: renamed from: P0 */
    public final void m30638P0(ISpan iSpan, SentryDate sentryDate, SpanStatus spanStatus) {
        if (iSpan == null || iSpan.mo30110d()) {
            return;
        }
        if (spanStatus == null) {
            spanStatus = iSpan.mo30131r() != null ? iSpan.mo30131r() : SpanStatus.OK;
        }
        iSpan.mo30134u(spanStatus, sentryDate);
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m30639Q0(ISpan iSpan, SpanStatus spanStatus) {
        if (iSpan == null || iSpan.mo30110d()) {
            return;
        }
        iSpan.mo30118h(spanStatus);
    }

    /* JADX INFO: renamed from: R0 */
    public final void m30640R0(final ITransaction iTransaction, ISpan iSpan, ISpan iSpan2) {
        if (iTransaction == null || iTransaction.mo30110d()) {
            return;
        }
        m30639Q0(iSpan, SpanStatus.DEADLINE_EXCEEDED);
        m30654h1(iSpan2, iSpan);
        m30658l0();
        SpanStatus spanStatusMo30131r = iTransaction.mo30131r();
        if (spanStatusMo30131r == null) {
            spanStatusMo30131r = SpanStatus.OK;
        }
        iTransaction.mo30118h(spanStatusMo30131r);
        IHub iHub = this.f34228j;
        if (iHub != null) {
            iHub.mo30213s(new ScopeCallback() { // from class: io.sentry.android.core.m
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo30047a(IScope iScope) {
                    this.f34629a.m30649c1(iTransaction, iScope);
                }
            });
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final String m30641T0(boolean z9) {
        return z9 ? "Cold Start" : "Warm Start";
    }

    /* JADX INFO: renamed from: U0 */
    public final String m30642U0(boolean z9) {
        return z9 ? "app.start.cold" : "app.start.warm";
    }

    /* JADX INFO: renamed from: V0 */
    public final String m30643V0(ISpan iSpan) {
        String description = iSpan.getDescription();
        if (description != null && description.endsWith(" - Deadline Exceeded")) {
            return description;
        }
        return iSpan.getDescription() + " - Deadline Exceeded";
    }

    /* JADX INFO: renamed from: W0 */
    public final String m30644W0(String str) {
        return str + " full display";
    }

    /* JADX INFO: renamed from: X0 */
    public final String m30645X0(String str) {
        return str + " initial display";
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m30646Y0(SentryAndroidOptions sentryAndroidOptions) {
        return sentryAndroidOptions.isTracingEnabled() && sentryAndroidOptions.isEnableAutoActivityLifecycleTracing();
    }

    /* JADX INFO: renamed from: Z0 */
    public final boolean m30647Z0(Activity activity) {
        return this.f34241w.containsKey(activity);
    }

    /* JADX INFO: renamed from: a1 */
    public final /* synthetic */ void m30648a1(IScope iScope, ITransaction iTransaction, ITransaction iTransaction2) {
        if (iTransaction2 == null) {
            iScope.mo30409x(iTransaction);
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.f34229k;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", iTransaction.getName());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34226e.unregisterActivityLifecycleCallbacks(this);
        SentryAndroidOptions sentryAndroidOptions = this.f34229k;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "ActivityLifecycleIntegration removed.", new Object[0]);
        }
        this.f34242x.m30919p();
    }

    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void m30655i1(final IScope iScope, final ITransaction iTransaction) {
        iScope.mo30408w(new Scope2.c() { // from class: io.sentry.android.core.r
            @Override // io.sentry.Scope2.c
            /* JADX INFO: renamed from: a */
            public final void mo30075a(ITransaction iTransaction2) {
                this.f34677a.m30648a1(iScope, iTransaction, iTransaction2);
            }
        });
    }

    /* JADX INFO: renamed from: g1 */
    public final /* synthetic */ void m30653g1(WeakReference weakReference, String str, ITransaction iTransaction) {
        Activity activity = (Activity) weakReference.get();
        if (activity != null) {
            this.f34242x.m30917n(activity, iTransaction.mo30127n());
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.f34229k;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30037c(SentryLevel.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", str);
        }
    }

    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m30652f1(ISpan iSpan, ISpan iSpan2) {
        AppStartMetrics appStartMetricsM31062n = AppStartMetrics.m31062n();
        TimeSpan timeSpanM31068h = appStartMetricsM31062n.m31068h();
        TimeSpan timeSpanM31074o = appStartMetricsM31062n.m31074o();
        if (timeSpanM31068h.m31094q() && timeSpanM31068h.m31093p()) {
            timeSpanM31068h.m31100w();
        }
        if (timeSpanM31074o.m31094q() && timeSpanM31074o.m31093p()) {
            timeSpanM31074o.m31100w();
        }
        m30664s0();
        SentryAndroidOptions sentryAndroidOptions = this.f34229k;
        if (sentryAndroidOptions == null || iSpan2 == null) {
            m30636E0(iSpan2);
            return;
        }
        SentryDate sentryDateNow = sentryAndroidOptions.getDateProvider().now();
        long millis = TimeUnit.NANOSECONDS.toMillis(sentryDateNow.mo31830d(iSpan2.mo30137x()));
        Long lValueOf = Long.valueOf(millis);
        MeasurementUnit.a aVar = MeasurementUnit.a.MILLISECOND;
        iSpan2.mo30124k("time_to_initial_display", lValueOf, aVar);
        if (iSpan != null && iSpan.mo30110d()) {
            iSpan.mo30114f(sentryDateNow);
            iSpan2.mo30124k("time_to_full_display", Long.valueOf(millis), aVar);
        }
        m30637I0(iSpan2, sentryDateNow);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m30657k1(Bundle bundle) {
        SentryAndroidOptions sentryAndroidOptions;
        if (this.f34228j != null && this.f34238t.mo31685j() == 0) {
            this.f34238t = this.f34228j.mo30216v().getDateProvider().now();
        } else if (this.f34238t.mo31685j() == 0) {
            this.f34238t = AndroidDateUtils.m31103a();
        }
        if (this.f34233o || (sentryAndroidOptions = this.f34229k) == null || sentryAndroidOptions.isEnablePerformanceV2()) {
            return;
        }
        AppStartMetrics.m31062n().m31080u(bundle == null ? AppStartMetrics.a.COLD : AppStartMetrics.a.WARM);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m30658l0() {
        Future<?> future = this.f34240v;
        if (future != null) {
            future.cancel(false);
            this.f34240v = null;
        }
    }

    /* JADX INFO: renamed from: l1 */
    public final void m30659l1(ISpan iSpan) {
        if (iSpan != null) {
            iSpan.mo30130q().m30268m("auto.ui.activity");
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final void m30660m1(Activity activity) {
        SentryDate sentryDateM31088k;
        Boolean boolValueOf;
        SentryDate sentryDate;
        final WeakReference weakReference = new WeakReference(activity);
        if (this.f34228j == null || m30647Z0(activity)) {
            return;
        }
        if (!this.f34230l) {
            this.f34241w.put(activity, NoOpTransaction.m30186y());
            TracingUtils.m32791h(this.f34228j);
            return;
        }
        m30661n1();
        final String strM30628S0 = m30628S0(activity);
        TimeSpan timeSpanM31069i = AppStartMetrics.m31062n().m31069i(this.f34229k);
        TracesSamplingDecision tracesSamplingDecision = null;
        if (ContextUtils2.m30837n() && timeSpanM31069i.m31094q()) {
            sentryDateM31088k = timeSpanM31069i.m31088k();
            boolValueOf = Boolean.valueOf(AppStartMetrics.m31062n().m31070j() == AppStartMetrics.a.COLD);
        } else {
            sentryDateM31088k = null;
            boolValueOf = null;
        }
        TransactionOptions transactionOptions = new TransactionOptions();
        transactionOptions.m30617n(Long.valueOf(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS));
        if (this.f34229k.isEnableActivityLifecycleTracingAutoFinish()) {
            transactionOptions.m30618o(this.f34229k.getIdleTimeout());
            transactionOptions.m30324d(true);
        }
        transactionOptions.m30621r(true);
        transactionOptions.m30620q(new TransactionFinishedCallback() { // from class: io.sentry.android.core.o
            @Override // io.sentry.TransactionFinishedCallback
            /* JADX INFO: renamed from: a */
            public final void mo30573a(ITransaction iTransaction) {
                this.f34637a.m30653g1(weakReference, strM30628S0, iTransaction);
            }
        });
        if (this.f34233o || sentryDateM31088k == null || boolValueOf == null) {
            sentryDate = this.f34238t;
        } else {
            TracesSamplingDecision tracesSamplingDecisionM31067g = AppStartMetrics.m31062n().m31067g();
            AppStartMetrics.m31062n().m31079t(null);
            tracesSamplingDecision = tracesSamplingDecisionM31067g;
            sentryDate = sentryDateM31088k;
        }
        transactionOptions.m30619p(sentryDate);
        transactionOptions.m30616m(tracesSamplingDecision != null);
        final ITransaction iTransactionMo30212q = this.f34228j.mo30212q(new TransactionContext(strM30628S0, TransactionNameSource.COMPONENT, "ui.load", tracesSamplingDecision), transactionOptions);
        m30659l1(iTransactionMo30212q);
        if (!this.f34233o && sentryDateM31088k != null && boolValueOf != null) {
            ISpan iSpanMo30120i = iTransactionMo30212q.mo30120i(m30642U0(boolValueOf.booleanValue()), m30641T0(boolValueOf.booleanValue()), sentryDateM31088k, Instrumenter.SENTRY);
            this.f34235q = iSpanMo30120i;
            m30659l1(iSpanMo30120i);
            m30664s0();
        }
        String strM30645X0 = m30645X0(strM30628S0);
        Instrumenter instrumenter = Instrumenter.SENTRY;
        final ISpan iSpanMo30120i2 = iTransactionMo30212q.mo30120i("ui.load.initial_display", strM30645X0, sentryDate, instrumenter);
        this.f34236r.put(activity, iSpanMo30120i2);
        m30659l1(iSpanMo30120i2);
        if (this.f34231m && this.f34234p != null && this.f34229k != null) {
            final ISpan iSpanMo30120i3 = iTransactionMo30212q.mo30120i("ui.load.full_display", m30644W0(strM30628S0), sentryDate, instrumenter);
            m30659l1(iSpanMo30120i3);
            try {
                this.f34237s.put(activity, iSpanMo30120i3);
                this.f34240v = this.f34229k.getExecutorService().mo30158b(new Runnable() { // from class: io.sentry.android.core.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34643e.m30654h1(iSpanMo30120i3, iSpanMo30120i2);
                    }
                }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            } catch (RejectedExecutionException e10) {
                this.f34229k.getLogger().mo30036b(SentryLevel.ERROR, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?", e10);
            }
        }
        this.f34228j.mo30213s(new ScopeCallback() { // from class: io.sentry.android.core.q
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo30047a(IScope iScope) {
                this.f34675a.m30655i1(iTransactionMo30212q, iScope);
            }
        });
        this.f34241w.put(activity, iTransactionMo30212q);
    }

    /* JADX INFO: renamed from: n1 */
    public final void m30661n1() {
        for (Map.Entry<Activity, ITransaction> entry : this.f34241w.entrySet()) {
            m30640R0(entry.getValue(), this.f34236r.get(entry.getKey()), this.f34237s.get(entry.getKey()));
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final void m30662o1(Activity activity, boolean z9) {
        if (this.f34230l && z9) {
            m30640R0(this.f34241w.get(activity), null, null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        FullyDisplayedReporter fullyDisplayedReporter;
        SentryAndroidOptions sentryAndroidOptions;
        try {
            m30657k1(bundle);
            if (this.f34228j != null && (sentryAndroidOptions = this.f34229k) != null && sentryAndroidOptions.isEnableScreenTracking()) {
                final String strM30996a = ClassUtil2.m30996a(activity);
                this.f34228j.mo30213s(new ScopeCallback() { // from class: io.sentry.android.core.i
                    @Override // io.sentry.ScopeCallback
                    /* JADX INFO: renamed from: a */
                    public final void mo30047a(IScope iScope) {
                        iScope.mo30402q(strM30996a);
                    }
                });
            }
            m30660m1(activity);
            final ISpan iSpan = this.f34237s.get(activity);
            this.f34233o = true;
            if (this.f34230l && iSpan != null && (fullyDisplayedReporter = this.f34234p) != null) {
                fullyDisplayedReporter.m30041b(new FullyDisplayedReporter.a() { // from class: io.sentry.android.core.j
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityDestroyed(Activity activity) {
        try {
            if (this.f34230l) {
                m30639Q0(this.f34235q, SpanStatus.CANCELLED);
                ISpan iSpan = this.f34236r.get(activity);
                ISpan iSpan2 = this.f34237s.get(activity);
                m30639Q0(iSpan, SpanStatus.DEADLINE_EXCEEDED);
                m30654h1(iSpan2, iSpan);
                m30658l0();
                m30662o1(activity, true);
                this.f34235q = null;
                this.f34236r.remove(activity);
                this.f34237s.remove(activity);
            }
            this.f34241w.remove(activity);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityPaused(Activity activity) {
        try {
            if (!this.f34232n) {
                this.f34233o = true;
                IHub iHub = this.f34228j;
                if (iHub == null) {
                    this.f34238t = AndroidDateUtils.m31103a();
                } else {
                    this.f34238t = iHub.mo30216v().getDateProvider().now();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(@NonNull Activity activity) {
        if (this.f34232n) {
            this.f34233o = true;
            IHub iHub = this.f34228j;
            if (iHub == null) {
                this.f34238t = AndroidDateUtils.m31103a();
            } else {
                this.f34238t = iHub.mo30216v().getDateProvider().now();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        try {
            if (this.f34230l) {
                final ISpan iSpan = this.f34236r.get(activity);
                final ISpan iSpan2 = this.f34237s.get(activity);
                View viewFindViewById = activity.findViewById(R.id.content);
                if (viewFindViewById != null) {
                    FirstDrawDoneListener.m31008g(viewFindViewById, new Runnable() { // from class: io.sentry.android.core.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f34622e.m30650e1(iSpan2, iSpan);
                        }
                    }, this.f34227i);
                } else {
                    this.f34239u.post(new Runnable() { // from class: io.sentry.android.core.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f34626e.m30652f1(iSpan2, iSpan);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (this.f34230l) {
            this.f34242x.m30908e(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public void m30649c1(final IScope iScope, final ITransaction iTransaction) {
        iScope.mo30408w(new Scope2.c() { // from class: io.sentry.android.core.n
            @Override // io.sentry.Scope2.c
            /* JADX INFO: renamed from: a */
            public final void mo30075a(ITransaction iTransaction2) {
                ActivityLifecycleIntegration.m30630b1(iTransaction, iScope, iTransaction2);
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public final void m30664s0() {
        SentryDate sentryDateM31085f = AppStartMetrics.m31062n().m31069i(this.f34229k).m31085f();
        if (!this.f34230l || sentryDateM31085f == null) {
            return;
        }
        m30637I0(this.f34235q, sentryDateM31085f);
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        this.f34229k = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f34228j = (IHub) Objects.m32754c(iHub, "Hub is required");
        this.f34230l = m30646Y0(this.f34229k);
        this.f34234p = this.f34229k.getFullyDisplayedReporter();
        this.f34231m = this.f34229k.isEnableTimeToFullDisplayTracing();
        this.f34226e.registerActivityLifecycleCallbacks(this);
        this.f34229k.getLogger().mo30037c(SentryLevel.DEBUG, "ActivityLifecycleIntegration installed.", new Object[0]);
        IntegrationUtils.m32738a("ActivityLifecycle");
    }

    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public final void m30654h1(ISpan iSpan, ISpan iSpan2) {
        if (iSpan == null || iSpan.mo30110d()) {
            return;
        }
        iSpan.mo30126m(m30643V0(iSpan));
        SentryDate sentryDateMo30132s = iSpan2 != null ? iSpan2.mo30132s() : null;
        if (sentryDateMo30132s == null) {
            sentryDateMo30132s = iSpan.mo30137x();
        }
        m30638P0(iSpan, sentryDateMo30132s, SpanStatus.DEADLINE_EXCEEDED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(@NonNull Activity activity) {
    }
}
