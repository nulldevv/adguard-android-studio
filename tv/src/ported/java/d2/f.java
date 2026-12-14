package d2;

/** FilterUtils.kt */
public final class f {
    public static final d2.f a;

    static {
        d2.f item = new d2.f();
        a = item;
    }

    public f() {}

    public final boolean a(String rule) {
        kotlin.jvm.internal.p.f((Object) rule, "rule");
        com.adguard.filter.NativeFilterRule.RuleType ruleType = com.adguard.corelibs.proxy.RuleTypes.getRuleType(rule);
        if (ruleType != null) {
            int[] array = d2.f$a.a;
            int value = ((Enum) ruleType).ordinal();
            int value2 = array[value];
            switch (value2) {
                case 1:
                case 2:
                {
                    return false;
                }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                {
                    return true;
                }
            }
            return false;
        }
        switch (-1) {
            case 1:
            case 2:
            {
                return false;
            }
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            {
                return true;
            }
        }
        return false;
    }
}
