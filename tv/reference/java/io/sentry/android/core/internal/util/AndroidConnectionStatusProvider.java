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
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidConnectionStatusProvider implements IConnectionStatusProvider {

    /* JADX INFO: renamed from: a */
    public final Context f14709a;

    /* JADX INFO: renamed from: b */
    public final ILogger f14710b;

    /* JADX INFO: renamed from: c */
    public final BuildInfoProvider f14711c;

    /* JADX INFO: renamed from: d */
    public final Map<IConnectionStatusProvider.b, ConnectivityManager.NetworkCallback> f14712d = new HashMap();

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.a$a */
    /* JADX INFO: compiled from: AndroidConnectionStatusProvider.java */
    public class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ IConnectionStatusProvider.b f14713a;

        public a(IConnectionStatusProvider.b bVar) {
            this.f14713a = bVar;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            this.f14713a.mo16073m(AndroidConnectionStatusProvider.this.mo16070b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(@NonNull Network network, int i9) {
            this.f14713a.mo16073m(AndroidConnectionStatusProvider.this.mo16070b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            this.f14713a.mo16073m(AndroidConnectionStatusProvider.this.mo16070b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            this.f14713a.mo16073m(AndroidConnectionStatusProvider.this.mo16070b());
        }
    }

    public AndroidConnectionStatusProvider(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        this.f14709a = ContextUtils2.m16644a(context);
        this.f14710b = iLogger;
        this.f14711c = buildInfoProvider;
    }

    /* JADX INFO: renamed from: e */
    public static IConnectionStatusProvider.a m16804e(Context context, ConnectivityManager connectivityManager, ILogger iLogger) {
        if (!Permissions.m16830a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            iLogger.mo15857c(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return IConnectionStatusProvider.a.NO_PERMISSION;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected() ? IConnectionStatusProvider.a.CONNECTED : IConnectionStatusProvider.a.DISCONNECTED;
            }
            iLogger.mo15857c(SentryLevel.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
            return IConnectionStatusProvider.a.DISCONNECTED;
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.WARNING, "Could not retrieve Connection Status", th);
            return IConnectionStatusProvider.a.UNKNOWN;
        }
    }

    @SuppressLint({"ObsoleteSdkInt", "MissingPermission", "NewApi"})
    /* JADX INFO: renamed from: f */
    public static String m16805f(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        ConnectivityManager connectivityManagerM16807h = m16807h(context, iLogger);
        if (connectivityManagerM16807h == null) {
            return null;
        }
        boolean zHasTransport = false;
        if (!Permissions.m16830a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            iLogger.mo15857c(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return null;
        }
        try {
            boolean zHasTransport2 = true;
            if (buildInfoProvider.m16628d() >= 23) {
                Network activeNetwork = connectivityManagerM16807h.getActiveNetwork();
                if (activeNetwork == null) {
                    iLogger.mo15857c(SentryLevel.INFO, "Network is null and cannot check network status", new Object[0]);
                    return null;
                }
                NetworkCapabilities networkCapabilities = connectivityManagerM16807h.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    iLogger.mo15857c(SentryLevel.INFO, "NetworkCapabilities is null and cannot check network type", new Object[0]);
                    return null;
                }
                boolean zHasTransport3 = networkCapabilities.hasTransport(3);
                zHasTransport = networkCapabilities.hasTransport(1);
                zHasTransport2 = networkCapabilities.hasTransport(0);
                zHasTransport = zHasTransport3;
            } else {
                NetworkInfo activeNetworkInfo = connectivityManagerM16807h.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    iLogger.mo15857c(SentryLevel.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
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
            iLogger.mo15856b(SentryLevel.ERROR, "Failed to retrieve network info", th);
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: g */
    public static String m16806g(NetworkCapabilities networkCapabilities, BuildInfoProvider buildInfoProvider) {
        if (buildInfoProvider.m16628d() < 21) {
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
    public static ConnectivityManager m16807h(Context context, ILogger iLogger) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            iLogger.mo15857c(SentryLevel.INFO, "ConnectivityManager is null and cannot check network status", new Object[0]);
        }
        return connectivityManager;
    }

    @SuppressLint({"MissingPermission", "NewApi"})
    /* JADX INFO: renamed from: i */
    public static boolean m16808i(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider, ConnectivityManager.NetworkCallback networkCallback) {
        if (buildInfoProvider.m16628d() < 24) {
            iLogger.mo15857c(SentryLevel.DEBUG, "NetworkCallbacks need Android N+.", new Object[0]);
            return false;
        }
        ConnectivityManager connectivityManagerM16807h = m16807h(context, iLogger);
        if (connectivityManagerM16807h == null) {
            return false;
        }
        if (!Permissions.m16830a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            iLogger.mo15857c(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return false;
        }
        try {
            connectivityManagerM16807h.registerDefaultNetworkCallback(networkCallback);
            return true;
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.WARNING, "registerDefaultNetworkCallback failed", th);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: j */
    public static void m16809j(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider, ConnectivityManager.NetworkCallback networkCallback) {
        ConnectivityManager connectivityManagerM16807h;
        if (buildInfoProvider.m16628d() >= 21 && (connectivityManagerM16807h = m16807h(context, iLogger)) != null) {
            try {
                connectivityManagerM16807h.unregisterNetworkCallback(networkCallback);
            } catch (Throwable th) {
                iLogger.mo15856b(SentryLevel.WARNING, "unregisterNetworkCallback failed", th);
            }
        }
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: a */
    public String mo16069a() {
        return m16805f(this.f14709a, this.f14710b, this.f14711c);
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: b */
    public IConnectionStatusProvider.a mo16070b() {
        ConnectivityManager connectivityManagerM16807h = m16807h(this.f14709a, this.f14710b);
        return connectivityManagerM16807h == null ? IConnectionStatusProvider.a.UNKNOWN : m16804e(this.f14709a, connectivityManagerM16807h, this.f14710b);
    }

    @Override // io.sentry.IConnectionStatusProvider
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: c */
    public boolean mo16071c(IConnectionStatusProvider.b bVar) {
        if (this.f14711c.m16628d() < 21) {
            this.f14710b.mo15857c(SentryLevel.DEBUG, "addConnectionStatusObserver requires Android 5+.", new Object[0]);
            return false;
        }
        a aVar = new a(bVar);
        this.f14712d.put(bVar, aVar);
        return m16808i(this.f14709a, this.f14710b, this.f14711c, aVar);
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: d */
    public void mo16072d(IConnectionStatusProvider.b bVar) {
        ConnectivityManager.NetworkCallback networkCallbackRemove = this.f14712d.remove(bVar);
        if (networkCallbackRemove != null) {
            m16809j(this.f14709a, this.f14710b, this.f14711c, networkCallbackRemove);
        }
    }
}
