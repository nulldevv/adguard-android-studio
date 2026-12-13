package p288c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c1.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: CompanyStatistics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\"\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e`\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b%\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010$R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R3\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e`\u000f8\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b!\u0010+R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.¨\u0006/"}, m34209d2 = {"Lc1/f;", "", "Lc1/j;", "adsTrackersAndRequests", "", "Lc1/i;", "chartPointsForAdsTrackersAndRequests", "dataUsage", "chartPointsForDataUsage", "", "", "Lc1/g;", "domainsStatistics", "Ljava/util/HashMap;", "Lc1/c;", "Lkotlin/collections/HashMap;", "appsStatistics", "", "minTime", "<init>", "(Lc1/j;Ljava/util/List;Lc1/j;Ljava/util/List;Ljava/util/Map;Ljava/util/HashMap;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lc1/j;", "()Lc1/j;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "e", DateTokenConverter.CONVERTER_KEY, "Ljava/util/Map;", "f", "()Ljava/util/Map;", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "g", "J", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class CompanyStatistics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Statistics3 adsTrackersAndRequests;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<LongPoints3> chartPointsForAdsTrackersAndRequests;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Statistics3 dataUsage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<LongPoints3> chartPointsForDataUsage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Map<String, DomainRequestsStatisticsData> domainsStatistics;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final HashMap<String, AppRequestsStatisticsData> appsStatistics;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long minTime;

    public CompanyStatistics(Statistics3 adsTrackersAndRequests, List<LongPoints3> chartPointsForAdsTrackersAndRequests, Statistics3 dataUsage, List<LongPoints3> chartPointsForDataUsage, Map<String, DomainRequestsStatisticsData> domainsStatistics, HashMap<String, AppRequestsStatisticsData> appsStatistics, long j10) {
        Intrinsics3.m34267g(adsTrackersAndRequests, "adsTrackersAndRequests");
        Intrinsics3.m34267g(chartPointsForAdsTrackersAndRequests, "chartPointsForAdsTrackersAndRequests");
        Intrinsics3.m34267g(dataUsage, "dataUsage");
        Intrinsics3.m34267g(chartPointsForDataUsage, "chartPointsForDataUsage");
        Intrinsics3.m34267g(domainsStatistics, "domainsStatistics");
        Intrinsics3.m34267g(appsStatistics, "appsStatistics");
        this.adsTrackersAndRequests = adsTrackersAndRequests;
        this.chartPointsForAdsTrackersAndRequests = chartPointsForAdsTrackersAndRequests;
        this.dataUsage = dataUsage;
        this.chartPointsForDataUsage = chartPointsForDataUsage;
        this.domainsStatistics = domainsStatistics;
        this.appsStatistics = appsStatistics;
        this.minTime = j10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Statistics3 getAdsTrackersAndRequests() {
        return this.adsTrackersAndRequests;
    }

    /* JADX INFO: renamed from: b */
    public final HashMap<String, AppRequestsStatisticsData> m16044b() {
        return this.appsStatistics;
    }

    /* JADX INFO: renamed from: c */
    public final List<LongPoints3> m16045c() {
        return this.chartPointsForAdsTrackersAndRequests;
    }

    /* JADX INFO: renamed from: d */
    public final List<LongPoints3> m16046d() {
        return this.chartPointsForDataUsage;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Statistics3 getDataUsage() {
        return this.dataUsage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompanyStatistics)) {
            return false;
        }
        CompanyStatistics companyStatistics = (CompanyStatistics) other;
        return Intrinsics3.m34262b(this.adsTrackersAndRequests, companyStatistics.adsTrackersAndRequests) && Intrinsics3.m34262b(this.chartPointsForAdsTrackersAndRequests, companyStatistics.chartPointsForAdsTrackersAndRequests) && Intrinsics3.m34262b(this.dataUsage, companyStatistics.dataUsage) && Intrinsics3.m34262b(this.chartPointsForDataUsage, companyStatistics.chartPointsForDataUsage) && Intrinsics3.m34262b(this.domainsStatistics, companyStatistics.domainsStatistics) && Intrinsics3.m34262b(this.appsStatistics, companyStatistics.appsStatistics) && this.minTime == companyStatistics.minTime;
    }

    /* JADX INFO: renamed from: f */
    public final Map<String, DomainRequestsStatisticsData> m16048f() {
        return this.domainsStatistics;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getMinTime() {
        return this.minTime;
    }

    public int hashCode() {
        return (((((((((((this.adsTrackersAndRequests.hashCode() * 31) + this.chartPointsForAdsTrackersAndRequests.hashCode()) * 31) + this.dataUsage.hashCode()) * 31) + this.chartPointsForDataUsage.hashCode()) * 31) + this.domainsStatistics.hashCode()) * 31) + this.appsStatistics.hashCode()) * 31) + Long.hashCode(this.minTime);
    }

    public String toString() {
        return "CompanyStatistics(adsTrackersAndRequests=" + this.adsTrackersAndRequests + ", chartPointsForAdsTrackersAndRequests=" + this.chartPointsForAdsTrackersAndRequests + ", dataUsage=" + this.dataUsage + ", chartPointsForDataUsage=" + this.chartPointsForDataUsage + ", domainsStatistics=" + this.domainsStatistics + ", appsStatistics=" + this.appsStatistics + ", minTime=" + this.minTime + ")";
    }
}
