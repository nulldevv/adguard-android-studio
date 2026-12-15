package Y2;

import com.adguard.filter.NativeFilterRule.RuleType;

/** FilterUtils.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class f$a {
    private f$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[RuleType.values().length];

        try {
            caseByOrdinal[RuleType.BASIC_BLOCKING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[RuleType.BASIC_EXCEPTIONS.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[RuleType.INVALID_RULE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[RuleType.CONTENT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[RuleType.CSS_INJECTION.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[RuleType.ELEMENT_HIDING.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[RuleType.SCRIPT.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        a = caseByOrdinal;
    }
}
