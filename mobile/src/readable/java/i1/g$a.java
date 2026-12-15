package i1;

/** IPv6RoutingStrategy.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class g$a {
    private g$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[g.values().length];

        try {
            caseByOrdinal[g.DisableRouting.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[g.DoNothing.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[g.RouteUsingTransparentProxy.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[g.RouteUsingNatTable.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
