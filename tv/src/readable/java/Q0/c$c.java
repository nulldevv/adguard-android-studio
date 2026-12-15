package Q0;

import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.proxy.ProxyServer.StartStatus;

/** ProxyServerWrapper.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$c {
    private c$c() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[StartStatus.values().length];

        try {
            caseByOrdinal[StartStatus.OK.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[StartStatus.INVALID_CA_CERT_OR_KEY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[StartStatus.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[RoutingMode.values().length];

        try {
            caseByOrdinal[RoutingMode.LocalVpn.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[RoutingMode.ManualProxy.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[RoutingMode.AutoProxy.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        b = caseByOrdinal;
    }
}
