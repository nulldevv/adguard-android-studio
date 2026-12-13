package p288c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p482t1.Company;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c1.e, reason: use source file name */
/* JADX INFO: compiled from: CompanyRequestsStatisticsData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\f\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017\"\u0004\b\u001a\u0010\u0019R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, m34209d2 = {"Lc1/e;", "", "Lt1/c;", "company", "", "iconUrl", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Lt1/c;Ljava/lang/String;JJJ)V", "a", "Lt1/c;", "c", "()Lt1/c;", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "setIconUrl", "(Ljava/lang/String;)V", "J", "()J", "setBlockedAds", "(J)V", "setBlockedTrackers", "e", "setTotalRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CompanyRequestsStatisticsData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Company company;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String iconUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long blockedAds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long blockedTrackers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long totalRequests;

    public CompanyRequestsStatisticsData(Company company, String str, long j10, long j11, long j12) {
        Intrinsics3.m34267g(company, "company");
        this.company = company;
        this.iconUrl = str;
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
    public final Company getCompany() {
        return this.company;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getTotalRequests() {
        return this.totalRequests;
    }
}
