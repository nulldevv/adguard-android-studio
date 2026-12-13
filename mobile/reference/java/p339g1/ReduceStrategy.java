package p339g1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p288c1.StatisticsData;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: g1.b, reason: use source file name */
/* JADX INFO: compiled from: ReduceStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJO\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H&¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0003¨\u0006\u0015"}, m34209d2 = {"Lg1/b;", "", "<init>", "()V", "Lc1/k;", "data", "Le7/E;", "b", "(Lc1/k;)V", "", "blockedAds", "blockedTrackers", "blockedThreats", "totalRequests", "bytesSent", "bytesReceived", "bytesSaved", DateTokenConverter.CONVERTER_KEY, "(Lc1/k;JJJJJJJ)V", "a", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ReduceStrategy {
    /* JADX INFO: renamed from: a */
    public abstract void mo28797a();

    /* JADX INFO: renamed from: b */
    public abstract void mo28798b(StatisticsData data);

    /* JADX INFO: renamed from: c */
    public abstract void mo28799c();

    /* JADX INFO: renamed from: d */
    public abstract void mo28800d(StatisticsData data, long blockedAds, long blockedTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived, long bytesSaved);
}
