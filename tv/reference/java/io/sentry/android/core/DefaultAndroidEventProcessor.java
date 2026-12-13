package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import io.sentry.DateUtils;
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
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultAndroidEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final Context f14592e;

    /* JADX INFO: renamed from: i */
    public final BuildInfoProvider f14593i;

    /* JADX INFO: renamed from: j */
    public final SentryAndroidOptions f14594j;

    /* JADX INFO: renamed from: k */
    public final Future<DeviceInfoUtil> f14595k;

    public DefaultAndroidEventProcessor(Context context, BuildInfoProvider buildInfoProvider, final SentryAndroidOptions sentryAndroidOptions) {
        this.f14592e = (Context) Objects.m18574c(ContextUtils2.m16644a(context), "The application context is required.");
        this.f14593i = (BuildInfoProvider) Objects.m18574c(buildInfoProvider, "The BuildInfoProvider is required.");
        this.f14594j = (SentryAndroidOptions) Objects.m18574c(sentryAndroidOptions, "The options object is required.");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f14595k = executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: io.sentry.android.core.Y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f14590e.m16674c(sentryAndroidOptions);
            }
        });
        executorServiceNewSingleThreadExecutor.shutdown();
    }

    /* JADX INFO: renamed from: b */
    public static void m16668b(SentryEvent sentryEvent) {
        SentryStackTrace sentryStackTraceM17998i;
        List<SentryStackFrame> listM18065d;
        List<SentryException> listM16416p0 = sentryEvent.m16416p0();
        if (listM16416p0 == null || listM16416p0.size() <= 1) {
            return;
        }
        SentryException sentryException = listM16416p0.get(listM16416p0.size() - 1);
        if (!"java.lang".equals(sentryException.m17997h()) || (sentryStackTraceM17998i = sentryException.m17998i()) == null || (listM18065d = sentryStackTraceM17998i.m18065d()) == null) {
            return;
        }
        Iterator<SentryStackFrame> it = listM18065d.iterator();
        while (it.hasNext()) {
            if ("com.android.internal.os.RuntimeInit$MethodAndArgsCaller".equals(it.next().m18052r())) {
                Collections.reverse(listM16416p0);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m16669d(SentryBaseEvent sentryBaseEvent) {
        String str;
        OperatingSystem operatingSystemM17802c = sentryBaseEvent.m18490C().m17802c();
        try {
            sentryBaseEvent.m18490C().m17809j(this.f14595k.get().m16693j());
        } catch (Throwable th) {
            this.f14594j.getLogger().mo15856b(SentryLevel.ERROR, "Failed to retrieve os system", th);
        }
        if (operatingSystemM17802c != null) {
            String strM17943g = operatingSystemM17802c.m17943g();
            if (strM17943g == null || strM17943g.isEmpty()) {
                str = "os_1";
            } else {
                str = "os_" + strM17943g.trim().toLowerCase(Locale.ROOT);
            }
            sentryBaseEvent.m18490C().put(str, operatingSystemM17802c);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m16670e(SentryBaseEvent sentryBaseEvent) {
        User userM18504Q = sentryBaseEvent.m18504Q();
        if (userM18504Q == null) {
            userM18504Q = new User();
            sentryBaseEvent.m18519f0(userM18504Q);
        }
        if (userM18504Q.m17742k() == null) {
            userM18504Q.m17745n(Installation.m16721a(this.f14592e));
        }
        if (userM18504Q.m17743l() == null) {
            userM18504Q.m17746o("{{auto}}");
        }
    }

    /* JADX INFO: renamed from: o */
    private void m16671o(SentryBaseEvent sentryBaseEvent) {
        try {
            ContextUtils2.a aVarM16695l = this.f14595k.get().m16695l();
            if (aVarM16695l != null) {
                for (Map.Entry<String, String> entry : aVarM16695l.m16662a().entrySet()) {
                    sentryBaseEvent.m18517d0(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th) {
            this.f14594j.getLogger().mo15856b(SentryLevel.ERROR, "Error getting side loaded info.", th);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m16672p(SentryEvent sentryEvent, Hint hint) {
        if (sentryEvent.m16420t0() != null) {
            boolean zM18545i = HintUtils.m18545i(hint);
            for (SentryThread sentryThread : sentryEvent.m16420t0()) {
                boolean zM16814d = AndroidMainThreadChecker.m16811b().m16814d(sentryThread);
                if (sentryThread.m18084o() == null) {
                    sentryThread.m18087r(Boolean.valueOf(zM16814d));
                }
                if (!zM18545i && sentryThread.m18085p() == null) {
                    sentryThread.m18091v(Boolean.valueOf(zM16814d));
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m16673q(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (HintUtils.m18557u(hint)) {
            return true;
        }
        this.f14594j.getLogger().mo15857c(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", sentryBaseEvent.m18494G());
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DeviceInfoUtil m16674c(SentryAndroidOptions sentryAndroidOptions) {
        return DeviceInfoUtil.m16684i(this.f14592e, sentryAndroidOptions);
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: f */
    public SentryReplayEvent mo16675f(SentryReplayEvent sentryReplayEvent, Hint hint) {
        boolean zM16673q = m16673q(sentryReplayEvent, hint);
        if (zM16673q) {
            m16676g(sentryReplayEvent, hint);
        }
        m16678j(sentryReplayEvent, false, zM16673q);
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: g */
    public final void m16676g(SentryBaseEvent sentryBaseEvent, Hint hint) {
        App appM17800a = sentryBaseEvent.m18490C().m17800a();
        if (appM17800a == null) {
            appM17800a = new App();
        }
        m16677h(appM17800a, hint);
        m16681n(sentryBaseEvent, appM17800a);
        sentryBaseEvent.m18490C().m17805f(appM17800a);
    }

    /* JADX INFO: renamed from: h */
    public final void m16677h(App app, Hint hint) {
        Boolean boolM16608b;
        app.m17787n(ContextUtils2.m16646c(this.f14592e, this.f14594j.getLogger()));
        TimeSpan timeSpanM16890i = AppStartMetrics.m16883n().m16890i(this.f14594j);
        if (timeSpanM16890i.m16915q()) {
            app.m17788o(DateUtils.m17642n(timeSpanM16890i.m16909k()));
        }
        if (HintUtils.m18545i(hint) || app.m17784k() != null || (boolM16608b = AppState.m16607a().m16608b()) == null) {
            return;
        }
        app.m17790q(Boolean.valueOf(!boolM16608b.booleanValue()));
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo16564i(SentryEvent sentryEvent, Hint hint) {
        boolean zM16673q = m16673q(sentryEvent, hint);
        if (zM16673q) {
            m16676g(sentryEvent, hint);
            m16672p(sentryEvent, hint);
        }
        m16678j(sentryEvent, true, zM16673q);
        m16668b(sentryEvent);
        return sentryEvent;
    }

    /* JADX INFO: renamed from: j */
    public final void m16678j(SentryBaseEvent sentryBaseEvent, boolean z9, boolean z10) {
        m16670e(sentryBaseEvent);
        m16679k(sentryBaseEvent, z9, z10);
        m16671o(sentryBaseEvent);
    }

    /* JADX INFO: renamed from: k */
    public final void m16679k(SentryBaseEvent sentryBaseEvent, boolean z9, boolean z10) {
        if (sentryBaseEvent.m18490C().m17801b() == null) {
            try {
                sentryBaseEvent.m18490C().m17807h(this.f14595k.get().m16686a(z9, z10));
            } catch (Throwable th) {
                this.f14594j.getLogger().mo15856b(SentryLevel.ERROR, "Failed to retrieve device info", th);
            }
            m16669d(sentryBaseEvent);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m16680l(SentryBaseEvent sentryBaseEvent, String str) {
        if (sentryBaseEvent.m18492E() == null) {
            sentryBaseEvent.m18507T(str);
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: m */
    public SentryTransaction mo16568m(SentryTransaction sentryTransaction, Hint hint) {
        boolean zM16673q = m16673q(sentryTransaction, hint);
        if (zM16673q) {
            m16676g(sentryTransaction, hint);
        }
        m16678j(sentryTransaction, false, zM16673q);
        return sentryTransaction;
    }

    /* JADX INFO: renamed from: n */
    public final void m16681n(SentryBaseEvent sentryBaseEvent, App app) {
        PackageInfo packageInfoM16653j = ContextUtils2.m16653j(this.f14592e, 4096, this.f14594j.getLogger(), this.f14593i);
        if (packageInfoM16653j != null) {
            m16680l(sentryBaseEvent, ContextUtils2.m16655l(packageInfoM16653j, this.f14593i));
            ContextUtils2.m16661r(packageInfoM16653j, this.f14593i, app);
        }
    }
}
