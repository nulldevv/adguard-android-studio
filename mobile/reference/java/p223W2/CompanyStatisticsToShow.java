package p223W2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W2.e, reason: use source file name and from toString */
/* JADX INFO: compiled from: CompanyStatisticsToShow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0015\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LW2/e;", "", "", Action.NAME_ATTRIBUTE, "displayName", "iconUrl", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "c", DateTokenConverter.CONVERTER_KEY, "J", "()J", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class CompanyStatisticsToShow {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String displayName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String iconUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long blockedAds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long blockedTrackers;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long totalRequests;

    public CompanyStatisticsToShow(String name, String displayName, String str, long j10, long j11, long j12) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(displayName, "displayName");
        this.name = name;
        this.displayName = displayName;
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
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompanyStatisticsToShow)) {
            return false;
        }
        CompanyStatisticsToShow companyStatisticsToShow = (CompanyStatisticsToShow) other;
        return Intrinsics3.m34262b(this.name, companyStatisticsToShow.name) && Intrinsics3.m34262b(this.displayName, companyStatisticsToShow.displayName) && Intrinsics3.m34262b(this.iconUrl, companyStatisticsToShow.iconUrl) && this.blockedAds == companyStatisticsToShow.blockedAds && this.blockedTrackers == companyStatisticsToShow.blockedTrackers && this.totalRequests == companyStatisticsToShow.totalRequests;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getTotalRequests() {
        return this.totalRequests;
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.displayName.hashCode()) * 31;
        String str = this.iconUrl;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.blockedAds)) * 31) + Long.hashCode(this.blockedTrackers)) * 31) + Long.hashCode(this.totalRequests);
    }

    public String toString() {
        return "CompanyStatisticsToShow(name=" + this.name + ", displayName=" + this.displayName + ", iconUrl=" + this.iconUrl + ", blockedAds=" + this.blockedAds + ", blockedTrackers=" + this.blockedTrackers + ", totalRequests=" + this.totalRequests + ")";
    }
}
