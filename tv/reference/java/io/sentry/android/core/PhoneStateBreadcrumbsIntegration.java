package io.sentry.android.core;

import android.content.Context;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import io.sentry.Breadcrumb;
import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.Permissions;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class PhoneStateBreadcrumbsIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public final Context f14532e;

    /* JADX INFO: renamed from: i */
    public SentryAndroidOptions f14533i;

    /* JADX INFO: renamed from: j */
    public C5763a f14534j;

    /* JADX INFO: renamed from: k */
    public TelephonyManager f14535k;

    /* JADX INFO: renamed from: l */
    public boolean f14536l = false;

    /* JADX INFO: renamed from: m */
    public final Object f14537m = new Object();

    /* JADX INFO: renamed from: io.sentry.android.core.PhoneStateBreadcrumbsIntegration$a */
    public static final class C5763a extends PhoneStateListener {

        /* JADX INFO: renamed from: a */
        public final IHub f14538a;

        public C5763a(IHub iHub) {
            this.f14538a = iHub;
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i9, String str) {
            if (i9 == 1) {
                Breadcrumb breadcrumb = new Breadcrumb();
                breadcrumb.m17525q("system");
                breadcrumb.m17521m("device.event");
                breadcrumb.m17522n("action", "CALL_STATE_RINGING");
                breadcrumb.m17524p("Device ringing");
                breadcrumb.m17523o(SentryLevel.INFO);
                this.f14538a.mo16028l(breadcrumb);
            }
        }
    }

    public PhoneStateBreadcrumbsIntegration(Context context) {
        this.f14532e = (Context) Objects.m18574c(ContextUtils2.m16644a(context), "Context is required");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m16605i(IHub iHub, SentryOptions sentryOptions) {
        synchronized (this.f14537m) {
            try {
                if (!this.f14536l) {
                    m16606m(iHub, sentryOptions);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C5763a c5763a;
        synchronized (this.f14537m) {
            this.f14536l = true;
        }
        TelephonyManager telephonyManager = this.f14535k;
        if (telephonyManager == null || (c5763a = this.f14534j) == null) {
            return;
        }
        telephonyManager.listen(c5763a, 0);
        this.f14534j = null;
        SentryAndroidOptions sentryAndroidOptions = this.f14533i;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "PhoneStateBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m16606m(IHub iHub, SentryOptions sentryOptions) {
        TelephonyManager telephonyManager = (TelephonyManager) this.f14532e.getSystemService("phone");
        this.f14535k = telephonyManager;
        if (telephonyManager == null) {
            sentryOptions.getLogger().mo15857c(SentryLevel.INFO, "TelephonyManager is not available", new Object[0]);
            return;
        }
        try {
            C5763a c5763a = new C5763a(iHub);
            this.f14534j = c5763a;
            this.f14535k.listen(c5763a, 32);
            sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "PhoneStateBreadcrumbsIntegration installed.", new Object[0]);
            IntegrationUtils.m18558a("PhoneStateBreadcrumbs");
        } catch (Throwable th) {
            sentryOptions.getLogger().mo15855a(SentryLevel.INFO, th, "TelephonyManager is not available or ready to use.", new Object[0]);
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(final IHub iHub, final SentryOptions sentryOptions) {
        Objects.m18574c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f14533i = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "enableSystemEventBreadcrumbs enabled: %s", Boolean.valueOf(this.f14533i.isEnableSystemEventBreadcrumbs()));
        if (this.f14533i.isEnableSystemEventBreadcrumbs() && Permissions.m16830a(this.f14532e, "android.permission.READ_PHONE_STATE")) {
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14788e.m16605i(iHub, sentryOptions);
                    }
                });
            } catch (Throwable th) {
                sentryOptions.getLogger().mo15856b(SentryLevel.DEBUG, "Failed to start PhoneStateBreadcrumbsIntegration on executor thread.", th);
            }
        }
    }
}
