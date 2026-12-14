package H1;

/** GroupedStatisticsSortedBy_N86_4509e61d.kt */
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
        return H1.k.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
