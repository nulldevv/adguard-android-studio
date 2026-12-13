package p022C1;

import ch.qos.logback.core.joran.action.Action;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: C1.b, reason: use source file name */
/* JADX INFO: compiled from: StatisticsTable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m34209d2 = {"LC1/b;", "", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "TableName", "ColumnUid", "ColumnPackageName", "ColumnNetworkType", "ColumnBytesSent", "ColumnBytesReceived", "ColumnBytesSaved", "ColumnBlockedAds", "ColumnBlockedThreats", "ColumnBlockedTrackers", "ColumnTotalRequests", "ColumnAverageTime", "ColumnServerAddress", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum StatisticsTable {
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

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final String key;

    StatisticsTable(String str) {
        this.key = str;
    }

    public static EnumEntries<StatisticsTable> getEntries() {
        return $ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
