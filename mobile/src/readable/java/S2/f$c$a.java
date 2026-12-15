package S2;

import com.adguard.corelibs.proxy.ProxyUtils.TestProxyStatus;

/** ProxyServerEditViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class f$c$a {
    private f$c$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[TestProxyStatus.values().length];

        try {
            caseByOrdinal[TestProxyStatus.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[TestProxyStatus.UDP_FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[TestProxyStatus.TCP_FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
