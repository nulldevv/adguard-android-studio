package d1;

/** CompanyDomainsStatisticsAssistant.kt */
public enum d$b {
    ColumnDomain("domain"),
    ColumnCompany("company"),
    ColumnSumBlockedAds("sum_blocked_ads"),
    ColumnSumBlockedTrackers("sum_blocked_trackers"),
    ColumnSumTotalRequests("sum_total_requests");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String key;

    d$b(String key) {
        this.key = key;
    }

    public static m7.a getEntries() {
        return d1.d$b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
