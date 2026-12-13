package p002A1;

import java.util.List;
import p436p.BatteryUsageStatHistoryItem;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: A1.a, reason: use source file name */
/* JADX INFO: compiled from: BatteryStatisticsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LA1/a;", "", "", "rotateAfterHours", "Lp/c;", "statistics", "Le7/E;", "c", "(ILp/c;)V", "b", "()V", "", "a", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface BatteryStatisticsStorage {
    /* JADX INFO: renamed from: a */
    List<BatteryUsageStatHistoryItem> mo21a();

    /* JADX INFO: renamed from: b */
    void mo22b();

    /* JADX INFO: renamed from: c */
    void mo23c(int rotateAfterHours, BatteryUsageStatHistoryItem statistics);
}
