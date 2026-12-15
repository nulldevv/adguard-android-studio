package com.adguard.android.ui.fragment.preferences.network.proxy;

import com.adguard.corelibs.network.OutboundProxyMode;

/** ProxyServerFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class ProxyServerFragment$d {
    private ProxyServerFragment$d() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[OutboundProxyMode.values().length];

        try {
            caseByOrdinal[OutboundProxyMode.DIRECT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[OutboundProxyMode.HTTP_CONNECT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[OutboundProxyMode.HTTPS_CONNECT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[OutboundProxyMode.HTTPS_H2_CONNECT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[OutboundProxyMode.SOCKS4.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[OutboundProxyMode.SOCKS5.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        a = caseByOrdinal;
    }
}
