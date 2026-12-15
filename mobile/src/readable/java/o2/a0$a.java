package o2;

import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.android.storage.RoutingMode;
import com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode;

/** LowLevelSettingsCatalog.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a0$a {
    private a0$a() {}

    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;
    public static final int[] e;

    static {
        int[] caseByOrdinal = new int[BlockingMode.values().length];

        try {
            caseByOrdinal[BlockingMode.REFUSED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[BlockingMode.NXDOMAIN.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[BlockingMode.UNSPECIFIED_ADDRESS.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[BlockingMode.ADDRESS.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[DnsFallbackUpstreamsType.values().length];

        try {
            caseByOrdinal[DnsFallbackUpstreamsType.Automatic.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[DnsFallbackUpstreamsType.None.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[DnsFallbackUpstreamsType.CustomDns.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        b = caseByOrdinal;
        caseByOrdinal = new int[DnsBootstrapUpstreamsType.values().length];

        try {
            caseByOrdinal[DnsBootstrapUpstreamsType.Automatic.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[DnsBootstrapUpstreamsType.CustomDns.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        c = caseByOrdinal;
        caseByOrdinal = new int[FilterSecureDnsType.values().length];

        try {
            caseByOrdinal[FilterSecureDnsType.FilterOnTheFly.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[FilterSecureDnsType.RedirectToDnsProxy.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        d = caseByOrdinal;
        caseByOrdinal = new int[RoutingMode.values().length];

        try {
            caseByOrdinal[RoutingMode.ManualProxy.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[RoutingMode.LocalVpn.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[RoutingMode.AutoProxy.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        e = caseByOrdinal;
    }
}
