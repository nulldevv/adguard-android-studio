package C1;

/** StatisticsTable.kt */
public enum b {
    TableName("statistics"),
    ColumnUid("uid"),
    ColumnPackageName("package_name"),
    ColumnNetworkType("network_type"),
    ColumnBytesSent("bytes_sent"),
    ColumnBytesReceived("bytes_received"),
    ColumnBytesSaved("bytes_saved"),
    ColumnBlockedAds("blocked_ads"),
    ColumnBlockedThreats("blocked_threats"),
    ColumnBlockedTrackers("blocked_trackers"),
    ColumnTotalRequests("total_requests"),
    ColumnAverageTime("average_time"),
    ColumnServerAddress("server_address");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String key;

    b(String key) {
        this.key = key;
    }

    public static m7.a getEntries() {
        return C1.b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
