package c1;

import com.adguard.corelibs.network.Protocol;

/** IPv6RoutingOverTransparentProxySupporter.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$a {
    private e$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[Protocol.values().length];

        try {
            caseByOrdinal[Protocol.TCP.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = caseByOrdinal;
    }
}
