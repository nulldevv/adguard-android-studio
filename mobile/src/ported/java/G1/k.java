package G1;

/** GroupedStatisticsSortedBy_N85_7efee084.kt */
public enum k {
    MostBlocked(1),
    MostTracked(2),
    MostRequested(3);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    k(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return G1.k.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
