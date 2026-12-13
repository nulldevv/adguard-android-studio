package p421r1;

import p353k3.DatabaseTableInfo;
import p363l3.ColumnConstraint;
import p363l3.ColumnInfo2;
import p363l3.ColumnType;
import p386n6.Collections5;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: r1.c, reason: use source file name */
/* JADX INFO: compiled from: StatisticsTableInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lr1/c;", "Lk3/d;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StatisticsTableInfo extends DatabaseTableInfo {

    /* JADX INFO: renamed from: c */
    public static final StatisticsTableInfo f20041c = new StatisticsTableInfo();

    public StatisticsTableInfo() {
        String key = StatisticsTable.TableName.getKey();
        String key2 = StatisticsTable.ColumnUid.getKey();
        ColumnType.b bVar = ColumnType.b.f17531a;
        ColumnInfo2 columnInfo2 = new ColumnInfo2(key2, bVar, Collections5.m22328p(ColumnConstraint.d.f17526a, ColumnConstraint.a.f17523a, ColumnConstraint.c.f17525a));
        ColumnInfo2 columnInfo3 = new ColumnInfo2(StatisticsTable.ColumnNetworkType.getKey(), ColumnType.a.f17530a);
        String key3 = StatisticsTable.ColumnPackageName.getKey();
        ColumnType.c cVar = ColumnType.c.f17532a;
        super(key, Collections5.m22328p(columnInfo2, columnInfo3, new ColumnInfo2(key3, cVar), new ColumnInfo2(StatisticsTable.ColumnServerAddress.getKey(), cVar), new ColumnInfo2(StatisticsTable.ColumnAverageTime.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBytesSent.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBytesReceived.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBytesSaved.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBlockedAds.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBlockedThreats.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnBlockedTrackers.getKey(), bVar), new ColumnInfo2(StatisticsTable.ColumnTotalRequests.getKey(), bVar)));
    }
}
