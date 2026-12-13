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

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityLifecycleIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: e */
    public final Application f14374e;

    /* JADX INFO: renamed from: i */
    public final BuildInfoProvider f14375i;

    /* JADX INFO: renamed from: j */
    public IHub f14376j;

    /* JADX INFO: renamed from: k */
    public SentryAndroidOptions f14377k;

    /* JADX INFO: renamed from: n */
    public boolean f14380n;

    /* JADX INFO: renamed from: q */
    public ISpan f14383q;

    /* JADX INFO: renamed from: x */
    public final ActivityFramesTracker f14390x;

    /* JADX INFO: renamed from: l */
    public boolean f14378l = false;

    /* JADX INFO: renamed from: m */
    public boolean f14379m = false;

    /* JADX INFO: renamed from: o */
    public boolean f14381o = false;

    /* JADX INFO: renamed from: p */
    public FullyDisplayedReporter f14382p = null;

    /* JADX INFO: renamed from: r */
    public final WeakHashMap<Activity, ISpan> f14384r = new WeakHashMap<>();

    /* JADX INFO: renamed from: s */
    public final WeakHashMap<Activity, ISpan> f14385s = new WeakHashMap<>();

    /* JADX INFO: renamed from: t */
    public SentryDate f14386t = new SentryNanotimeDate(new Date(0), 0);

    /* JADX INFO: renamed from: u */
    public final Handler f14387u = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: v */
    public Future<?> f14388v = null;

    /* JADX INFO: renamed from: w */
    public final WeakHashMap<Activity, ITransaction> f14389w = new WeakHashMap<>();

    public ActivityLifecycleIntegration(Application application, BuildInfoProvider buildInfoProvider, ActivityFramesTracker activityFramesTracker) {
        this.f14374e = (Application) Objects.m18574c(application, "Application is required");
        this.f14375i = (BuildInfoProvider) Objects.m18574c(buildInfoProvider, "BuildInfoProvider is required");
        this.f14390x = (ActivityFramesTracker) Objects.m18574c(activityFramesTracker, "ActivityFramesTracker is required");
        if (buildInfoProvider.m16628d() >= 29) {
            this.f14380n = true;
        }
    }

    /* JADX INFO: renamed from: N0 */
    private String m16447N0(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: W0 */
    public static /* synthetic */ void m16450W0(ITransaction iTransaction, IScope iScope, ITransaction iTransaction2) {
        if (iTransaction2 == iTransaction) {
            iScope.mo16210e();
        }
    }

    /* JADX INFO: renamed from: A0 */
    public final void m16456A0(ISpan iSpan) {
        if (iSpan == null || iSpan.mo15930d()) {
            return;
        }
        iSpan.mo15942j();
    }

    /* JADX INFO: renamed from: D0 */
    public final void m16457D0(ISpan iSpan, SentryDate sentryDate) {
        m16458H0(iSpan, sentryDate, null);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m16458H0(ISpan iSpan, SentryDate sentryDate, SpanStatus spanStatus) {
        if (iSpan == null || iSpan.mo15930d()) {
            return;
        }
        if (spanStatus == null) {
            spanStatus = iSpan.mo15951r() != null ? iSpan.mo15951r() : SpanStatus.OK;
        }
        iSpan.mo15954u(spanStatus, sentryDate);
    }

    /* JADX INFO: renamed from: L0 */
    public final void m16459L0(ISpan iSpan, SpanStatus spanStatus) {
        if (iSpan == null || iSpan.mo15930d()) {
            return;
        }
        iSpan.mo15938h(spanStatus);
    }

    /* JADX INFO: renamed from: M0 */
    public final void m16460M0(final ITransaction iTransaction, ISpan iSpan, ISpan iSpan2) {
        if (iTransaction == null || iTransaction.mo15930d()) {
            return;
        }
        m16459L0(iSpan, SpanStatus.DEADLINE_EXCEEDED);
        m16474c1(iSpan2, iSpan);
        m16478g0();
        SpanStatus spanStatusMo15951r = iTransaction.mo15951r();
        if (spanStatusMo15951r == null) {
            spanStatusMo15951r = SpanStatus.OK;
        }
        iTransaction.mo15938h(spanStatusMo15951r);
        IHub iHub = this.f14376j;
        if (iHub != null) {
            iHub.mo16033s(new ScopeCallback() { // from class: io.sentry.android.core.m
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo15867a(IScope iScope) {
                    this.f14777a.m16470X0(iTransaction, iScope);
                }
            });
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final String m16461O0(boolean z9) {
        return z9 ? "Cold Start" : "Warm Start";
    }

    /* JADX INFO: renamed from: P0 */
    public final String m16462P0(boolean z9) {
        return z9 ? "app.start.cold" : "app.start.warm";
    }

    /* JADX INFO: renamed from: Q0 */
    public final String m16463Q0(ISpan iSpan) {
        String description = iSpan.getDescription();
        if (description != null && description.endsWith(" - Deadline Exceeded")) {
            return description;
        }
        return iSpan.getDescription() + " - Deadline Exceeded";
    }

    /* JADX INFO: renamed from: R0 */
    public final String m16464R0(String str) {
        return str + " full display";
    }

    /* JADX INFO: renamed from: S0 */
    public final String m16465S0(String str) {
        return str + " initial display";
    }

    /* JADX INFO: renamed from: T0 */
    public final boolean m16466T0(SentryAndroidOptions sentryAndroidOptions) {
        return sentryAndroidOptions.isTracingEnabled() && sentryAndroidOptions.isEnableAutoActivityLifecycleTracing();
    }

    /* JADX INFO: renamed from: U0 */
    public final boolean m16467U0(Activity activity) {
        return this.f14389w.containsKey(activity);
    }

    /* JADX INFO: renamed from: V0 */
    public final /* synthetic */ void m16468V0(IScope iScope, ITransaction iTransaction, ITransaction iTransaction2) {
        if (iTransaction2 == null) {
            iScope.mo16229x(iTransaction);
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.f14377k;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", iTransaction.getName());
        }
    }

    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void m16475d1(final IScope iScope, final ITransaction iTransaction) {
        iScope.mo16228w(new Scope2.c() { // from class: io.sentry.android.core.r
            @Override // io.sentry.Scope2.c
            /* JADX INFO: renamed from: a */
            public final void mo15895a(ITransaction iTransaction2) {
                this.f14825a.m16468V0(iScope, iTransaction, iTransaction2);
            }
        });
    }

    /* JADX INFO: renamed from: b1 */
    public final /* synthetic */ void m16473b1(WeakReference weakReference, String str, ITransaction iTransaction) {
        Activity activity = (Activity) weakReference.get();
        if (activity != null) {
            this.f14390x.m16737n(activity, iTransaction.mo15947n());
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.f14377k;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo15857c(SentryLevel.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", str);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14374e.unregisterActivityLifecycleCallbacks(this);
        SentryAndroidOptions sentryAndroidOptions = this.f14377k;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "ActivityLifecycleIntegration removed.", new Object[0]);
        }
        this.f14390x.m16739p();
    }

    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m16472a1(ISpan iSpan, ISpan iSpan2) {
        AppStartMetrics appStartMetricsM16883n = AppStartMetrics.m16883n();
        TimeSpan timeSpanM16889h = appStartMetricsM16883n.m16889h();
        TimeSpan timeSpanM16895o = appStartMetricsM16883n.m16895o();
        if (timeSpanM16889h.m16915q() && timeSpanM16889h.m16914p()) {
            timeSpanM16889h.m16921w();
        }
        if (timeSpanM16895o.m16915q() && timeSpanM16895o.m16914p()) {
            timeSpanM16895o.m16921w();
        }
        m16484s0();
        SentryAndroidOptions sentryAndroidOptions = this.f14377k;
        if (sentryAndroidOptions == null || iSpan2 == null) {
            m16456A0(iSpan2);
            return;
        }
        SentryDate sentryDateNow = sentryAndroidOptions.getDateProvider().now();
        long millis = TimeUnit.NANOSECONDS.toMillis(sentryDateNow.mo17650e(iSpan2.mo15957x()));
        Long lValueOf = Long.valueOf(millis);
        MeasurementUnit.a aVar = MeasurementUnit.a.MILLISECOND;
        iSpan2.mo15944k("time_to_initial_display", lValueOf, aVar);
        if (iSpan != null && iSpan.mo15930d()) {
            iSpan.mo15934f(sentryDateNow);
            iSpan2.mo15944k("time_to_full_display", Long.valueOf(millis), aVar);
        }
        m16457D0(iSpan2, sentryDateNow);
    }

    /* JADX INFO: renamed from: f1 */
    public final void m16477f1(Bundle bundle) {
        SentryAndroidOptions sentryAndroidOptions;
        if (this.f14376j != null && this.f14386t.mo17505j() == 0) {
            this.f14386t = this.f14376j.mo16036v().getDateProvider().now();
        } else if (this.f14386t.mo17505j() == 0) {
            this.f14386t = AndroidDateUtils.m16924a();
        }
        if (this.f14381o || (sentryAndroidOptions = this.f14377k) == null || sentryAndroidOptions.isEnablePerformanceV2()) {
            return;
        }
        AppStartMetrics.m16883n().m16901u(bundle == null ? AppStartMetrics.a.COLD : AppStartMetrics.a.WARM);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m16478g0() {
        Future<?> future = this.f14388v;
        if (future != null) {
            future.cancel(false);
            this.f14388v = null;
        }
    }

    /* JADX INFO: renamed from: g1 */
    public final void m16479g1(ISpan iSpan) {
        if (iSpan != null) {
            iSpan.mo15950q().m16088m("auto.ui.activity");
        }
    }

    /* JADX INFO: renamed from: h1 */
    public final void m16480h1(Activity activity) {
        SentryDate sentryDateM16909k;
        Boolean boolValueOf;
        SentryDate sentryDate;
        final WeakReference weakReference = new WeakReference(activity);
        if (this.f14376j == null || m16467U0(activity)) {
            return;
        }
        if (!this.f14378l) {
            this.f14389w.put(activity, NoOpTransaction.m16006y());
            TracingUtils.m18611h(this.f14376j);
            return;
        }
        m16481i1();
        final String strM16447N0 = m16447N0(activity);
        TimeSpan timeSpanM16890i = AppStartMetrics.m16883n().m16890i(this.f14377k);
        TracesSamplingDecision tracesSamplingDecision = null;
        if (ContextUtils2.m16657n() && timeSpanM16890i.m16915q()) {
            sentryDateM16909k = timeSpanM16890i.m16909k();
            boolValueOf = Boolean.valueOf(AppStartMetrics.m16883n().m16891j() == AppStartMetrics.a.COLD);
        } else {
            sentryDateM16909k = null;
            boolValueOf = null;
        }
        TransactionOptions transactionOptions = new TransactionOptions();
        transactionOptions.m16437n(Long.valueOf(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS));
        if (this.f14377k.isEnableActivityLifecycleTracingAutoFinish()) {
            transactionOptions.m16438o(this.f14377k.getIdleTimeout());
            transactionOptions.m16144d(true);
        }
        transactionOptions.m16441r(true);
        transactionOptions.m16440q(new TransactionFinishedCallback() { // from class: io.sentry.android.core.o
            @Override // io.sentry.TransactionFinishedCallback
            /* JADX INFO: renamed from: a */
            public final void mo16393a(ITransaction iTransaction) {
                this.f14785a.m16473b1(weakReference, strM16447N0, iTransaction);
            }
        });
        if (this.f14381o || sentryDateM16909k == null || boolValueOf == null) {
            sentryDate = this.f14386t;
        } else {
            TracesSamplingDecision tracesSamplingDecisionM16888g = AppStartMetrics.m16883n().m16888g();
            AppStartMetrics.m16883n().m16900t(null);
            tracesSamplingDecision = tracesSamplingDecisionM16888g;
            sentryDate = sentryDateM16909k;
        }
        transactionOptions.m16439p(sentryDate);
        transactionOptions.m16436m(tracesSamplingDecision != null);
        final ITransaction iTransactionMo16032q = this.f14376j.mo16032q(new TransactionContext(strM16447N0, TransactionNameSource.COMPONENT, "ui.load", tracesSamplingDecision), transactionOptions);
        m16479g1(iTransactionMo16032q);
        if (!this.f14381o && sentryDateM16909k != null && boolValueOf != null) {
            ISpan iSpanMo15940i = iTransactionMo16032q.mo15940i(m16462P0(boolValueOf.booleanValue()), m16461O0(boolValueOf.booleanValue()), sentryDateM16909k, Instrumenter.SENTRY);
            this.f14383q = iSpanMo15940i;
            m16479g1(iSpanMo15940i);
            m16484s0();
        }
        String strM16465S0 = m16465S0(strM16447N0);
        Instrumenter instrumenter = Instrumenter.SENTRY;
        final ISpan iSpanMo15940i2 = iTransactionMo16032q.mo15940i("ui.load.initial_display", strM16465S0, sentryDate, instrumenter);
        this.f14384r.put(activity, iSpanMo15940i2);
        m16479g1(iSpanMo15940i2);
        if (this.f14379m && this.f14382p != null && this.f14377k != null) {
            final ISpan iSpanMo15940i3 = iTransactionMo16032q.mo15940i("ui.load.full_display", m16464R0(strM16447N0), sentryDate, instrumenter);
            m16479g1(iSpanMo15940i3);
            try {
                this.f14385s.put(activity, iSpanMo15940i3);
                this.f14388v = this.f14377k.getExecutorService().mo15978b(new Runnable() { // from class: io.sentry.android.core.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14791e.m16474c1(iSpanMo15940i3, iSpanMo15940i2);
                    }
                }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            } catch (RejectedExecutionException e9) {
                this.f14377k.getLogger().mo15856b(SentryLevel.ERROR, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?", e9);
            }
        }
        this.f14376j.mo16033s(new ScopeCallback() { // from class: io.sentry.android.core.q
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo15867a(IScope iScope) {
                this.f14823a.m16475d1(iTransactionMo16032q, iScope);
            }
        });
        this.f14389w.put(activity, iTransactionMo16032q);
    }

    /* JADX INFO: renamed from: i1 */
    public final void m16481i1() {
        for (Map.Entry<Activity, ITransaction> entry : this.f14389w.entrySet()) {
            m16460M0(entry.getValue(), this.f14384r.get(entry.getKey()), this.f14385s.get(entry.getKey()));
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final void m16482j1(Activity activity, boolean z9) {
        if (this.f14378l && z9) {
            m16460M0(this.f14389w.get(activity), null, null);
        }
    }

    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public void m16470X0(final IScope iScope, final ITransaction iTransaction) {
        iScope.mo16228w(new Scope2.c() { // from class: io.sentry.android.core.n
            @Override // io.sentry.Scope2.c
            /* JADX INFO: renamed from: a */
            public final void mo15895a(ITransaction iTransaction2) {
                ActivityLifecycleIntegration.m16450W0(iTransaction, iScope, iTransaction2);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        FullyDisplayedReporter fullyDisplayedReporter;
        SentryAndroidOptions sentryAndroidOptions;
        try {
            m16477f1(bundle);
            if (this.f14376j != null && (sentryAndroidOptions = this.f14377k) != null && sentryAndroidOptions.isEnableScreenTracking()) {
                final String strM16816a = ClassUtil2.m16816a(activity);
                this.f14376j.mo16033s(new ScopeCallback() { // from class: io.sentry.android.core.i
                    @Override // io.sentry.ScopeCallback
                    /* JADX INFO: renamed from: a */
                    public final void mo15867a(IScope iScope) {
                        iScope.mo16222q(strM16816a);
                    }
                });
            }
            m16480h1(activity);
            final ISpan iSpan = this.f14385s.get(activity);
            this.f14381o = true;
            if (this.f14378l && iSpan != null && (fullyDisplayedReporter = this.f14382p) != null) {
                fullyDisplayedReporter.m15861b(new FullyDisplayedReporter.a() { // from class: io.sentry.android.core.j
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityDestroyed(Activity activity) {
        try {
            if (this.f14378l) {
                m16459L0(this.f14383q, SpanStatus.CANCELLED);
                ISpan iSpan = this.f14384r.get(activity);
                ISpan iSpan2 = this.f14385s.get(activity);
                m16459L0(iSpan, SpanStatus.DEADLINE_EXCEEDED);
                m16474c1(iSpan2, iSpan);
                m16478g0();
                m16482j1(activity, true);
                this.f14383q = null;
                this.f14384r.remove(activity);
                this.f14385s.remove(activity);
            }
            this.f14389w.remove(activity);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityPaused(Activity activity) {
        try {
            if (!this.f14380n) {
                this.f14381o = true;
                IHub iHub = this.f14376j;
                if (iHub == null) {
                    this.f14386t = AndroidDateUtils.m16924a();
                } else {
                    this.f14386t = iHub.mo16036v().getDateProvider().now();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(@NonNull Activity activity) {
        if (this.f14380n) {
            this.f14381o = true;
            IHub iHub = this.f14376j;
            if (iHub == null) {
                this.f14386t = AndroidDateUtils.m16924a();
            } else {
                this.f14386t = iHub.mo16036v().getDateProvider().now();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        try {
            if (this.f14378l) {
                final ISpan iSpan = this.f14384r.get(activity);
                final ISpan iSpan2 = this.f14385s.get(activity);
                View viewFindViewById = activity.findViewById(R.id.content);
                if (viewFindViewById != null) {
                    FirstDrawDoneListener.m16828g(viewFindViewById, new Runnable() { // from class: io.sentry.android.core.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f14770e.m16471Z0(iSpan2, iSpan);
                        }
                    }, this.f14375i);
                } else {
                    this.f14387u.post(new Runnable() { // from class: io.sentry.android.core.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f14774e.m16472a1(iSpan2, iSpan);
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
        if (this.f14378l) {
            this.f14390x.m16728e(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: renamed from: s0 */
    public final void m16484s0() {
        SentryDate sentryDateM16906g = AppStartMetrics.m16883n().m16890i(this.f14377k).m16906g();
        if (!this.f14378l || sentryDateM16906g == null) {
            return;
        }
        m16457D0(this.f14383q, sentryDateM16906g);
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        this.f14377k = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f14376j = (IHub) Objects.m18574c(iHub, "Hub is required");
        this.f14378l = m16466T0(this.f14377k);
        this.f14382p = this.f14377k.getFullyDisplayedReporter();
        this.f14379m = this.f14377k.isEnableTimeToFullDisplayTracing();
        this.f14374e.registerActivityLifecycleCallbacks(this);
        this.f14377k.getLogger().mo15857c(SentryLevel.DEBUG, "ActivityLifecycleIntegration installed.", new Object[0]);
        IntegrationUtils.m18558a("ActivityLifecycle");
    }

    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public final void m16474c1(ISpan iSpan, ISpan iSpan2) {
        if (iSpan == null || iSpan.mo15930d()) {
            return;
        }
        iSpan.mo15946m(m16463Q0(iSpan));
        SentryDate sentryDateMo15952s = iSpan2 != null ? iSpan2.mo15952s() : null;
        if (sentryDateMo15952s == null) {
            sentryDateMo15952s = iSpan.mo15957x();
        }
        m16458H0(iSpan, sentryDateMo15952s, SpanStatus.DEADLINE_EXCEEDED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(@NonNull Activity activity) {
    }
}
