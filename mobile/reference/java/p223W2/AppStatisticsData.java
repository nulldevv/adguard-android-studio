package p223W2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p348h.AppsProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W2.a, reason: use source file name */
/* JADX INFO: compiled from: AppStatisticsData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, m34209d2 = {"LW2/a;", "", "Lh/d$d;", "app", "", "ads", "trackers", "requests", "<init>", "(Lh/d$d;JJJ)V", "Le7/E;", "e", "(JJJ)V", "a", "Lh/d$d;", "b", "()Lh/d$d;", "J", "()J", "setAds", "(J)V", "c", DateTokenConverter.CONVERTER_KEY, "setTrackers", "setRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppStatisticsData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AppsProvider.d app;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long ads;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long trackers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long requests;

    public AppStatisticsData(AppsProvider.d app, long j10, long j11, long j12) {
        Intrinsics3.m34267g(app, "app");
        this.app = app;
        this.ads = j10;
        this.trackers = j11;
        this.requests = j12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAds() {
        return this.ads;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AppsProvider.d getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getRequests() {
        return this.requests;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTrackers() {
        return this.trackers;
    }

    /* JADX INFO: renamed from: e */
    public final void m12854e(long ads, long trackers, long requests) {
        this.ads += ads;
        this.trackers += trackers;
        this.requests += requests;
    }
}
