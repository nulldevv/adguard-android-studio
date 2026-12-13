package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import io.sentry.Breadcrumb;
import io.sentry.DateUtils2;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryDateProvider;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.AndroidConnectionStatusProvider;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkBreadcrumbsIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public final Context f34358e;

    /* JADX INFO: renamed from: i */
    public final BuildInfoProvider f34359i;

    /* JADX INFO: renamed from: j */
    public final ILogger f34360j;

    /* JADX INFO: renamed from: k */
    public final Object f34361k = new Object();

    /* JADX INFO: renamed from: l */
    public volatile boolean f34362l;

    /* JADX INFO: renamed from: m */
    public SentryOptions f34363m;

    /* JADX INFO: renamed from: n */
    public volatile C8675c f34364n;

    /* JADX INFO: renamed from: io.sentry.android.core.NetworkBreadcrumbsIntegration$a */
    public class RunnableC8673a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ IHub f34365e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SentryOptions f34366i;

        public RunnableC8673a(IHub iHub, SentryOptions sentryOptions) {
            this.f34365e = iHub;
            this.f34366i = sentryOptions;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkBreadcrumbsIntegration.this.f34362l) {
                return;
            }
            synchronized (NetworkBreadcrumbsIntegration.this.f34361k) {
                try {
                    NetworkBreadcrumbsIntegration.this.f34364n = new C8675c(this.f34365e, NetworkBreadcrumbsIntegration.this.f34359i, this.f34366i.getDateProvider());
                    if (AndroidConnectionStatusProvider.m30988i(NetworkBreadcrumbsIntegration.this.f34358e, NetworkBreadcrumbsIntegration.this.f34360j, NetworkBreadcrumbsIntegration.this.f34359i, NetworkBreadcrumbsIntegration.this.f34364n)) {
                        NetworkBreadcrumbsIntegration.this.f34360j.mo30037c(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration installed.", new Object[0]);
                        IntegrationUtils.m32738a("NetworkBreadcrumbs");
                    } else {
                        NetworkBreadcrumbsIntegration.this.f34360j.mo30037c(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration not installed.", new Object[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.NetworkBreadcrumbsIntegration$b */
    public static class C8674b {

        /* JADX INFO: renamed from: a */
        public final int f34368a;

        /* JADX INFO: renamed from: b */
        public final int f34369b;

        /* JADX INFO: renamed from: c */
        public final int f34370c;

        /* JADX INFO: renamed from: d */
        public long f34371d;

        /* JADX INFO: renamed from: e */
        public final boolean f34372e;

        /* JADX INFO: renamed from: f */
        public final String f34373f;

        @RequiresApi(api = 21)
        @SuppressLint({"NewApi", "ObsoleteSdkInt"})
        public C8674b(NetworkCapabilities networkCapabilities, BuildInfoProvider buildInfoProvider, long j10) {
            Objects.m32754c(networkCapabilities, "NetworkCapabilities is required");
            Objects.m32754c(buildInfoProvider, "BuildInfoProvider is required");
            this.f34368a = networkCapabilities.getLinkDownstreamBandwidthKbps();
            this.f34369b = networkCapabilities.getLinkUpstreamBandwidthKbps();
            int signalStrength = buildInfoProvider.m30808d() >= 29 ? networkCapabilities.getSignalStrength() : 0;
            this.f34370c = signalStrength > -100 ? signalStrength : 0;
            this.f34372e = networkCapabilities.hasTransport(4);
            String strM30986g = AndroidConnectionStatusProvider.m30986g(networkCapabilities, buildInfoProvider);
            this.f34373f = strM30986g == null ? "" : strM30986g;
            this.f34371d = j10;
        }

        /* JADX INFO: renamed from: a */
        public boolean m30781a(C8674b c8674b) {
            int iAbs = Math.abs(this.f34370c - c8674b.f34370c);
            int iAbs2 = Math.abs(this.f34368a - c8674b.f34368a);
            int iAbs3 = Math.abs(this.f34369b - c8674b.f34369b);
            boolean z9 = DateUtils2.m31819k((double) Math.abs(this.f34371d - c8674b.f34371d)) < 5000.0d;
            return this.f34372e == c8674b.f34372e && this.f34373f.equals(c8674b.f34373f) && (z9 || iAbs <= 5) && (z9 || (((double) iAbs2) > Math.max(1000.0d, ((double) Math.abs(this.f34368a)) * 0.1d) ? 1 : (((double) iAbs2) == Math.max(1000.0d, ((double) Math.abs(this.f34368a)) * 0.1d) ? 0 : -1)) <= 0) && (z9 || (((double) iAbs3) > Math.max(1000.0d, ((double) Math.abs(this.f34369b)) * 0.1d) ? 1 : (((double) iAbs3) == Math.max(1000.0d, ((double) Math.abs(this.f34369b)) * 0.1d) ? 0 : -1)) <= 0);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.NetworkBreadcrumbsIntegration$c */
    @RequiresApi(api = 21)
    @SuppressLint({"ObsoleteSdkInt"})
    public static final class C8675c extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        public final IHub f34374a;

        /* JADX INFO: renamed from: b */
        public final BuildInfoProvider f34375b;

        /* JADX INFO: renamed from: c */
        public Network f34376c = null;

        /* JADX INFO: renamed from: d */
        public NetworkCapabilities f34377d = null;

        /* JADX INFO: renamed from: e */
        public long f34378e = 0;

        /* JADX INFO: renamed from: f */
        public final SentryDateProvider f34379f;

        public C8675c(IHub iHub, BuildInfoProvider buildInfoProvider, SentryDateProvider sentryDateProvider) {
            this.f34374a = (IHub) Objects.m32754c(iHub, "Hub is required");
            this.f34375b = (BuildInfoProvider) Objects.m32754c(buildInfoProvider, "BuildInfoProvider is required");
            this.f34379f = (SentryDateProvider) Objects.m32754c(sentryDateProvider, "SentryDateProvider is required");
        }

        /* JADX INFO: renamed from: a */
        public final Breadcrumb m30782a(String str) {
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.m31705q("system");
            breadcrumb.m31701m("network.event");
            breadcrumb.m31702n("action", str);
            breadcrumb.m31703o(SentryLevel.INFO);
            return breadcrumb;
        }

        /* JADX INFO: renamed from: b */
        public final C8674b m30783b(NetworkCapabilities networkCapabilities, NetworkCapabilities networkCapabilities2, long j10, long j11) {
            if (networkCapabilities == null) {
                return new C8674b(networkCapabilities2, this.f34375b, j11);
            }
            C8674b c8674b = new C8674b(networkCapabilities, this.f34375b, j10);
            C8674b c8674b2 = new C8674b(networkCapabilities2, this.f34375b, j11);
            if (c8674b.m30781a(c8674b2)) {
                return null;
            }
            return c8674b2;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            if (network.equals(this.f34376c)) {
                return;
            }
            this.f34374a.mo30208l(m30782a("NETWORK_AVAILABLE"));
            this.f34376c = network;
            this.f34377d = null;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            if (network.equals(this.f34376c)) {
                long jMo31685j = this.f34379f.now().mo31685j();
                C8674b c8674bM30783b = m30783b(this.f34377d, networkCapabilities, this.f34378e, jMo31685j);
                if (c8674bM30783b == null) {
                    return;
                }
                this.f34377d = networkCapabilities;
                this.f34378e = jMo31685j;
                Breadcrumb breadcrumbM30782a = m30782a("NETWORK_CAPABILITIES_CHANGED");
                breadcrumbM30782a.m31702n("download_bandwidth", Integer.valueOf(c8674bM30783b.f34368a));
                breadcrumbM30782a.m31702n("upload_bandwidth", Integer.valueOf(c8674bM30783b.f34369b));
                breadcrumbM30782a.m31702n("vpn_active", Boolean.valueOf(c8674bM30783b.f34372e));
                breadcrumbM30782a.m31702n("network_type", c8674bM30783b.f34373f);
                int i10 = c8674bM30783b.f34370c;
                if (i10 != 0) {
                    breadcrumbM30782a.m31702n("signal_strength", Integer.valueOf(i10));
                }
                Hint hint = new Hint();
                hint.m30058k("android:networkCapabilities", c8674bM30783b);
                this.f34374a.mo30204h(breadcrumbM30782a, hint);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            if (network.equals(this.f34376c)) {
                this.f34374a.mo30208l(m30782a("NETWORK_LOST"));
                this.f34376c = null;
                this.f34377d = null;
            }
        }
    }

    public NetworkBreadcrumbsIntegration(Context context, BuildInfoProvider buildInfoProvider, ILogger iLogger) {
        this.f34358e = (Context) Objects.m32754c(ContextUtils2.m30824a(context), "Context is required");
        this.f34359i = (BuildInfoProvider) Objects.m32754c(buildInfoProvider, "BuildInfoProvider is required");
        this.f34360j = (ILogger) Objects.m32754c(iLogger, "ILogger is required");
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m30780N() {
        synchronized (this.f34361k) {
            try {
                if (this.f34364n != null) {
                    AndroidConnectionStatusProvider.m30989j(this.f34358e, this.f34360j, this.f34359i, this.f34364n);
                    this.f34360j.mo30037c(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration removed.", new Object[0]);
                }
                this.f34364n = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34362l = true;
        try {
            ((SentryOptions) Objects.m32754c(this.f34363m, "Options is required")).getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.k0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34625e.m30780N();
                }
            });
        } catch (Throwable th) {
            this.f34360j.mo30036b(SentryLevel.ERROR, "Error submitting NetworkBreadcrumbsIntegration task.", th);
        }
    }

    @Override // io.sentry.Integration
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        Objects.m32754c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        ILogger iLogger = this.f34360j;
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        iLogger.mo30037c(sentryLevel, "NetworkBreadcrumbsIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
        this.f34363m = sentryOptions;
        if (sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()) {
            if (this.f34359i.m30808d() < 24) {
                this.f34360j.mo30037c(sentryLevel, "NetworkCallbacks need Android N+.", new Object[0]);
                return;
            }
            try {
                sentryOptions.getExecutorService().submit(new RunnableC8673a(iHub, sentryOptions));
            } catch (Throwable th) {
                this.f34360j.mo30036b(SentryLevel.ERROR, "Error submitting NetworkBreadcrumbsIntegration task.", th);
            }
        }
    }
}
