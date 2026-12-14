package d1;

/** AggregatedAppStatisticsAssistant.kt */
public enum a$b {
    ColumnPackageName("packageName"),
    ColumnNetworkType("networkType"),
    ColumnBlockedAds("blockedAds"),
    ColumnBlockedTrackers("blockedTrackers"),
    ColumnTotalRequests("totalRequests");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String key;

    a$b(String key) {
        this.key = key;
    }

    public static m7.a getEntries() {
        return d1.a$b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
