package p411q1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q1.h, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistentStatisticsData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u001eBa\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011JE\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b.\u0010(\"\u0004\b/\u0010*R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010&\u001a\u0004\b!\u0010(\"\u0004\b0\u0010*R\"\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010&\u001a\u0004\b%\u0010(\"\u0004\b1\u0010*R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010&\u001a\u0004\b+\u0010(\"\u0004\b2\u0010*R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010&\u001a\u0004\b3\u0010(\"\u0004\b4\u0010*R\"\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010&\u001a\u0004\b\u001e\u0010(\"\u0004\b6\u0010*R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b5\u0010\u0016¨\u00067"}, m19802d2 = {"Lq1/h;", "", "", "packageName", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "", "bytesSent", "bytesReceived", "bytesSaved", "blockedAds", "blockedThreats", "blockedTrackers", "totalRequests", "averageTime", "serverAddress", "<init>", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJLjava/lang/String;)V", "Lm6/E;", "l", "(JJJJJJJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "b", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "h", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "c", "J", "g", "()J", "setBytesSent", "(J)V", DateTokenConverter.CONVERTER_KEY, "e", "setBytesReceived", "f", "setBytesSaved", "setBlockedAds", "setBlockedThreats", "setBlockedTrackers", "k", "setTotalRequests", "j", "setAverageTime", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class PersistentStatisticsData {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String packageName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final NetworkType networkType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public long bytesSent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public long bytesReceived;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public long bytesSaved;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public long blockedAds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public long blockedThreats;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public long blockedTrackers;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public long totalRequests;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public long averageTime;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String serverAddress;

    /* JADX INFO: renamed from: q1.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PersistentStatisticsData.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lq1/h$a;", "", "<init>", "()V", "", "packageName", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "", "averageTime", "serverAddress", "Lq1/h;", "a", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JLjava/lang/String;)Lq1/h;", "DEFAULT_UID", "J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final PersistentStatisticsData m23332a(String packageName, NetworkType networkType, long averageTime, String serverAddress) {
            Intrinsics.m19859f(packageName, "packageName");
            Intrinsics.m19859f(networkType, "networkType");
            return new PersistentStatisticsData(packageName, networkType, 0L, 0L, 0L, 0L, 0L, 0L, 0L, averageTime, serverAddress);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PersistentStatisticsData(String packageName, NetworkType networkType, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, String str) {
        Intrinsics.m19859f(packageName, "packageName");
        Intrinsics.m19859f(networkType, "networkType");
        this.packageName = packageName;
        this.networkType = networkType;
        this.bytesSent = j9;
        this.bytesReceived = j10;
        this.bytesSaved = j11;
        this.blockedAds = j12;
        this.blockedThreats = j13;
        this.blockedTrackers = j14;
        this.totalRequests = j15;
        this.averageTime = j16;
        this.serverAddress = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAverageTime() {
        return this.averageTime;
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistentStatisticsData)) {
            return false;
        }
        PersistentStatisticsData persistentStatisticsData = (PersistentStatisticsData) other;
        return Intrinsics.m19854a(this.packageName, persistentStatisticsData.packageName) && this.networkType == persistentStatisticsData.networkType && this.bytesSent == persistentStatisticsData.bytesSent && this.bytesReceived == persistentStatisticsData.bytesReceived && this.bytesSaved == persistentStatisticsData.bytesSaved && this.blockedAds == persistentStatisticsData.blockedAds && this.blockedThreats == persistentStatisticsData.blockedThreats && this.blockedTrackers == persistentStatisticsData.blockedTrackers && this.totalRequests == persistentStatisticsData.totalRequests && this.averageTime == persistentStatisticsData.averageTime && Intrinsics.m19854a(this.serverAddress, persistentStatisticsData.serverAddress);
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

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.packageName.hashCode() * 31) + this.networkType.hashCode()) * 31) + Long.hashCode(this.bytesSent)) * 31) + Long.hashCode(this.bytesReceived)) * 31) + Long.hashCode(this.bytesSaved)) * 31) + Long.hashCode(this.blockedAds)) * 31) + Long.hashCode(this.blockedThreats)) * 31) + Long.hashCode(this.blockedTrackers)) * 31) + Long.hashCode(this.totalRequests)) * 31) + Long.hashCode(this.averageTime)) * 31;
        String str = this.serverAddress;
        return iHashCode + (str == null ? 0 : str.hashCode());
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
    public final long getTotalRequests() {
        return this.totalRequests;
    }

    /* JADX INFO: renamed from: l */
    public final void m23331l(long bytesSent, long bytesReceived, long bytesSaved, long blockedAds, long blockedThreats, long blockedTrackers, long totalRequests) {
        this.bytesSent += bytesSent;
        this.bytesReceived += bytesReceived;
        this.bytesSaved += bytesSaved;
        this.blockedAds += blockedAds;
        this.blockedThreats += blockedThreats;
        this.blockedTrackers += blockedTrackers;
        this.totalRequests += totalRequests;
    }

    public String toString() {
        return "PersistentStatisticsData(packageName=" + this.packageName + ", networkType=" + this.networkType + ", bytesSent=" + this.bytesSent + ", bytesReceived=" + this.bytesReceived + ", bytesSaved=" + this.bytesSaved + ", blockedAds=" + this.blockedAds + ", blockedThreats=" + this.blockedThreats + ", blockedTrackers=" + this.blockedTrackers + ", totalRequests=" + this.totalRequests + ", averageTime=" + this.averageTime + ", serverAddress=" + this.serverAddress + ")";
    }
}
