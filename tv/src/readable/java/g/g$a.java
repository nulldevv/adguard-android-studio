package g;

import com.adguard.corelibs.proxy.ProxyServer.StartStatus;

/** ProxyServerStartStatusExtensions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class g$a {
    private g$a() {}

    public static final int[] a;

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
    }
}
