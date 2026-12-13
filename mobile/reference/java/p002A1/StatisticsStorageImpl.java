package p002A1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p012B1.PersistentStatisticsData;
import p022C1.StatisticsTableInfo;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7._Collections;
import p353h4.DatabaseAdapter;
import p364i4.ColumnValue;
import p386k4.UpsertQuery;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A1.f, reason: use source file name */
/* JADX INFO: compiled from: StatisticsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LA1/f;", "LA1/e;", "Lh4/a;", "dbAdapter", "<init>", "(Lh4/a;)V", "Le7/E;", "L1", "()V", "", "LB1/h;", "list", "a", "(Ljava/util/Collection;)V", "Lh4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StatisticsStorageImpl implements StatisticsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DatabaseAdapter dbAdapter;

    public StatisticsStorageImpl(DatabaseAdapter dbAdapter) {
        Intrinsics3.m34267g(dbAdapter, "dbAdapter");
        this.dbAdapter = dbAdapter;
    }

    @Override // p002A1.StatisticsStorage
    /* JADX INFO: renamed from: L1 */
    public void mo85L1() {
        this.dbAdapter.mo657u0(StatisticsTableInfo.f681c, "DELETE FROM statistics");
    }

    @Override // p002A1.StatisticsStorage
    /* JADX INFO: renamed from: a */
    public void mo86a(Collection<PersistentStatisticsData> list) {
        Intrinsics3.m34267g(list, "list");
        if (list.isEmpty()) {
            return;
        }
        DatabaseAdapter databaseAdapter = this.dbAdapter;
        StatisticsTableInfo statisticsTableInfo = StatisticsTableInfo.f681c;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PersistentStatisticsData persistentStatisticsData = (PersistentStatisticsData) it.next();
            Tuples tuplesM27680a = Tuples3.m27680a("package_name", new ColumnValue.StringUtf8(persistentStatisticsData.getPackageName()));
            Tuples tuplesM27680a2 = Tuples3.m27680a("network_type", new ColumnValue.Int(persistentStatisticsData.getNetworkType().getCode()));
            Tuples tuplesM27680a3 = Tuples3.m27680a("bytes_sent", new ColumnValue.Long(persistentStatisticsData.getBytesSent()));
            Tuples tuplesM27680a4 = Tuples3.m27680a("bytes_received", new ColumnValue.Long(persistentStatisticsData.getBytesReceived()));
            Tuples tuplesM27680a5 = Tuples3.m27680a("bytes_saved", new ColumnValue.Long(persistentStatisticsData.getBytesSaved()));
            Tuples tuplesM27680a6 = Tuples3.m27680a("blocked_ads", new ColumnValue.Long(persistentStatisticsData.getBlockedAds()));
            Tuples tuplesM27680a7 = Tuples3.m27680a("blocked_threats", new ColumnValue.Long(persistentStatisticsData.getBlockedThreats()));
            Iterator it2 = it;
            Tuples tuplesM27680a8 = Tuples3.m27680a("blocked_trackers", new ColumnValue.Long(persistentStatisticsData.getBlockedTrackers()));
            Tuples tuplesM27680a9 = Tuples3.m27680a("total_requests", new ColumnValue.Long(persistentStatisticsData.getTotalRequests()));
            Tuples tuplesM27680a10 = Tuples3.m27680a("average_time", new ColumnValue.Long(persistentStatisticsData.getAverageTime()));
            String serverAddress = persistentStatisticsData.getServerAddress();
            if (serverAddress == null) {
                serverAddress = "";
            }
            arrayList.add(Maps2.m28281k(tuplesM27680a, tuplesM27680a2, tuplesM27680a3, tuplesM27680a4, tuplesM27680a5, tuplesM27680a6, tuplesM27680a7, tuplesM27680a8, tuplesM27680a9, tuplesM27680a10, Tuples3.m27680a("server_address", new ColumnValue.StringUtf8(serverAddress))));
            it = it2;
        }
        databaseAdapter.mo640N0(new UpsertQuery(statisticsTableInfo, _Collections.m28198b1(arrayList)));
    }
}
