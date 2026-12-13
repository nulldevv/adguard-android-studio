package p288c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c1.g, reason: use source file name and from toString */
/* JADX INFO: compiled from: DomainRequestsStatisticsData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001e\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006!"}, m34209d2 = {"Lc1/g;", "", "", "domain", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Ljava/lang/String;JJJ)V", "Le7/E;", "e", "(JJJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "J", "()J", "setBlockedAds", "(J)V", "setBlockedTrackers", DateTokenConverter.CONVERTER_KEY, "setTotalRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class DomainRequestsStatisticsData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String domain;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public long blockedAds;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public long blockedTrackers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public long totalRequests;

    public DomainRequestsStatisticsData(String domain, long j10, long j11, long j12) {
        Intrinsics3.m34267g(domain, "domain");
        this.domain = domain;
        this.blockedAds = j10;
        this.blockedTrackers = j11;
        this.totalRequests = j12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBlockedAds() {
        return this.blockedAds;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getBlockedTrackers() {
        return this.blockedTrackers;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTotalRequests() {
        return this.totalRequests;
    }

    /* JADX INFO: renamed from: e */
    public final void m16054e(long blockedAds, long blockedTrackers, long totalRequests) {
        this.blockedAds += blockedAds;
        this.blockedTrackers += blockedTrackers;
        this.totalRequests += totalRequests;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainRequestsStatisticsData)) {
            return false;
        }
        DomainRequestsStatisticsData domainRequestsStatisticsData = (DomainRequestsStatisticsData) other;
        return Intrinsics3.m34262b(this.domain, domainRequestsStatisticsData.domain) && this.blockedAds == domainRequestsStatisticsData.blockedAds && this.blockedTrackers == domainRequestsStatisticsData.blockedTrackers && this.totalRequests == domainRequestsStatisticsData.totalRequests;
    }

    public int hashCode() {
        return (((((this.domain.hashCode() * 31) + Long.hashCode(this.blockedAds)) * 31) + Long.hashCode(this.blockedTrackers)) * 31) + Long.hashCode(this.totalRequests);
    }

    public String toString() {
        return "DomainRequestsStatisticsData(domain=" + this.domain + ", blockedAds=" + this.blockedAds + ", blockedTrackers=" + this.blockedTrackers + ", totalRequests=" + this.totalRequests + ")";
    }
}
