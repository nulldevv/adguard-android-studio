package d1;

/** SubdomainsByDomainStatisticsAssistant.kt */
public enum k$b {
    ColumnIsSubdomain("is_subdomain"),
    ColumnTotalBlockedAds("total_blocked_ads"),
    ColumnTotalBlockedTrackers("total_blocked_trackers"),
    ColumnTotalRequests("total_requests");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String key;

    k$b(String key) {
        this.key = key;
    }

    public static m7.a getEntries() {
        return d1.k$b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
