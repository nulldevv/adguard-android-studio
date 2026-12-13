package p288c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c1.b, reason: use source file name */
/* JADX INFO: compiled from: AggregatedCompanyStatistics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, m34209d2 = {"Lc1/b;", "", "", "companyName", "companyDisplayName", "url", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V", "Le7/E;", "g", "(JJJ)V", "a", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "b", "c", "f", "J", "()J", "setBlockedAds", "(J)V", "e", "setBlockedTrackers", "setTotalRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AggregatedCompanyStatistics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String companyName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String companyDisplayName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long blockedAds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long blockedTrackers;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long totalRequests;

    public AggregatedCompanyStatistics(String companyName, String companyDisplayName, String url, long j10, long j11, long j12) {
        Intrinsics3.m34267g(companyName, "companyName");
        Intrinsics3.m34267g(companyDisplayName, "companyDisplayName");
        Intrinsics3.m34267g(url, "url");
        this.companyName = companyName;
        this.companyDisplayName = companyDisplayName;
        this.url = url;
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
    public final String getCompanyDisplayName() {
        return this.companyDisplayName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCompanyName() {
        return this.companyName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getTotalRequests() {
        return this.totalRequests;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: g */
    public final void m16027g(long blockedAds, long blockedTrackers, long totalRequests) {
        this.blockedAds += blockedAds;
        this.blockedTrackers += blockedTrackers;
        this.totalRequests += totalRequests;
    }
}
