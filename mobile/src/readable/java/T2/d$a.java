package T2;

import com.adguard.corelibs.proxy.FilteringLogAction.Code;

/** FilterRuleActionSupporter.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class d$a {
    private d$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[Code.values().length];

        try {
            caseByOrdinal[Code.BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Code.UNBLOCK.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
