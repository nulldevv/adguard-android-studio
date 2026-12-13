package p401p1;

import p379n.BatteryUsageStatHistoryItem;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: p1.a, reason: use source file name */
/* JADX INFO: compiled from: BatteryStatisticsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lp1/a;", "", "", "rotateAfterHours", "Ln/b;", "statistics", "Lm6/E;", "a", "(ILn/b;)V", "b", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface BatteryStatisticsStorage {
    /* JADX INFO: renamed from: a */
    void mo22899a(int rotateAfterHours, BatteryUsageStatHistoryItem statistics);

    /* JADX INFO: renamed from: b */
    void mo22900b();
}
