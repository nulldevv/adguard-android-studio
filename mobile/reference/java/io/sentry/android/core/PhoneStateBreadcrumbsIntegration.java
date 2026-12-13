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

/* JADX INFO: loaded from: classes3.dex */
public final class PhoneStateBreadcrumbsIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public final Context f34384e;

    /* JADX INFO: renamed from: i */
    public SentryAndroidOptions f34385i;

    /* JADX INFO: renamed from: j */
    public C8678a f34386j;

    /* JADX INFO: renamed from: k */
    public TelephonyManager f34387k;

    /* JADX INFO: renamed from: l */
    public boolean f34388l = false;

    /* JADX INFO: renamed from: m */
    public final Object f34389m = new Object();

    /* JADX INFO: renamed from: io.sentry.android.core.PhoneStateBreadcrumbsIntegration$a */
    public static final class C8678a extends PhoneStateListener {

        /* JADX INFO: renamed from: a */
        public final IHub f34390a;

        public C8678a(IHub iHub) {
            this.f34390a = iHub;
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i10, String str) {
            if (i10 == 1) {
                Breadcrumb breadcrumb = new Breadcrumb();
                breadcrumb.m31705q("system");
                breadcrumb.m31701m("device.event");
                breadcrumb.m31702n("action", "CALL_STATE_RINGING");
                breadcrumb.m31704p("Device ringing");
                breadcrumb.m31703o(SentryLevel.INFO);
                this.f34390a.mo30208l(breadcrumb);
            }
        }
    }

    public PhoneStateBreadcrumbsIntegration(Context context) {
        this.f34384e = (Context) Objects.m32754c(ContextUtils2.m30824a(context), "Context is required");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m30785i(IHub iHub, SentryOptions sentryOptions) {
        synchronized (this.f34389m) {
            try {
                if (!this.f34388l) {
                    m30786n(iHub, sentryOptions);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C8678a c8678a;
        synchronized (this.f34389m) {
            this.f34388l = true;
        }
        TelephonyManager telephonyManager = this.f34387k;
        if (telephonyManager == null || (c8678a = this.f34386j) == null) {
            return;
        }
        telephonyManager.listen(c8678a, 0);
        this.f34386j = null;
        SentryAndroidOptions sentryAndroidOptions = this.f34385i;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "PhoneStateBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m30786n(IHub iHub, SentryOptions sentryOptions) {
        TelephonyManager telephonyManager = (TelephonyManager) this.f34384e.getSystemService("phone");
        this.f34387k = telephonyManager;
        if (telephonyManager == null) {
            sentryOptions.getLogger().mo30037c(SentryLevel.INFO, "TelephonyManager is not available", new Object[0]);
            return;
        }
        try {
            C8678a c8678a = new C8678a(iHub);
            this.f34386j = c8678a;
            this.f34387k.listen(c8678a, 32);
            sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "PhoneStateBreadcrumbsIntegration installed.", new Object[0]);
            IntegrationUtils.m32738a("PhoneStateBreadcrumbs");
        } catch (Throwable th) {
            sentryOptions.getLogger().mo30035a(SentryLevel.INFO, th, "TelephonyManager is not available or ready to use.", new Object[0]);
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(final IHub iHub, final SentryOptions sentryOptions) {
        Objects.m32754c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f34385i = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "enableSystemEventBreadcrumbs enabled: %s", Boolean.valueOf(this.f34385i.isEnableSystemEventBreadcrumbs()));
        if (this.f34385i.isEnableSystemEventBreadcrumbs() && Permissions.m31010a(this.f34384e, "android.permission.READ_PHONE_STATE")) {
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34640e.m30785i(iHub, sentryOptions);
                    }
                });
            } catch (Throwable th) {
                sentryOptions.getLogger().mo30036b(SentryLevel.DEBUG, "Failed to start PhoneStateBreadcrumbsIntegration on executor thread.", th);
            }
        }
    }
}
