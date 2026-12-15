package E;

import com.adguard.corelibs.proxy.RequestStatus;

/** FilteringLogEvents.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class h$i$a {
    private h$i$a() {}

    public static final int[] a;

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
    }
}
