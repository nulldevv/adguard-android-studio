package p223W2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W2.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: AppStatisticsToShow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"LW2/b;", "", "", "packageName", "appName", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "b", "c", "J", "()J", "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class AppStatisticsToShow {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String packageName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String appName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long blockedAds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long blockedTrackers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long totalRequests;

    public AppStatisticsToShow(String packageName, String appName, long j10, long j11, long j12) {
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(appName, "appName");
        this.packageName = packageName;
        this.appName = appName;
        this.blockedAds = j10;
        this.blockedTrackers = j11;
        this.totalRequests = j12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getBlockedAds() {
        return this.blockedAds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getBlockedTrackers() {
        return this.blockedTrackers;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getTotalRequests() {
        return this.totalRequests;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppStatisticsToShow)) {
            return false;
        }
        AppStatisticsToShow appStatisticsToShow = (AppStatisticsToShow) other;
        return Intrinsics3.m34262b(this.packageName, appStatisticsToShow.packageName) && Intrinsics3.m34262b(this.appName, appStatisticsToShow.appName) && this.blockedAds == appStatisticsToShow.blockedAds && this.blockedTrackers == appStatisticsToShow.blockedTrackers && this.totalRequests == appStatisticsToShow.totalRequests;
    }

    public int hashCode() {
        return (((((((this.packageName.hashCode() * 31) + this.appName.hashCode()) * 31) + Long.hashCode(this.blockedAds)) * 31) + Long.hashCode(this.blockedTrackers)) * 31) + Long.hashCode(this.totalRequests);
    }

    public String toString() {
        return "AppStatisticsToShow(packageName=" + this.packageName + ", appName=" + this.appName + ", blockedAds=" + this.blockedAds + ", blockedTrackers=" + this.blockedTrackers + ", totalRequests=" + this.totalRequests + ")";
    }
}
