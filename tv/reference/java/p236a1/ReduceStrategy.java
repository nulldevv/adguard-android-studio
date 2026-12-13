package p236a1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p199W0.StatisticsData;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: a1.b, reason: use source file name */
/* JADX INFO: compiled from: ReduceStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJO\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H&¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0003¨\u0006\u0015"}, m19802d2 = {"La1/b;", "", "<init>", "()V", "LW0/a;", "data", "Lm6/E;", "b", "(LW0/a;)V", "", "blockedAds", "blockedTrackers", "blockedThreats", "totalRequests", "bytesSent", "bytesReceived", "bytesSaved", DateTokenConverter.CONVERTER_KEY, "(LW0/a;JJJJJJJ)V", "a", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class ReduceStrategy {
    /* JADX INFO: renamed from: a */
    public abstract void mo8683a();

    /* JADX INFO: renamed from: b */
    public abstract void mo8684b(StatisticsData data);

    /* JADX INFO: renamed from: c */
    public abstract void mo8685c();

    /* JADX INFO: renamed from: d */
    public abstract void mo8686d(StatisticsData data, long blockedAds, long blockedTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived, long bytesSaved);
}
