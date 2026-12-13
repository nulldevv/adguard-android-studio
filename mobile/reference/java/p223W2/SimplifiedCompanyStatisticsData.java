package p223W2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W2.g, reason: use source file name */
/* JADX INFO: compiled from: SimplifiedCompanyStatisticsData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0012\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c\"\u0004\b\u001f\u0010\u001eR\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e¨\u0006\""}, m34209d2 = {"LW2/g;", "", "", Action.NAME_ATTRIBUTE, "displayName", "iconUrl", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V", "ads", "trackers", "requests", "Le7/E;", "g", "(JJJ)V", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "setIconUrl", "(Ljava/lang/String;)V", "J", "()J", "setBlockedAds", "(J)V", "setBlockedTrackers", "f", "setTotalRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SimplifiedCompanyStatisticsData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String displayName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String iconUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long blockedAds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long blockedTrackers;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long totalRequests;

    public SimplifiedCompanyStatisticsData(String name, String displayName, String str, long j10, long j11, long j12) {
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

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getTotalRequests() {
        return this.totalRequests;
    }

    /* JADX INFO: renamed from: g */
    public final void m12884g(long ads, long trackers, long requests) {
        this.blockedAds += ads;
        this.blockedTrackers += trackers;
        this.totalRequests += requests;
    }
}
