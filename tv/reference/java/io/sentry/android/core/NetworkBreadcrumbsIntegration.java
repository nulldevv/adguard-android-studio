package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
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

/* JADX INFO: loaded from: classes2.dex */
public final class NetworkBreadcrumbsIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public final Context f14506e;

    /* JADX INFO: renamed from: i */
    public final BuildInfoProvider f14507i;

    /* JADX INFO: renamed from: j */
    public final ILogger f14508j;

    /* JADX INFO: renamed from: k */
    public final Object f14509k = new Object();

    /* JADX INFO: renamed from: l */
    public volatile boolean f14510l;

    /* JADX INFO: renamed from: m */
    public SentryOptions f14511m;

    /* JADX INFO: renamed from: n */
    public volatile C5760c f14512n;

    /* JADX INFO: renamed from: io.sentry.android.core.NetworkBreadcrumbsIntegration$a */
    public class RunnableC5758a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ IHub f14513e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SentryOptions f14514i;

        public RunnableC5758a(IHub iHub, SentryOptions sentryOptions) {
            this.f14513e = iHub;
            this.f14514i = sentryOptions;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkBreadcrumbsIntegration.this.f14510l) {
                return;
            }
            synchronized (NetworkBreadcrumbsIntegration.this.f14509k) {
                try {
                    NetworkBreadcrumbsIntegration.this.f14512n = new C5760c(this.f14513e, NetworkBreadcrumbsIntegration.this.f14507i, this.f14514i.getDateProvider());
                    if (AndroidConnectionStatusProvider.m16808i(NetworkBreadcrumbsIntegration.this.f14506e, NetworkBreadcrumbsIntegration.this.f14508j, NetworkBreadcrumbsIntegration.this.f14507i, NetworkBreadcrumbsIntegration.this.f14512n)) {
                        NetworkBreadcrumbsIntegration.this.f14508j.mo15857c(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration installed.", new Object[0]);
                        IntegrationUtils.m18558a("NetworkBreadcrumbs");
                    } else {
                        NetworkBreadcrumbsIntegration.this.f14508j.mo15857c(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration not installed.", new Object[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.NetworkBreadcrumbsIntegration$b */
    public static class C5759b {

        /* JADX INFO: renamed from: a */
        public final int f14516a;

        /* JADX INFO: renamed from: b */
        public final int f14517b;

        /* JADX INFO: renamed from: c */
        public final int f14518c;

        /* JADX INFO: renamed from: d */
        public long f14519d;

        /* JADX INFO: renamed from: e */
        public final boolean f14520e;

        /* JADX INFO: renamed from: f */
        public final String f14521f;

        @RequiresApi(api = 21)
        @SuppressLint({"NewApi", "ObsoleteSdkInt"})
        public C5759b(NetworkCapabilities networkCapabilities, BuildInfoProvider buildInfoProvider, long j9) {
            Objects.m18574c(networkCapabilities, "NetworkCapabilities is required");
            Objects.m18574c(buildInfoProvider, "BuildInfoProvider is required");
            this.f14516a = networkCapabilities.getLinkDownstreamBandwidthKbps();
            this.f14517b = networkCapabilities.getLinkUpstreamBandwidthKbps();
            int signalStrength = buildInfoProvider.m16628d() >= 29 ? networkCapabilities.getSignalStrength() : 0;
            this.f14518c = signalStrength > -100 ? signalStrength : 0;
            this.f14520e = networkCapabilities.hasTransport(4);
            String strM16806g = AndroidConnectionStatusProvider.m16806g(networkCapabilities, buildInfoProvider);
            this.f14521f = strM16806g == null ? "" : strM16806g;
            this.f14519d = j9;
        }

        /* JADX INFO: renamed from: a */
        public boolean m16601a(C5759b c5759b) {
            int iAbs = Math.abs(this.f14518c - c5759b.f14518c);
            int iAbs2 = Math.abs(this.f14516a - c5759b.f14516a);
            int iAbs3 = Math.abs(this.f14517b - c5759b.f14517b);
            boolean z9 = DateUtils.m17639k((double) Math.abs(this.f14519d - c5759b.f14519d)) < 5000.0d;
            return this.f14520e == c5759b.f14520e && this.f14521f.equals(c5759b.f14521f) && (z9 || iAbs <= 5) && (z9 || (((double) iAbs2) > Math.max(1000.0d, ((double) Math.abs(this.f14516a)) * 0.1d) ? 1 : (((double) iAbs2) == Math.max(1000.0d, ((double) Math.abs(this.f14516a)) * 0.1d) ? 0 : -1)) <= 0) && (z9 || (((double) iAbs3) > Math.max(1000.0d, ((double) Math.abs(this.f14517b)) * 0.1d) ? 1 : (((double) iAbs3) == Math.max(1000.0d, ((double) Math.abs(this.f14517b)) * 0.1d) ? 0 : -1)) <= 0);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.NetworkBreadcrumbsIntegration$c */
    @RequiresApi(api = 21)
    @SuppressLint({"ObsoleteSdkInt"})
    public static final class C5760c extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        public final IHub f14522a;

        /* JADX INFO: renamed from: b */
        public final BuildInfoProvider f14523b;

        /* JADX INFO: renamed from: c */
        public Network f14524c = null;

        /* JADX INFO: renamed from: d */
        public NetworkCapabilities f14525d = null;

        /* JADX INFO: renamed from: e */
        public long f14526e = 0;

        /* JADX INFO: renamed from: f */
        public final SentryDateProvider f14527f;

        public C5760c(IHub iHub, BuildInfoProvider buildInfoProvider, SentryDateProvider sentryDateProvider) {
            this.f14522a = (IHub) Objects.m18574c(iHub, "Hub is required");
            this.f14523b = (BuildInfoProvider) Objects.m18574c(buildInfoProvider, "BuildInfoProvider is required");
            this.f14527f = (SentryDateProvider) Objects.m18574c(sentryDateProvider, "SentryDateProvider is required");
        }

        /* JADX INFO: renamed from: a */
        public final Breadcrumb m16602a(String str) {
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.m17525q("system");
            breadcrumb.m17521m("network.event");
            breadcrumb.m17522n("action", str);
            breadcrumb.m17523o(SentryLevel.INFO);
            return breadcrumb;
        }

        /* JADX INFO: renamed from: b */
        public final C5759b m16603b(NetworkCapabilities networkCapabilities, NetworkCapabilities networkCapabilities2, long j9, long j10) {
            if (networkCapabilities == null) {
                return new C5759b(networkCapabilities2, this.f14523b, j10);
            }
            C5759b c5759b = new C5759b(networkCapabilities, this.f14523b, j9);
            C5759b c5759b2 = new C5759b(networkCapabilities2, this.f14523b, j10);
            if (c5759b.m16601a(c5759b2)) {
                return null;
            }
            return c5759b2;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            if (network.equals(this.f14524c)) {
                return;
            }
            this.f14522a.mo16028l(m16602a("NETWORK_AVAILABLE"));
            this.f14524c = network;
            this.f14525d = null;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            if (network.equals(this.f14524c)) {
                long jMo17505j = this.f14527f.now().mo17505j();
                C5759b c5759bM16603b = m16603b(this.f14525d, networkCapabilities, this.f14526e, jMo17505j);
                if (c5759bM16603b == null) {
                    return;
                }
                this.f14525d = networkCapabilities;
                this.f14526e = jMo17505j;
                Breadcrumb breadcrumbM16602a = m16602a("NETWORK_CAPABILITIES_CHANGED");
                breadcrumbM16602a.m17522n("download_bandwidth", Integer.valueOf(c5759bM16603b.f14516a));
                breadcrumbM16602a.m17522n("upload_bandwidth", Integer.valueOf(c5759bM16603b.f14517b));
                breadcrumbM16602a.m17522n("vpn_active", Boolean.valueOf(c5759bM16603b.f14520e));
                breadcrumbM16602a.m17522n("network_type", c5759bM16603b.f14521f);
                int i9 = c5759bM16603b.f14518c;
                if (i9 != 0) {
                    breadcrumbM16602a.m17522n("signal_strength", Integer.valueOf(i9));
                }
                Hint hint = new Hint();
                hint.m15878k("android:networkCapabilities", c5759bM16603b);
                this.f14522a.mo16024h(breadcrumbM16602a, hint);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            if (network.equals(this.f14524c)) {
                this.f14522a.mo16028l(m16602a("NETWORK_LOST"));
                this.f14524c = null;
                this.f14525d = null;
            }
        }
    }

    public NetworkBreadcrumbsIntegration(Context context, BuildInfoProvider buildInfoProvider, ILogger iLogger) {
        this.f14506e = (Context) Objects.m18574c(ContextUtils2.m16644a(context), "Context is required");
        this.f14507i = (BuildInfoProvider) Objects.m18574c(buildInfoProvider, "BuildInfoProvider is required");
        this.f14508j = (ILogger) Objects.m18574c(iLogger, "ILogger is required");
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m16600N() {
        synchronized (this.f14509k) {
            try {
                if (this.f14512n != null) {
                    AndroidConnectionStatusProvider.m16809j(this.f14506e, this.f14508j, this.f14507i, this.f14512n);
                    this.f14508j.mo15857c(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration removed.", new Object[0]);
                }
                this.f14512n = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14510l = true;
        try {
            ((SentryOptions) Objects.m18574c(this.f14511m, "Options is required")).getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.k0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14773e.m16600N();
                }
            });
        } catch (Throwable th) {
            this.f14508j.mo15856b(SentryLevel.ERROR, "Error submitting NetworkBreadcrumbsIntegration task.", th);
        }
    }

    @Override // io.sentry.Integration
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        Objects.m18574c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        ILogger iLogger = this.f14508j;
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        iLogger.mo15857c(sentryLevel, "NetworkBreadcrumbsIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
        this.f14511m = sentryOptions;
        if (sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()) {
            if (this.f14507i.m16628d() < 24) {
                this.f14508j.mo15857c(sentryLevel, "NetworkCallbacks need Android N+.", new Object[0]);
                return;
            }
            try {
                sentryOptions.getExecutorService().submit(new RunnableC5758a(iHub, sentryOptions));
            } catch (Throwable th) {
                this.f14508j.mo15856b(SentryLevel.ERROR, "Error submitting NetworkBreadcrumbsIntegration task.", th);
            }
        }
    }
}
