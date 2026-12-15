package r;

import com.adguard.corelibs.network.Protocol;

/** ConnectionsManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$b {
    private c$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[Protocol.values().length];

        try {
            caseByOrdinal[Protocol.STUN_TURN.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Protocol.IQUIC.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Protocol.GQUIC.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Protocol.UDP.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[Protocol.TCP.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[Protocol.HTTP1.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[Protocol.HTTP2.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[Protocol.HTTP3.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[Protocol.TLS.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        a = caseByOrdinal;
    }
}
