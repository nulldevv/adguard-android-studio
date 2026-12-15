package i1;

import com.adguard.corelibs.network.Protocol;

/** IPv4RoutingSupporter.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$a {
    private a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[Protocol.values().length];

        try {
            caseByOrdinal[Protocol.TCP.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Protocol.UDP.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
