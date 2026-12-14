package e1;

/** PeriodicStatisticsMergeJobId.kt */
public enum b implements L3.a {
    MergeStatistics("MergeStatistics"),
    Unknown("Unknown");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String tag;

    b(String tag) {
        this.tag = tag;
    }

    public static m7.a getEntries() {
        return e1.b.$ENTRIES;
    }

    public String getTag() {
        return this.tag;
    }
}
