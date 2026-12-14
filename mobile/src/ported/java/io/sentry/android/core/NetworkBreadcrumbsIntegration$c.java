package io.sentry.android.core;

/** NetworkBreadcrumbsIntegration.java */
public final class NetworkBreadcrumbsIntegration$c extends android.net.ConnectivityManager.NetworkCallback {
    public final io.sentry.O a;
    public final io.sentry.android.core.T b;
    public android.net.Network c;
    public android.net.NetworkCapabilities d;
    public long e;
    public final io.sentry.A1 f;

    public NetworkBreadcrumbsIntegration$c(io.sentry.O item, io.sentry.android.core.T item2, io.sentry.A1 item3) {
        super();
        this.c = null;
        this.d = null;
        this.e = 0L;
        Object object = io.sentry.util.p.c((Object) item, "Hub is required");
        io.sentry.O item4 = (io.sentry.O) object;
        this.a = item4;
        Object object2 = io.sentry.util.p.c((Object) item2, "BuildInfoProvider is required");
        io.sentry.android.core.T item5 = (io.sentry.android.core.T) object2;
        this.b = item5;
        Object object3 = io.sentry.util.p.c((Object) item3, "SentryDateProvider is required");
        io.sentry.A1 item6 = (io.sentry.A1) object3;
        this.f = item6;
    }

    public final io.sentry.e a(String text) {
        io.sentry.e item = new io.sentry.e();
        item.q("system");
        item.m("network.event");
        item.n("action", (Object) text);
        io.sentry.h2 item2 = io.sentry.h2.INFO;
        item.o(item2);
        return item;
    }

    public final io.sentry.android.core.NetworkBreadcrumbsIntegration$b b(android.net.NetworkCapabilities networkCapabilities, android.net.NetworkCapabilities networkCapabilities2, long value, long value2) {
        if (networkCapabilities != null) {
            io.sentry.android.core.T item = this.b;
            io.sentry.android.core.NetworkBreadcrumbsIntegration$b item2 = new io.sentry.android.core.NetworkBreadcrumbsIntegration$b(networkCapabilities, item, value);
            io.sentry.android.core.T item3 = this.b;
            io.sentry.android.core.NetworkBreadcrumbsIntegration$b item4 = new io.sentry.android.core.NetworkBreadcrumbsIntegration$b(networkCapabilities2, item3, value2);
            boolean flag = item2.a(item4);
            if (!flag) {
                return item4;
            }
            return null;
        }
        io.sentry.android.core.T item5 = this.b;
        return new io.sentry.android.core.NetworkBreadcrumbsIntegration$b(networkCapabilities2, item5, value2);
    }

    public void onAvailable(android.net.Network network) {
        android.net.Network network2 = this.c;
        boolean flag = network.equals((Object) network2);
        if (!flag) {
            io.sentry.e item = this.a("NETWORK_AVAILABLE");
            io.sentry.O item2 = this.a;
            item2.l(item);
            this.c = network;
            this.d = null;
            return;
        }
    }

    public void onCapabilitiesChanged(android.net.Network network, android.net.NetworkCapabilities networkCapabilities) {
        android.net.Network network2 = this.c;
        boolean flag = network.equals((Object) network2);
        if (flag) {
            io.sentry.A1 item = this.f;
            io.sentry.z1 item2 = item.now();
            long value = item2.j();
            android.net.NetworkCapabilities networkCapabilities2 = this.d;
            long value2 = this.e;
            io.sentry.android.core.NetworkBreadcrumbsIntegration$b item3 = this.b(networkCapabilities2, networkCapabilities, value2, value);
            if (item3 != null) {
                this.d = networkCapabilities;
                this.e = value;
                io.sentry.e item4 = this.a("NETWORK_CAPABILITIES_CHANGED");
                int value3 = item3.a;
                Integer integer = Integer.valueOf(value3);
                item4.n("download_bandwidth", (Object) integer);
                int value4 = item3.b;
                Integer integer2 = Integer.valueOf(value4);
                item4.n("upload_bandwidth", (Object) integer2);
                boolean flag2 = item3.e;
                Boolean item5 = Boolean.valueOf(flag2);
                item4.n("vpn_active", (Object) item5);
                String text = item3.f;
                item4.n("network_type", (Object) text);
                int value5 = item3.c;
                if (value5 == 0) {
                    io.sentry.C item6 = new io.sentry.C();
                    item6.k("android:networkCapabilities", (Object) item3);
                    io.sentry.O item7 = this.a;
                    item7.h(item4, item6);
                    return;
                }
                Integer integer3 = Integer.valueOf(value5);
                item4.n("signal_strength", (Object) integer3);
                io.sentry.C item8 = new io.sentry.C();
                item8.k("android:networkCapabilities", (Object) item3);
                io.sentry.O item9 = this.a;
                item9.h(item4, item8);
                return;
            }
            return;
        }
    }

    public void onLost(android.net.Network network) {
        android.net.Network network2 = this.c;
        boolean flag = network.equals((Object) network2);
        if (flag) {
            io.sentry.e item = this.a("NETWORK_LOST");
            io.sentry.O item2 = this.a;
            item2.l(item);
            this.c = null;
            this.d = null;
            return;
        }
    }
}
