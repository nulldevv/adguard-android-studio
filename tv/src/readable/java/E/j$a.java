package E;

import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.RequestStatus;

/** FilteringLogEventMapping.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class j$a {
    private j$a() {}

    public static final int[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        int[] caseByOrdinal = new int[RequestStatus.values().length];

        try {
            caseByOrdinal[RequestStatus.BLOCKED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[RequestStatus.ALLOWED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[RequestStatus.MODIFIED_META.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[RequestStatus.MODIFIED_CONTENT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[RequestStatus.FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[RequestStatus.NONE.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[Protocol.values().length];

        try {
            caseByOrdinal[Protocol.HTTP1.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[Protocol.HTTP2.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[Protocol.HTTP3.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[Protocol.TLS.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[Protocol.TCP.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[Protocol.UDP.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[Protocol.GQUIC.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[Protocol.IQUIC.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            caseByOrdinal[Protocol.STUN_TURN.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        b = caseByOrdinal;
        caseByOrdinal = new int[o.values().length];

        try {
            caseByOrdinal[o.WebRequest.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError16) {
        }

        try {
            caseByOrdinal[o.TunnelRequest.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError17) {
        }

        try {
            caseByOrdinal[o.Connection.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError18) {
        }

        c = caseByOrdinal;
    }
}
