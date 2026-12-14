package L1;

/** GroupedStatisticsSortedBy_N93_3707ec4543.kt */
public enum s {
    MostBlocked(1),
    MostTracked(2),
    MostRequested(3);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    s(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.s.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
