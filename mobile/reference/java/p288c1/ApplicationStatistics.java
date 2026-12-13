package p288c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import java.util.Map;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c1.d, reason: use source file name and from toString */
/* JADX INFO: compiled from: ApplicationStatistics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010 R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b!\u0010#R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010(R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b&\u0010+¨\u0006,"}, m34209d2 = {"Lc1/d;", "", "", "packageName", "Lc1/j;", "adsTrackersAndRequests", "", "Lc1/i;", "chartPointsForAdsTrackersAndRequests", "dataUsage", "chartPointsForDataUsage", "", "Lc1/e;", "companiesStatistics", "", "minTime", "<init>", "(Ljava/lang/String;Lc1/j;Ljava/util/List;Lc1/j;Ljava/util/List;Ljava/util/Map;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPackageName", "b", "Lc1/j;", "()Lc1/j;", "c", "Ljava/util/List;", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "e", "f", "Ljava/util/Map;", "()Ljava/util/Map;", "g", "J", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ApplicationStatistics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String packageName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Statistics3 adsTrackersAndRequests;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List<LongPoints3> chartPointsForAdsTrackersAndRequests;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Statistics3 dataUsage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<LongPoints3> chartPointsForDataUsage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Map<String, CompanyRequestsStatisticsData> companiesStatistics;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long minTime;

    public ApplicationStatistics(String packageName, Statistics3 adsTrackersAndRequests, List<LongPoints3> chartPointsForAdsTrackersAndRequests, Statistics3 dataUsage, List<LongPoints3> chartPointsForDataUsage, Map<String, CompanyRequestsStatisticsData> companiesStatistics, long j10) {
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(adsTrackersAndRequests, "adsTrackersAndRequests");
        Intrinsics3.m34267g(chartPointsForAdsTrackersAndRequests, "chartPointsForAdsTrackersAndRequests");
        Intrinsics3.m34267g(dataUsage, "dataUsage");
        Intrinsics3.m34267g(chartPointsForDataUsage, "chartPointsForDataUsage");
        Intrinsics3.m34267g(companiesStatistics, "companiesStatistics");
        this.packageName = packageName;
        this.adsTrackersAndRequests = adsTrackersAndRequests;
        this.chartPointsForAdsTrackersAndRequests = chartPointsForAdsTrackersAndRequests;
        this.dataUsage = dataUsage;
        this.chartPointsForDataUsage = chartPointsForDataUsage;
        this.companiesStatistics = companiesStatistics;
        this.minTime = j10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Statistics3 getAdsTrackersAndRequests() {
        return this.adsTrackersAndRequests;
    }

    /* JADX INFO: renamed from: b */
    public final List<LongPoints3> m16033b() {
        return this.chartPointsForAdsTrackersAndRequests;
    }

    /* JADX INFO: renamed from: c */
    public final List<LongPoints3> m16034c() {
        return this.chartPointsForDataUsage;
    }

    /* JADX INFO: renamed from: d */
    public final Map<String, CompanyRequestsStatisticsData> m16035d() {
        return this.companiesStatistics;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Statistics3 getDataUsage() {
        return this.dataUsage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplicationStatistics)) {
            return false;
        }
        ApplicationStatistics applicationStatistics = (ApplicationStatistics) other;
        return Intrinsics3.m34262b(this.packageName, applicationStatistics.packageName) && Intrinsics3.m34262b(this.adsTrackersAndRequests, applicationStatistics.adsTrackersAndRequests) && Intrinsics3.m34262b(this.chartPointsForAdsTrackersAndRequests, applicationStatistics.chartPointsForAdsTrackersAndRequests) && Intrinsics3.m34262b(this.dataUsage, applicationStatistics.dataUsage) && Intrinsics3.m34262b(this.chartPointsForDataUsage, applicationStatistics.chartPointsForDataUsage) && Intrinsics3.m34262b(this.companiesStatistics, applicationStatistics.companiesStatistics) && this.minTime == applicationStatistics.minTime;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getMinTime() {
        return this.minTime;
    }

    public int hashCode() {
        return (((((((((((this.packageName.hashCode() * 31) + this.adsTrackersAndRequests.hashCode()) * 31) + this.chartPointsForAdsTrackersAndRequests.hashCode()) * 31) + this.dataUsage.hashCode()) * 31) + this.chartPointsForDataUsage.hashCode()) * 31) + this.companiesStatistics.hashCode()) * 31) + Long.hashCode(this.minTime);
    }

    public String toString() {
        return "ApplicationStatistics(packageName=" + this.packageName + ", adsTrackersAndRequests=" + this.adsTrackersAndRequests + ", chartPointsForAdsTrackersAndRequests=" + this.chartPointsForAdsTrackersAndRequests + ", dataUsage=" + this.dataUsage + ", chartPointsForDataUsage=" + this.chartPointsForDataUsage + ", companiesStatistics=" + this.companiesStatistics + ", minTime=" + this.minTime + ")";
    }
}
