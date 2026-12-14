package Y0;

/** PeriodicStatisticsMergeJobId.kt */
public enum b implements O2.a {
    MergeStatistics("MergeStatistics"),
    Unknown("Unknown");

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String tag;

    b(String tag) {
        this.tag = tag;
    }

    public static u6.a getEntries() {
        return Y0.b.$ENTRIES;
    }

    public String getTag() {
        return this.tag;
    }
}
