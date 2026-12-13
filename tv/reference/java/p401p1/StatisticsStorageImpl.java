package p401p1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p353k3.DatabaseAdapter;
import p363l3.ColumnValue;
import p376m6.Tuples;
import p376m6.Tuples3;
import p383n3.UpsertQuery;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6._Collections;
import p411q1.PersistentStatisticsData;
import p421r1.StatisticsTableInfo;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p1.f, reason: use source file name */
/* JADX INFO: compiled from: StatisticsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lp1/f;", "Lp1/e;", "Lk3/a;", "dbAdapter", "<init>", "(Lk3/a;)V", "Lm6/E;", "a", "()V", "", "Lq1/h;", "list", "b", "(Ljava/util/Collection;)V", "Lk3/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StatisticsStorageImpl implements StatisticsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DatabaseAdapter dbAdapter;

    public StatisticsStorageImpl(DatabaseAdapter dbAdapter) {
        Intrinsics.m19859f(dbAdapter, "dbAdapter");
        this.dbAdapter = dbAdapter;
    }

    @Override // p401p1.StatisticsStorage
    /* JADX INFO: renamed from: a */
    public void mo22941a() {
        this.dbAdapter.mo19229K0(StatisticsTableInfo.f20041c, "DELETE FROM statistics");
    }

    @Override // p401p1.StatisticsStorage
    /* JADX INFO: renamed from: b */
    public void mo22942b(Collection<PersistentStatisticsData> list) {
        Intrinsics.m19859f(list, "list");
        if (list.isEmpty()) {
            return;
        }
        DatabaseAdapter databaseAdapter = this.dbAdapter;
        StatisticsTableInfo statisticsTableInfo = StatisticsTableInfo.f20041c;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PersistentStatisticsData persistentStatisticsData = (PersistentStatisticsData) it.next();
            Tuples tuplesM21624a = Tuples3.m21624a("package_name", new ColumnValue.StringUtf8(persistentStatisticsData.getPackageName()));
            Tuples tuplesM21624a2 = Tuples3.m21624a("network_type", new ColumnValue.Int(persistentStatisticsData.getNetworkType().getCode()));
            Tuples tuplesM21624a3 = Tuples3.m21624a("bytes_sent", new ColumnValue.Long(persistentStatisticsData.getBytesSent()));
            Tuples tuplesM21624a4 = Tuples3.m21624a("bytes_received", new ColumnValue.Long(persistentStatisticsData.getBytesReceived()));
            Tuples tuplesM21624a5 = Tuples3.m21624a("bytes_saved", new ColumnValue.Long(persistentStatisticsData.getBytesSaved()));
            Tuples tuplesM21624a6 = Tuples3.m21624a("blocked_ads", new ColumnValue.Long(persistentStatisticsData.getBlockedAds()));
            Tuples tuplesM21624a7 = Tuples3.m21624a("blocked_threats", new ColumnValue.Long(persistentStatisticsData.getBlockedThreats()));
            Iterator it2 = it;
            Tuples tuplesM21624a8 = Tuples3.m21624a("blocked_trackers", new ColumnValue.Long(persistentStatisticsData.getBlockedTrackers()));
            Tuples tuplesM21624a9 = Tuples3.m21624a("total_requests", new ColumnValue.Long(persistentStatisticsData.getTotalRequests()));
            Tuples tuplesM21624a10 = Tuples3.m21624a("average_time", new ColumnValue.Long(persistentStatisticsData.getAverageTime()));
            String serverAddress = persistentStatisticsData.getServerAddress();
            if (serverAddress == null) {
                serverAddress = "";
            }
            arrayList.add(Maps2.m21989k(tuplesM21624a, tuplesM21624a2, tuplesM21624a3, tuplesM21624a4, tuplesM21624a5, tuplesM21624a6, tuplesM21624a7, tuplesM21624a8, tuplesM21624a9, tuplesM21624a10, Tuples3.m21624a("server_address", new ColumnValue.StringUtf8(serverAddress))));
            it = it2;
        }
        databaseAdapter.mo19232l0(new UpsertQuery(statisticsTableInfo, _Collections.m21906b1(arrayList)));
    }
}
