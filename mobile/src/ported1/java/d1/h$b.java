package d1;

/** PersistentStatisticsMergeAssistant.kt */
public enum h$b {
    MergedTable("statistics_merged");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String key;

    h$b(String key) {
        this.key = key;
    }

    public static m7.a getEntries() {
        return d1.h$b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
