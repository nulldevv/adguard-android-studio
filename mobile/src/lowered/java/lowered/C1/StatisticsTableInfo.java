package lowered.C1;

/** StatisticsTableInfo.kt (C1.c) */
public final class StatisticsTableInfo {
    /** LC1/c; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.C1.StatisticsTableInfo.$allocate();
        ((api.C1.StatisticsTableInfo) o0).$init();
        api.C1.StatisticsTableInfo.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i4 = 0, i6 = 0;
        o0 = api.C1.StatisticsTable.TableName;
        o0 = ((api.C1.StatisticsTable) o0).getKey();
        o1 = api.i4.ColumnInfo.$allocate();
        o2 = api.C1.StatisticsTable.ColumnUid;
        o2 = ((api.C1.StatisticsTable) o2).getKey();
        o3 = api.i4.ColumnType$b.a;
        i4 = 3;
        o4 = new api.i4.ColumnConstraint[i4];
        o5 = api.i4.ColumnConstraint$d.a;
        i6 = 0;
        o6 = null;
        ((Object[]) o4)[i6] = o5;
        o5 = api.i4.ColumnConstraint$a.a;
        i6 = 1;
        ((Object[]) o4)[i6] = o5;
        o5 = api.i4.ColumnConstraint$c.a;
        i6 = 2;
        ((Object[]) o4)[i6] = o5;
        o4 = api.f7.q.p(o4);
        ((api.i4.ColumnInfo) o1).$init(o2, o3, o4);
        o2 = api.i4.ColumnInfo.$allocate();
        o4 = api.C1.StatisticsTable.ColumnNetworkType;
        o4 = ((api.C1.StatisticsTable) o4).getKey();
        o5 = api.i4.ColumnType$a.a;
        ((api.i4.ColumnInfo) o2).$init(o4, o5);
        o4 = api.i4.ColumnInfo.$allocate();
        o5 = api.C1.StatisticsTable.ColumnPackageName;
        o5 = ((api.C1.StatisticsTable) o5).getKey();
        o6 = api.i4.ColumnType$c.a;
        ((api.i4.ColumnInfo) o4).$init(o5, o6);
        o5 = api.i4.ColumnInfo.$allocate();
        o7 = api.C1.StatisticsTable.ColumnServerAddress;
        o7 = ((api.C1.StatisticsTable) o7).getKey();
        ((api.i4.ColumnInfo) o5).$init(o7, o6);
        o6 = api.i4.ColumnInfo.$allocate();
        o7 = api.C1.StatisticsTable.ColumnAverageTime;
        o7 = ((api.C1.StatisticsTable) o7).getKey();
        ((api.i4.ColumnInfo) o6).$init(o7, o3);
        o7 = api.i4.ColumnInfo.$allocate();
        o8 = api.C1.StatisticsTable.ColumnBytesSent;
        o8 = ((api.C1.StatisticsTable) o8).getKey();
        ((api.i4.ColumnInfo) o7).$init(o8, o3);
        o8 = api.i4.ColumnInfo.$allocate();
        o9 = api.C1.StatisticsTable.ColumnBytesReceived;
        o9 = ((api.C1.StatisticsTable) o9).getKey();
        ((api.i4.ColumnInfo) o8).$init(o9, o3);
        o9 = api.i4.ColumnInfo.$allocate();
        o10 = api.C1.StatisticsTable.ColumnBytesSaved;
        o10 = ((api.C1.StatisticsTable) o10).getKey();
        ((api.i4.ColumnInfo) o9).$init(o10, o3);
        o10 = api.i4.ColumnInfo.$allocate();
        o11 = api.C1.StatisticsTable.ColumnBlockedAds;
        o11 = ((api.C1.StatisticsTable) o11).getKey();
        ((api.i4.ColumnInfo) o10).$init(o11, o3);
        o11 = api.i4.ColumnInfo.$allocate();
        o12 = api.C1.StatisticsTable.ColumnBlockedThreats;
        o12 = ((api.C1.StatisticsTable) o12).getKey();
        ((api.i4.ColumnInfo) o11).$init(o12, o3);
        o12 = api.i4.ColumnInfo.$allocate();
        o13 = api.C1.StatisticsTable.ColumnBlockedTrackers;
        o13 = ((api.C1.StatisticsTable) o13).getKey();
        ((api.i4.ColumnInfo) o12).$init(o13, o3);
        o13 = api.i4.ColumnInfo.$allocate();
        o14 = api.C1.StatisticsTable.ColumnTotalRequests;
        o14 = ((api.C1.StatisticsTable) o14).getKey();
        ((api.i4.ColumnInfo) o13).$init(o14, o3);
        o3 = o4;
        o4 = o5;
        o5 = o6;
        o6 = o7;
        o7 = o8;
        o8 = o9;
        o9 = o10;
        o10 = o11;
        o11 = o12;
        o12 = o13;
        o1 = new api.i4.ColumnInfo[] {(api.i4.ColumnInfo) o1, (api.i4.ColumnInfo) o2, (api.i4.ColumnInfo) o3, (api.i4.ColumnInfo) o4, (api.i4.ColumnInfo) o5, (api.i4.ColumnInfo) o6, (api.i4.ColumnInfo) o7, (api.i4.ColumnInfo) o8, (api.i4.ColumnInfo) o9, (api.i4.ColumnInfo) o10, (api.i4.ColumnInfo) o11, (api.i4.ColumnInfo) o12};
        o1 = api.f7.q.p(o1);
        ((api.h4.DatabaseTableInfo) self).$init(o0, o1);
        return;
    }
}
