package r1;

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

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String key;

    b(String key) {
        this.key = key;
    }

    public static u6.a getEntries() {
        return r1.b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
