package d1;

/** AggregatedCompaniesStatisticsAssistant.kt */
public enum b$b {
    ColumnCompany("company"),
    ColumnBlockedAds("blockedAds"),
    ColumnBlockedTrackers("blockedTrackers"),
    ColumnTotalRequests("totalRequests");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String key;

    b$b(String key) {
        this.key = key;
    }

    public static m7.a getEntries() {
        return d1.b$b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
