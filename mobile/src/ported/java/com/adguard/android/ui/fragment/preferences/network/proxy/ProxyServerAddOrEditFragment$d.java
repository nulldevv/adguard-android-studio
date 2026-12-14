package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerAddOrEditFragment.kt */
public final class ProxyServerAddOrEditFragment$d implements java.io.Serializable {
    public final com.adguard.corelibs.network.OutboundProxyMode e;
    public final String i;
    public final int j;

    public ProxyServerAddOrEditFragment$d(com.adguard.corelibs.network.OutboundProxyMode mode, String host, int value) {
        kotlin.jvm.internal.p.g((Object) mode, "mode");
        kotlin.jvm.internal.p.g((Object) host, "host");
        this.e = mode;
        this.i = host;
        this.j = value;
    }

    public final String a() {
        return this.i;
    }

    public final com.adguard.corelibs.network.OutboundProxyMode b() {
        return this.e;
    }

    public final int c() {
        return this.j;
    }
}
