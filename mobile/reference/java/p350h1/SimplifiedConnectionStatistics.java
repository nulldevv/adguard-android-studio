package p350h1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h1.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: SimplifiedConnectionStatistics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018Ju\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020#2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010&\u001a\u0004\b+\u0010(\"\u0004\b0\u0010*R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010&\u001a\u0004\b1\u0010(\"\u0004\b2\u0010*R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010&\u001a\u0004\b/\u0010(\"\u0004\b4\u0010*R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010&\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010&\u001a\u0004\b7\u0010(\"\u0004\b8\u0010*R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010&\u001a\u0004\b3\u0010(\"\u0004\b:\u0010*R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010&\u001a\u0004\b<\u0010(\"\u0004\b=\u0010*R\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010&\u001a\u0004\b>\u0010(\"\u0004\b?\u0010*R\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010&\u001a\u0004\b@\u0010(\"\u0004\bA\u0010*R\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010&\u001a\u0004\bB\u0010(\"\u0004\bC\u0010*R\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010&\u001a\u0004\b9\u0010(\"\u0004\bD\u0010*R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010&\u001a\u0004\b;\u0010(\"\u0004\bE\u0010*R\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010&\u001a\u0004\bF\u0010(\"\u0004\bG\u0010*¨\u0006H"}, m34209d2 = {"Lh1/a;", "", "", "time", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "blockedAds", "blockedTrackers", "blockedThreats", "bytesSaved", "bytesSent", "bytesReceived", "dnsDataUploaded", "dnsDataDownloaded", "dnsDataSaved", "dnsTotalRequests", "dnsBlockedRequests", "dnsBlockedTrackers", "totalRequests", "<init>", "(JLcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJJJJJJ)V", "other", "Le7/E;", "r", "(Lh1/a;)V", "q", "(JJJJJJJJJJJJJ)V", "a", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "J", "o", "()J", "s", "(J)V", "b", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "n", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "c", "setBlockedAds", DateTokenConverter.CONVERTER_KEY, "setBlockedTrackers", "e", "setBlockedThreats", "f", "setBytesSaved", "g", "setBytesSent", "h", "setBytesReceived", IntegerTokenConverter.CONVERTER_KEY, "l", "setDnsDataUploaded", "j", "setDnsDataDownloaded", "k", "setDnsDataSaved", "m", "setDnsTotalRequests", "setDnsBlockedRequests", "setDnsBlockedTrackers", "p", "setTotalRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class SimplifiedConnectionStatistics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public long time;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final NetworkType networkType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public long blockedAds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public long blockedTrackers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public long blockedThreats;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public long bytesSaved;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public long bytesSent;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public long bytesReceived;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public long dnsDataUploaded;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public long dnsDataDownloaded;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public long dnsDataSaved;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public long dnsTotalRequests;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public long dnsBlockedRequests;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public long dnsBlockedTrackers;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public long totalRequests;

    public SimplifiedConnectionStatistics(long j10, NetworkType networkType, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23) {
        Intrinsics3.m34267g(networkType, "networkType");
        this.time = j10;
        this.networkType = networkType;
        this.blockedAds = j11;
        this.blockedTrackers = j12;
        this.blockedThreats = j13;
        this.bytesSaved = j14;
        this.bytesSent = j15;
        this.bytesReceived = j16;
        this.dnsDataUploaded = j17;
        this.dnsDataDownloaded = j18;
        this.dnsDataSaved = j19;
        this.dnsTotalRequests = j20;
        this.dnsBlockedRequests = j21;
        this.dnsBlockedTrackers = j22;
        this.totalRequests = j23;
    }

    /* JADX INFO: renamed from: a */
    public final void m29458a() {
        this.blockedAds = 0L;
        this.blockedTrackers = 0L;
        this.blockedThreats = 0L;
        this.bytesSaved = 0L;
        this.bytesSent = 0L;
        this.bytesReceived = 0L;
        this.dnsDataUploaded = 0L;
        this.dnsDataDownloaded = 0L;
        this.dnsDataSaved = 0L;
        this.dnsTotalRequests = 0L;
        this.dnsBlockedRequests = 0L;
        this.dnsBlockedTrackers = 0L;
        this.totalRequests = 0L;
        this.time = System.currentTimeMillis();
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
        if (!(other instanceof SimplifiedConnectionStatistics)) {
            return false;
        }
        SimplifiedConnectionStatistics simplifiedConnectionStatistics = (SimplifiedConnectionStatistics) other;
        return this.time == simplifiedConnectionStatistics.time && this.networkType == simplifiedConnectionStatistics.networkType && this.blockedAds == simplifiedConnectionStatistics.blockedAds && this.blockedTrackers == simplifiedConnectionStatistics.blockedTrackers && this.blockedThreats == simplifiedConnectionStatistics.blockedThreats && this.bytesSaved == simplifiedConnectionStatistics.bytesSaved && this.bytesSent == simplifiedConnectionStatistics.bytesSent && this.bytesReceived == simplifiedConnectionStatistics.bytesReceived && this.dnsDataUploaded == simplifiedConnectionStatistics.dnsDataUploaded && this.dnsDataDownloaded == simplifiedConnectionStatistics.dnsDataDownloaded && this.dnsDataSaved == simplifiedConnectionStatistics.dnsDataSaved && this.dnsTotalRequests == simplifiedConnectionStatistics.dnsTotalRequests && this.dnsBlockedRequests == simplifiedConnectionStatistics.dnsBlockedRequests && this.dnsBlockedTrackers == simplifiedConnectionStatistics.dnsBlockedTrackers && this.totalRequests == simplifiedConnectionStatistics.totalRequests;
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
    public final long getDnsBlockedRequests() {
        return this.dnsBlockedRequests;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((Long.hashCode(this.time) * 31) + this.networkType.hashCode()) * 31) + Long.hashCode(this.blockedAds)) * 31) + Long.hashCode(this.blockedTrackers)) * 31) + Long.hashCode(this.blockedThreats)) * 31) + Long.hashCode(this.bytesSaved)) * 31) + Long.hashCode(this.bytesSent)) * 31) + Long.hashCode(this.bytesReceived)) * 31) + Long.hashCode(this.dnsDataUploaded)) * 31) + Long.hashCode(this.dnsDataDownloaded)) * 31) + Long.hashCode(this.dnsDataSaved)) * 31) + Long.hashCode(this.dnsTotalRequests)) * 31) + Long.hashCode(this.dnsBlockedRequests)) * 31) + Long.hashCode(this.dnsBlockedTrackers)) * 31) + Long.hashCode(this.totalRequests);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getDnsBlockedTrackers() {
        return this.dnsBlockedTrackers;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getDnsDataDownloaded() {
        return this.dnsDataDownloaded;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getDnsDataSaved() {
        return this.dnsDataSaved;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getDnsDataUploaded() {
        return this.dnsDataUploaded;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getDnsTotalRequests() {
        return this.dnsTotalRequests;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final NetworkType getNetworkType() {
        return this.networkType;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getTotalRequests() {
        return this.totalRequests;
    }

    /* JADX INFO: renamed from: q */
    public final void m29474q(long blockedAds, long blockedTrackers, long blockedThreats, long bytesSaved, long bytesSent, long bytesReceived, long dnsDataUploaded, long dnsDataDownloaded, long dnsDataSaved, long dnsTotalRequests, long dnsBlockedRequests, long dnsBlockedTrackers, long totalRequests) {
        this.blockedAds += blockedAds;
        this.blockedTrackers += blockedTrackers;
        this.blockedThreats += blockedThreats;
        this.bytesSaved += bytesSaved;
        this.bytesSent += bytesSent;
        this.bytesReceived += bytesReceived;
        this.dnsDataUploaded += dnsDataUploaded;
        this.dnsDataDownloaded += dnsDataDownloaded;
        this.dnsDataSaved += dnsDataSaved;
        this.dnsTotalRequests += dnsTotalRequests;
        this.dnsBlockedRequests += dnsBlockedRequests;
        this.totalRequests += totalRequests;
        this.dnsBlockedTrackers += dnsBlockedTrackers;
    }

    /* JADX INFO: renamed from: r */
    public final void m29475r(SimplifiedConnectionStatistics other) {
        Intrinsics3.m34267g(other, "other");
        m29474q(other.blockedAds, other.blockedTrackers, other.blockedThreats, other.bytesSaved, other.bytesSent, other.bytesReceived, other.dnsDataUploaded, other.dnsDataDownloaded, other.dnsDataSaved, other.dnsTotalRequests, other.dnsBlockedRequests, other.dnsBlockedTrackers, other.totalRequests);
    }

    /* JADX INFO: renamed from: s */
    public final void m29476s(long j10) {
        this.time = j10;
    }

    public String toString() {
        return "SimplifiedConnectionStatistics(time=" + this.time + ", networkType=" + this.networkType + ", blockedAds=" + this.blockedAds + ", blockedTrackers=" + this.blockedTrackers + ", blockedThreats=" + this.blockedThreats + ", bytesSaved=" + this.bytesSaved + ", bytesSent=" + this.bytesSent + ", bytesReceived=" + this.bytesReceived + ", dnsDataUploaded=" + this.dnsDataUploaded + ", dnsDataDownloaded=" + this.dnsDataDownloaded + ", dnsDataSaved=" + this.dnsDataSaved + ", dnsTotalRequests=" + this.dnsTotalRequests + ", dnsBlockedRequests=" + this.dnsBlockedRequests + ", dnsBlockedTrackers=" + this.dnsBlockedTrackers + ", totalRequests=" + this.totalRequests + ")";
    }

    public /* synthetic */ SimplifiedConnectionStatistics(long j10, NetworkType networkType, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, networkType, (i10 & 4) != 0 ? 0L : j11, (i10 & 8) != 0 ? 0L : j12, (i10 & 16) != 0 ? 0L : j13, (i10 & 32) != 0 ? 0L : j14, (i10 & 64) != 0 ? 0L : j15, (i10 & 128) != 0 ? 0L : j16, (i10 & 256) != 0 ? 0L : j17, (i10 & 512) != 0 ? 0L : j18, (i10 & 1024) != 0 ? 0L : j19, (i10 & 2048) != 0 ? 0L : j20, (i10 & 4096) != 0 ? 0L : j21, (i10 & 8192) != 0 ? 0L : j22, (i10 & 16384) != 0 ? 0L : j23);
    }
}
