package p199W0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W0.a, reason: use source file name */
/* JADX INFO: compiled from: StatisticsData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBc\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001bR\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010)R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010!\u001a\u0004\b&\u0010#\"\u0004\b+\u0010)R\"\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b*\u0010#\"\u0004\b,\u0010)R\"\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010!\u001a\u0004\b\u001c\u0010#\"\u0004\b-\u0010)R\"\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010!\u001a\u0004\b \u0010#\"\u0004\b.\u0010)R\"\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b$\u0010#\"\u0004\b/\u0010)R\"\u0010\u0012\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010!\u001a\u0004\b0\u0010#\"\u0004\b1\u0010)¨\u00062"}, m19802d2 = {"LW0/a;", "", "", "packageName", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "", "time", "serverAddress", "<init>", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JLjava/lang/String;)V", "averageTime", "bytesSent", "bytesReceived", "bytesSaved", "blockedAds", "blockedThreats", "blockedTrackers", "totalRequests", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JLjava/lang/String;JJJJJJJ)V", "a", "()LW0/a;", "Lm6/E;", "m", "()V", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "b", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "h", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "c", "J", "k", "()J", DateTokenConverter.CONVERTER_KEY, "j", "e", "g", "s", "(J)V", "f", "q", "r", "n", "o", "p", "l", "t", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StatisticsData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String packageName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final NetworkType networkType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long time;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String serverAddress;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long bytesSent;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long bytesReceived;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long bytesSaved;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long blockedAds;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public long blockedThreats;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public long blockedTrackers;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long totalRequests;

    public StatisticsData(String packageName, NetworkType networkType, long j9, String str) {
        Intrinsics.m19859f(packageName, "packageName");
        Intrinsics.m19859f(networkType, "networkType");
        this.packageName = packageName;
        this.networkType = networkType;
        this.time = j9;
        this.serverAddress = str;
    }

    /* JADX INFO: renamed from: a */
    public final StatisticsData m7231a() {
        return new StatisticsData(this.packageName, this.networkType, this.time, this.serverAddress, this.bytesSent, this.bytesReceived, this.bytesSaved, this.blockedAds, this.blockedThreats, this.blockedTrackers, this.totalRequests);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getBlockedAds() {
        return this.blockedAds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getBlockedThreats() {
        return this.blockedThreats;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getBlockedTrackers() {
        return this.blockedTrackers;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getBytesReceived() {
        return this.bytesReceived;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getBytesSaved() {
        return this.bytesSaved;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getBytesSent() {
        return this.bytesSent;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final NetworkType getNetworkType() {
        return this.networkType;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getServerAddress() {
        return this.serverAddress;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getTotalRequests() {
        return this.totalRequests;
    }

    /* JADX INFO: renamed from: m */
    public final void m7243m() {
        this.bytesSent = 0L;
        this.bytesReceived = 0L;
        this.bytesSaved = 0L;
        this.blockedAds = 0L;
        this.blockedThreats = 0L;
        this.blockedTrackers = 0L;
        this.totalRequests = 0L;
    }

    /* JADX INFO: renamed from: n */
    public final void m7244n(long j9) {
        this.blockedAds = j9;
    }

    /* JADX INFO: renamed from: o */
    public final void m7245o(long j9) {
        this.blockedThreats = j9;
    }

    /* JADX INFO: renamed from: p */
    public final void m7246p(long j9) {
        this.blockedTrackers = j9;
    }

    /* JADX INFO: renamed from: q */
    public final void m7247q(long j9) {
        this.bytesReceived = j9;
    }

    /* JADX INFO: renamed from: r */
    public final void m7248r(long j9) {
        this.bytesSaved = j9;
    }

    /* JADX INFO: renamed from: s */
    public final void m7249s(long j9) {
        this.bytesSent = j9;
    }

    /* JADX INFO: renamed from: t */
    public final void m7250t(long j9) {
        this.totalRequests = j9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatisticsData(String packageName, NetworkType networkType, long j9, String str, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this(packageName, networkType, j9, str);
        Intrinsics.m19859f(packageName, "packageName");
        Intrinsics.m19859f(networkType, "networkType");
        this.bytesSent = j10;
        this.bytesReceived = j11;
        this.bytesSaved = j12;
        this.blockedAds = j13;
        this.blockedThreats = j14;
        this.blockedTrackers = j15;
        this.totalRequests = j16;
    }
}
