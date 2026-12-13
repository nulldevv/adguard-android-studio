package p022C1;

import p334f7.Collections4;
import p353h4.DatabaseTableInfo;
import p364i4.ColumnConstraint;
import p364i4.ColumnInfo2;
import p364i4.ColumnType;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: C1.c, reason: use source file name */
/* JADX INFO: compiled from: StatisticsTableInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LC1/c;", "Lh4/d;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StatisticsTableInfo extends DatabaseTableInfo {

    /* JADX INFO: renamed from: c */
    public static final StatisticsTableInfo f681c = new StatisticsTableInfo();

    public StatisticsTableInfo() {
        String key = StatisticsTable.TableName.getKey();
        String key2 = StatisticsTable.ColumnUid.getKey();
        ColumnType.b bVar = ColumnType.b.f33708a;
        ColumnInfo2 columnInfo2 = new ColumnInfo2(key2, bVar, Collections4.m28627p(ColumnConstraint.d.f33703a, ColumnConstraint.a.f33700a, ColumnConstraint.c.f33702a));
        ColumnInfo2 columnInfo3 = new ColumnInfo2(StatisticsTable.ColumnNetworkType.getKey(), ColumnType.a.f33707a);
        String key3 = StatisticsTable.ColumnPackageName.getKey();
        ColumnType.c cVar = ColumnType.c.f33709a;
        super(key, Collections4.m28627p(columnInfo2, columnInfo3, new ColumnInfo2(key3, cVar), new ColumnInfo2(StatisticsTable.ColumnServerAddress.getKey(), cVar), new ColumnInfo2(StatisticsTable.ColumnAverageTime.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBytesSent.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBytesReceived.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBytesSaved.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBlockedAds.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBlockedThreats.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBlockedTrackers.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnTotalRequests.getKey(), bVar)));
    }
}
