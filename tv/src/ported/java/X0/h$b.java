package X0;

/** PersistentStatisticsMergeAssistant.kt */
public enum h$b {
    MergedTable("statistics_merged");

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String key;

    h$b(String key) {
        this.key = key;
    }

    public static u6.a getEntries() {
        return X0.h$b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
