package io.sentry.android.core.internal.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import io.sentry.IConnectionStatusProvider;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.BuildInfoProvider;
import io.sentry.android.core.ContextUtils2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.a, reason: use source file name */
/* JADX INFO: compiled from: AndroidConnectionStatusProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidConnectionStatusProvider implements IConnectionStatusProvider {

    /* JADX INFO: renamed from: a */
    public final Context f34561a;

    /* JADX INFO: renamed from: b */
    public final ILogger f34562b;

    /* JADX INFO: renamed from: c */
    public final BuildInfoProvider f34563c;

    /* JADX INFO: renamed from: d */
    public final Map<IConnectionStatusProvider.b, ConnectivityManager.NetworkCallback> f34564d = new HashMap();

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.a$a */
    /* JADX INFO: compiled from: AndroidConnectionStatusProvider.java */
    public class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ IConnectionStatusProvider.b f34565a;

        public a(IConnectionStatusProvider.b bVar) {
            this.f34565a = bVar;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            this.f34565a.mo30253n(AndroidConnectionStatusProvider.this.mo30250b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(@NonNull Network network, int i10) {
            this.f34565a.mo30253n(AndroidConnectionStatusProvider.this.mo30250b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            this.f34565a.mo30253n(AndroidConnectionStatusProvider.this.mo30250b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            this.f34565a.mo30253n(AndroidConnectionStatusProvider.this.mo30250b());
        }
    }

    public AndroidConnectionStatusProvider(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        this.f34561a = ContextUtils2.m30824a(context);
        this.f34562b = iLogger;
        this.f34563c = buildInfoProvider;
    }

    /* JADX INFO: renamed from: e */
    public static IConnectionStatusProvider.a m30984e(Context context, ConnectivityManager connectivityManager, ILogger iLogger) {
        if (!Permissions.m31010a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            iLogger.mo30037c(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return IConnectionStatusProvider.a.NO_PERMISSION;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected() ? IConnectionStatusProvider.a.CONNECTED : IConnectionStatusProvider.a.DISCONNECTED;
            }
            iLogger.mo30037c(SentryLevel.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
            return IConnectionStatusProvider.a.DISCONNECTED;
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.WARNING, "Could not retrieve Connection Status", th);
            return IConnectionStatusProvider.a.UNKNOWN;
        }
    }

    @SuppressLint({"ObsoleteSdkInt", "MissingPermission", "NewApi"})
    /* JADX INFO: renamed from: f */
    public static String m30985f(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        ConnectivityManager connectivityManagerM30987h = m30987h(context, iLogger);
        if (connectivityManagerM30987h == null) {
            return null;
        }
        boolean zHasTransport = false;
        if (!Permissions.m31010a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            iLogger.mo30037c(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return null;
        }
        try {
            boolean zHasTransport2 = true;
            if (buildInfoProvider.m30808d() >= 23) {
                Network activeNetwork = connectivityManagerM30987h.getActiveNetwork();
                if (activeNetwork == null) {
                    iLogger.mo30037c(SentryLevel.INFO, "Network is null and cannot check network status", new Object[0]);
                    return null;
                }
                NetworkCapabilities networkCapabilities = connectivityManagerM30987h.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    iLogger.mo30037c(SentryLevel.INFO, "NetworkCapabilities is null and cannot check network type", new Object[0]);
                    return null;
                }
                boolean zHasTransport3 = networkCapabilities.hasTransport(3);
                zHasTransport = networkCapabilities.hasTransport(1);
                zHasTransport2 = networkCapabilities.hasTransport(0);
                zHasTransport = zHasTransport3;
            } else {
                NetworkInfo activeNetworkInfo = connectivityManagerM30987h.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    iLogger.mo30037c(SentryLevel.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
                    return null;
                }
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    zHasTransport = false;
                } else if (type != 1) {
                    if (type == 9) {
                        zHasTransport = true;
                    }
                    zHasTransport2 = zHasTransport;
                } else {
                    zHasTransport = true;
                    zHasTransport2 = false;
                }
            }
            if (zHasTransport) {
                return "ethernet";
            }
            if (zHasTransport) {
                return "wifi";
            }
            if (zHasTransport2) {
                return "cellular";
            }
            return null;
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.ERROR, "Failed to retrieve network info", th);
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: g */
    public static String m30986g(NetworkCapabilities networkCapabilities, BuildInfoProvider buildInfoProvider) {
        if (buildInfoProvider.m30808d() < 21) {
            return null;
        }
        if (networkCapabilities.hasTransport(3)) {
            return "ethernet";
        }
        if (networkCapabilities.hasTransport(1)) {
            return "wifi";
        }
        if (networkCapabilities.hasTransport(0)) {
            return "cellular";
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static ConnectivityManager m30987h(Context context, ILogger iLogger) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            iLogger.mo30037c(SentryLevel.INFO, "ConnectivityManager is null and cannot check network status", new Object[0]);
        }
        return connectivityManager;
    }

    @SuppressLint({"MissingPermission", "NewApi"})
    /* JADX INFO: renamed from: i */
    public static boolean m30988i(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider, ConnectivityManager.NetworkCallback networkCallback) {
        if (buildInfoProvider.m30808d() < 24) {
            iLogger.mo30037c(SentryLevel.DEBUG, "NetworkCallbacks need Android N+.", new Object[0]);
            return false;
        }
        ConnectivityManager connectivityManagerM30987h = m30987h(context, iLogger);
        if (connectivityManagerM30987h == null) {
            return false;
        }
        if (!Permissions.m31010a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            iLogger.mo30037c(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return false;
        }
        try {
            connectivityManagerM30987h.registerDefaultNetworkCallback(networkCallback);
            return true;
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.WARNING, "registerDefaultNetworkCallback failed", th);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: j */
    public static void m30989j(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider, ConnectivityManager.NetworkCallback networkCallback) {
        ConnectivityManager connectivityManagerM30987h;
        if (buildInfoProvider.m30808d() >= 21 && (connectivityManagerM30987h = m30987h(context, iLogger)) != null) {
            try {
                connectivityManagerM30987h.unregisterNetworkCallback(networkCallback);
            } catch (Throwable th) {
                iLogger.mo30036b(SentryLevel.WARNING, "unregisterNetworkCallback failed", th);
            }
        }
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: a */
    public String mo30249a() {
        return m30985f(this.f34561a, this.f34562b, this.f34563c);
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: b */
    public IConnectionStatusProvider.a mo30250b() {
        ConnectivityManager connectivityManagerM30987h = m30987h(this.f34561a, this.f34562b);
        return connectivityManagerM30987h == null ? IConnectionStatusProvider.a.UNKNOWN : m30984e(this.f34561a, connectivityManagerM30987h, this.f34562b);
    }

    @Override // io.sentry.IConnectionStatusProvider
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: c */
    public boolean mo30251c(IConnectionStatusProvider.b bVar) {
        if (this.f34563c.m30808d() < 21) {
            this.f34562b.mo30037c(SentryLevel.DEBUG, "addConnectionStatusObserver requires Android 5+.", new Object[0]);
            return false;
        }
        a aVar = new a(bVar);
        this.f34564d.put(bVar, aVar);
        return m30988i(this.f34561a, this.f34562b, this.f34563c, aVar);
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: d */
    public void mo30252d(IConnectionStatusProvider.b bVar) {
        ConnectivityManager.NetworkCallback networkCallbackRemove = this.f34564d.remove(bVar);
        if (networkCallbackRemove != null) {
            m30989j(this.f34561a, this.f34562b, this.f34563c, networkCallbackRemove);
        }
    }
}
