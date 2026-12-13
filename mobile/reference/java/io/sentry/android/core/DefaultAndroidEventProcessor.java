package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import io.sentry.DateUtils2;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryReplayEvent;
import io.sentry.android.core.internal.util.AndroidMainThreadChecker;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.protocol.App;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: io.sentry.android.core.Z, reason: use source file name */
/* JADX INFO: compiled from: DefaultAndroidEventProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultAndroidEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final Context f34444e;

    /* JADX INFO: renamed from: i */
    public final BuildInfoProvider f34445i;

    /* JADX INFO: renamed from: j */
    public final SentryAndroidOptions f34446j;

    /* JADX INFO: renamed from: k */
    public final Future<DeviceInfoUtil> f34447k;

    public DefaultAndroidEventProcessor(Context context, BuildInfoProvider buildInfoProvider, final SentryAndroidOptions sentryAndroidOptions) {
        this.f34444e = (Context) Objects.m32754c(ContextUtils2.m30824a(context), "The application context is required.");
        this.f34445i = (BuildInfoProvider) Objects.m32754c(buildInfoProvider, "The BuildInfoProvider is required.");
        this.f34446j = (SentryAndroidOptions) Objects.m32754c(sentryAndroidOptions, "The options object is required.");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f34447k = executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: io.sentry.android.core.Y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f34442e.m30854c(sentryAndroidOptions);
            }
        });
        executorServiceNewSingleThreadExecutor.shutdown();
    }

    /* JADX INFO: renamed from: b */
    public static void m30848b(SentryEvent sentryEvent) {
        SentryStackTrace sentryStackTraceM32178i;
        List<SentryStackFrame> listM32245d;
        List<SentryException> listM30596p0 = sentryEvent.m30596p0();
        if (listM30596p0 == null || listM30596p0.size() <= 1) {
            return;
        }
        SentryException sentryException = listM30596p0.get(listM30596p0.size() - 1);
        if (!"java.lang".equals(sentryException.m32177h()) || (sentryStackTraceM32178i = sentryException.m32178i()) == null || (listM32245d = sentryStackTraceM32178i.m32245d()) == null) {
            return;
        }
        Iterator<SentryStackFrame> it = listM32245d.iterator();
        while (it.hasNext()) {
            if ("com.android.internal.os.RuntimeInit$MethodAndArgsCaller".equals(it.next().m32232r())) {
                Collections.reverse(listM30596p0);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m30849d(SentryBaseEvent sentryBaseEvent) {
        String str;
        OperatingSystem operatingSystemM31982c = sentryBaseEvent.m32670C().m31982c();
        try {
            sentryBaseEvent.m32670C().m31989j(this.f34447k.get().m30873j());
        } catch (Throwable th) {
            this.f34446j.getLogger().mo30036b(SentryLevel.ERROR, "Failed to retrieve os system", th);
        }
        if (operatingSystemM31982c != null) {
            String strM32123g = operatingSystemM31982c.m32123g();
            if (strM32123g == null || strM32123g.isEmpty()) {
                str = "os_1";
            } else {
                str = "os_" + strM32123g.trim().toLowerCase(Locale.ROOT);
            }
            sentryBaseEvent.m32670C().put(str, operatingSystemM31982c);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m30850e(SentryBaseEvent sentryBaseEvent) {
        User userM32684Q = sentryBaseEvent.m32684Q();
        if (userM32684Q == null) {
            userM32684Q = new User();
            sentryBaseEvent.m32699f0(userM32684Q);
        }
        if (userM32684Q.m31922k() == null) {
            userM32684Q.m31925n(Installation.m30901a(this.f34444e));
        }
        if (userM32684Q.m31923l() == null) {
            userM32684Q.m31926o("{{auto}}");
        }
    }

    /* JADX INFO: renamed from: o */
    private void m30851o(SentryBaseEvent sentryBaseEvent) {
        try {
            ContextUtils2.a aVarM30875l = this.f34447k.get().m30875l();
            if (aVarM30875l != null) {
                for (Map.Entry<String, String> entry : aVarM30875l.m30842a().entrySet()) {
                    sentryBaseEvent.m32697d0(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th) {
            this.f34446j.getLogger().mo30036b(SentryLevel.ERROR, "Error getting side loaded info.", th);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m30852p(SentryEvent sentryEvent, Hint hint) {
        if (sentryEvent.m30600t0() != null) {
            boolean zM32725i = HintUtils.m32725i(hint);
            for (SentryThread sentryThread : sentryEvent.m30600t0()) {
                boolean zM30994d = AndroidMainThreadChecker.m30991b().m30994d(sentryThread);
                if (sentryThread.m32264o() == null) {
                    sentryThread.m32267r(Boolean.valueOf(zM30994d));
                }
                if (!zM32725i && sentryThread.m32265p() == null) {
                    sentryThread.m32271v(Boolean.valueOf(zM30994d));
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m30853q(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (HintUtils.m32737u(hint)) {
            return true;
        }
        this.f34446j.getLogger().mo30037c(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", sentryBaseEvent.m32674G());
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DeviceInfoUtil m30854c(SentryAndroidOptions sentryAndroidOptions) {
        return DeviceInfoUtil.m30864i(this.f34444e, sentryAndroidOptions);
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: f */
    public SentryReplayEvent mo30855f(SentryReplayEvent sentryReplayEvent, Hint hint) {
        boolean zM30853q = m30853q(sentryReplayEvent, hint);
        if (zM30853q) {
            m30856g(sentryReplayEvent, hint);
        }
        m30858j(sentryReplayEvent, false, zM30853q);
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: g */
    public final void m30856g(SentryBaseEvent sentryBaseEvent, Hint hint) {
        App appM31980a = sentryBaseEvent.m32670C().m31980a();
        if (appM31980a == null) {
            appM31980a = new App();
        }
        m30857h(appM31980a, hint);
        m30861m(sentryBaseEvent, appM31980a);
        sentryBaseEvent.m32670C().m31985f(appM31980a);
    }

    /* JADX INFO: renamed from: h */
    public final void m30857h(App app, Hint hint) {
        Boolean boolM30788b;
        app.m31967n(ContextUtils2.m30826c(this.f34444e, this.f34446j.getLogger()));
        TimeSpan timeSpanM31069i = AppStartMetrics.m31062n().m31069i(this.f34446j);
        if (timeSpanM31069i.m31094q()) {
            app.m31968o(DateUtils2.m31822n(timeSpanM31069i.m31088k()));
        }
        if (HintUtils.m32725i(hint) || app.m31964k() != null || (boolM30788b = AppState.m30787a().m30788b()) == null) {
            return;
        }
        app.m31970q(Boolean.valueOf(!boolM30788b.booleanValue()));
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo30744i(SentryEvent sentryEvent, Hint hint) {
        boolean zM30853q = m30853q(sentryEvent, hint);
        if (zM30853q) {
            m30856g(sentryEvent, hint);
            m30852p(sentryEvent, hint);
        }
        m30858j(sentryEvent, true, zM30853q);
        m30848b(sentryEvent);
        return sentryEvent;
    }

    /* JADX INFO: renamed from: j */
    public final void m30858j(SentryBaseEvent sentryBaseEvent, boolean z9, boolean z10) {
        m30850e(sentryBaseEvent);
        m30859k(sentryBaseEvent, z9, z10);
        m30851o(sentryBaseEvent);
    }

    /* JADX INFO: renamed from: k */
    public final void m30859k(SentryBaseEvent sentryBaseEvent, boolean z9, boolean z10) {
        if (sentryBaseEvent.m32670C().m31981b() == null) {
            try {
                sentryBaseEvent.m32670C().m31987h(this.f34447k.get().m30866a(z9, z10));
            } catch (Throwable th) {
                this.f34446j.getLogger().mo30036b(SentryLevel.ERROR, "Failed to retrieve device info", th);
            }
            m30849d(sentryBaseEvent);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m30860l(SentryBaseEvent sentryBaseEvent, String str) {
        if (sentryBaseEvent.m32672E() == null) {
            sentryBaseEvent.m32687T(str);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m30861m(SentryBaseEvent sentryBaseEvent, App app) {
        PackageInfo packageInfoM30833j = ContextUtils2.m30833j(this.f34444e, 4096, this.f34446j.getLogger(), this.f34445i);
        if (packageInfoM30833j != null) {
            m30860l(sentryBaseEvent, ContextUtils2.m30835l(packageInfoM30833j, this.f34445i));
            ContextUtils2.m30841r(packageInfoM30833j, this.f34445i, app);
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: n */
    public SentryTransaction mo30749n(SentryTransaction sentryTransaction, Hint hint) {
        boolean zM30853q = m30853q(sentryTransaction, hint);
        if (zM30853q) {
            m30856g(sentryTransaction, hint);
        }
        m30858j(sentryTransaction, false, zM30853q);
        return sentryTransaction;
    }
}
