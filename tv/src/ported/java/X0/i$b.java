package X0;

/** SimplifiedConnectionsStatisticsAssistant.kt */
public enum i$b {
    ColumnTimeGroup("time_group"),
    ColumnTotalBytesSent("total_bytes_sent"),
    ColumnTotalBytesReceived("total_bytes_received"),
    ColumnTotalBytesSaved("total_bytes_saved"),
    ColumnTotalBlockedAds("total_blocked_ads"),
    ColumnTotalBlockedThreats("total_blocked_threats"),
    ColumnTotalBlockedTrackers("total_blocked_trackers"),
    ColumnTotalRequests("total_requests");

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String key;

    i$b(String key) {
        this.key = key;
    }

    public static u6.a getEntries() {
        return X0.i$b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
