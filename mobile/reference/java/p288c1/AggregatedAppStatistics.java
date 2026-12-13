package p288c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c1.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: AggregatedAppStatistics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\u001d¨\u0006 "}, m34209d2 = {"Lc1/a;", "", "", "packageName", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "getNetworkType", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "J", "()J", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class AggregatedAppStatistics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String packageName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final NetworkType networkType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long blockedAds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long blockedTrackers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long totalRequests;

    public AggregatedAppStatistics(String packageName, NetworkType networkType, long j10, long j11, long j12) {
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(networkType, "networkType");
        this.packageName = packageName;
        this.networkType = networkType;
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
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTotalRequests() {
        return this.totalRequests;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AggregatedAppStatistics)) {
            return false;
        }
        AggregatedAppStatistics aggregatedAppStatistics = (AggregatedAppStatistics) other;
        return Intrinsics3.m34262b(this.packageName, aggregatedAppStatistics.packageName) && this.networkType == aggregatedAppStatistics.networkType && this.blockedAds == aggregatedAppStatistics.blockedAds && this.blockedTrackers == aggregatedAppStatistics.blockedTrackers && this.totalRequests == aggregatedAppStatistics.totalRequests;
    }

    public int hashCode() {
        return (((((((this.packageName.hashCode() * 31) + this.networkType.hashCode()) * 31) + Long.hashCode(this.blockedAds)) * 31) + Long.hashCode(this.blockedTrackers)) * 31) + Long.hashCode(this.totalRequests);
    }

    public String toString() {
        return "AggregatedAppStatistics(packageName=" + this.packageName + ", networkType=" + this.networkType + ", blockedAds=" + this.blockedAds + ", blockedTrackers=" + this.blockedTrackers + ", totalRequests=" + this.totalRequests + ")";
    }
}
