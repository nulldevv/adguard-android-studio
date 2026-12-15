package lowered.X0;

/** SimplifiedConnectionsStatisticsAssistant.kt (X0.i) */
public final class SimplifiedConnectionsStatisticsAssistant {
    /** LX0/i$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** LB4/f; */
    public Object localization;
    /** LW0/b; */
    public Object statisticsDataResolver;
    /** Lkotlin/jvm/functions/Function2; */
    public Object databaseRowAccess;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.X0.SimplifiedConnectionsStatisticsAssistant$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.X0.SimplifiedConnectionsStatisticsAssistant$a) o0).$init(o1);
        api.X0.SimplifiedConnectionsStatisticsAssistant.d = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.X0.SimplifiedConnectionsStatisticsAssistant.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.X0.SimplifiedConnectionsStatisticsAssistant.e = o0;
        return;
    }

    /** <init>(LB4/f;LW0/b;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object localization, Object statisticsDataResolver, Object databaseRowAccess) throws Throwable {
        Object o0 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.f(localization, o0);
        o0 = "statisticsDataResolver";
        api.kotlin.jvm.internal.Intrinsics.f(statisticsDataResolver, o0);
        o0 = "databaseRowAccess";
        api.kotlin.jvm.internal.Intrinsics.f(databaseRowAccess, o0);
        ((api.java.lang.Object) self).$init();
        ((api.X0.SimplifiedConnectionsStatisticsAssistant) self).localization = localization;
        ((api.X0.SimplifiedConnectionsStatisticsAssistant) self).statisticsDataResolver = statisticsDataResolver;
        ((api.X0.SimplifiedConnectionsStatisticsAssistant) self).databaseRowAccess = databaseRowAccess;
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.X0.SimplifiedConnectionsStatisticsAssistant.e;
        return o0;
    }

    /** b(LX0/i;)LB4/f; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.X0.SimplifiedConnectionsStatisticsAssistant) arg1).localization;
        return arg1;
    }

    /** c(LX0/i;)LW0/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.X0.SimplifiedConnectionsStatisticsAssistant) arg1).statisticsDataResolver;
        return arg1;
    }

    /** d(ZJJJLb1/c;LH4/l;)V */
    public static void d(Object self, int dnsStatistics, long minAvgTime, long maxAvgTime, long now, Object simplifiedConnectionsStatisticsReducer, Object timeRangeUnit) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i0 = 0, i5 = 0, i7 = 0;
        long l1 = 0L, l3 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l1 = minAvgTime;
                    l3 = maxAvgTime;
                    o5 = timeRangeUnit;
                    o0 = "simplifiedConnectionsStatisticsReducer";
                    o6 = simplifiedConnectionsStatisticsReducer;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
                    o0 = "timeRangeUnit";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
                    o0 = api.X0.SimplifiedConnectionsStatisticsAssistant.e;
                    if (dnsStatistics == 0) { block = 2; continue; }
                case 1:
                    o7 = "DNS package name";
                    block = 3; continue;
                case 2:
                    o7 = "not DNS package name";
                case 3:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "Request \'inflate reducers from ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(l1);
                    o9 = " to ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(l3);
                    o9 = ", for ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o7 = "\' received";
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o8).$toString();
                    ((api.F2.Logger) o0).debug(o7);
                case 4:
                    try {
                        o0 = api.android.icu.util.TimeZone.getDefault();
                        i0 = ((api.android.icu.util.TimeZone) o0).getRawOffset();
                        i7 = 0x36ee80;
                        i0 = i0 / i7;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o7 = api.X0.SimplifiedConnectionsStatisticsAssistant.e;
                    o8 = "Failed to get UTC offset";
                    ((api.F2.Logger) o7).debug(o8, o0);
                    i0 = 0;
                    o0 = null;
                case 7:
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o0 = "";
                    block = 12; continue;
                case 9:
                    o7 = " hours\'";
                    if (i0 <= 0) { block = 11; continue; }
                case 10:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = ", \'+";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(i0);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o0 = ((api.java.lang.StringBuilder) o8).$toString();
                    block = 12; continue;
                case 11:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = ", \'";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(i0);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o0 = ((api.java.lang.StringBuilder) o8).$toString();
                case 12:
                    i7 = (o5 instanceof api.H4.TimeRangeUnit$d ? 1 : 0);
                    o8 = "yyyy-MM-dd HH:mm:ss";
                    o9 = "strftime(\'%Y-%m-%d %H:00:00\', ";
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.r1.StatisticsTable.ColumnAverageTime;
                    o0 = ((api.r1.StatisticsTable) o0).getKey();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o9);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = " / 1000, \'unixepoch\')";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    o0 = api.m6.Tuples$t.a(o0, o8);
                    block = 19; continue;
                case 14:
                    i7 = (o5 instanceof api.H4.TimeRangeUnit$f ? 1 : 0);
                    o10 = ")";
                    if (i7 == 0) { block = 16; continue; }
                case 15:
                    o5 = api.r1.StatisticsTable.ColumnAverageTime;
                    o7 = ((api.r1.StatisticsTable) o5).getKey();
                    o5 = ((api.r1.StatisticsTable) o5).getKey();
                    o11 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o11).$init();
                    ((api.java.lang.StringBuilder) o11).append(o9);
                    ((api.java.lang.StringBuilder) o11).append(o7);
                    o7 = " / 1000 - (";
                    ((api.java.lang.StringBuilder) o11).append(o7);
                    ((api.java.lang.StringBuilder) o11).append(o5);
                    o5 = " / 1000 % 21600), \'unixepoch\'";
                    ((api.java.lang.StringBuilder) o11).append(o5);
                    ((api.java.lang.StringBuilder) o11).append(o0);
                    ((api.java.lang.StringBuilder) o11).append(o10);
                    o0 = ((api.java.lang.StringBuilder) o11).$toString();
                    o0 = api.m6.Tuples$t.a(o0, o8);
                    block = 19; continue;
                case 16:
                    i5 = (o5 instanceof api.H4.TimeRangeUnit$e ? 1 : 0);
                    o7 = " / 1000, \'unixepoch\'";
                    if (i5 == 0) { block = 18; continue; }
                case 17:
                    o5 = api.r1.StatisticsTable.ColumnAverageTime;
                    o5 = ((api.r1.StatisticsTable) o5).getKey();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "strftime(\'%Y-%m-%d\', ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    o0 = ((api.java.lang.StringBuilder) o8).$toString();
                    o5 = "yyyy-MM-dd";
                    o0 = api.m6.Tuples$t.a(o0, o5);
                    block = 19; continue;
                case 18:
                    o5 = api.r1.StatisticsTable.ColumnAverageTime;
                    o5 = ((api.r1.StatisticsTable) o5).getKey();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "strftime(\'%Y-%m\', ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    o0 = ((api.java.lang.StringBuilder) o8).$toString();
                    o5 = "yyyy-MM";
                    o0 = api.m6.Tuples$t.a(o0, o5);
                case 19:
                    o5 = ((api.m6.Tuples$n) o0).a();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o0 = ((api.m6.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o7 = api.r1.StatisticsTable.ColumnNetworkType;
                    o8 = ((api.r1.StatisticsTable) o7).getKey();
                    o9 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTimeGroup;
                    o9 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o9).getKey();
                    o10 = api.r1.StatisticsTable.ColumnBytesSent;
                    o10 = ((api.r1.StatisticsTable) o10).getKey();
                    o11 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBytesSent;
                    o11 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o11).getKey();
                    o12 = api.r1.StatisticsTable.ColumnBytesReceived;
                    o12 = ((api.r1.StatisticsTable) o12).getKey();
                    o13 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBytesReceived;
                    o13 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o13).getKey();
                    o14 = api.r1.StatisticsTable.ColumnBytesSaved;
                    o14 = ((api.r1.StatisticsTable) o14).getKey();
                    o15 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBytesSaved;
                    o15 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o15).getKey();
                    o16 = api.r1.StatisticsTable.ColumnBlockedAds;
                    o6 = ((api.r1.StatisticsTable) o16).getKey();
                    o16 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBlockedAds;
                    timeRangeUnit = o0;
                    o0 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o16).getKey();
                    o16 = api.r1.StatisticsTable.ColumnBlockedThreats;
                    o3 = ((api.r1.StatisticsTable) o16).getKey();
                    o4 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBlockedThreats;
                    o4 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o4).getKey();
                    o16 = api.r1.StatisticsTable.ColumnBlockedTrackers;
                    o1 = ((api.r1.StatisticsTable) o16).getKey();
                    o2 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBlockedTrackers;
                    o2 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o2).getKey();
                    o16 = api.r1.StatisticsTable.ColumnTotalRequests;
                    o17 = o2;
                    o2 = ((api.r1.StatisticsTable) o16).getKey();
                    o16 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalRequests;
                    o18 = o2;
                    o2 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o16).getKey();
                    o16 = api.r1.StatisticsTable.TableName;
                    o19 = o2;
                    o2 = ((api.r1.StatisticsTable) o16).getKey();
                    o16 = api.r1.StatisticsTable.ColumnAverageTime;
                    o20 = o2;
                    o2 = ((api.r1.StatisticsTable) o16).getKey();
                    o16 = api.r1.StatisticsTable.ColumnPackageName;
                    o21 = o2;
                    o2 = ((api.r1.StatisticsTable) o16).getKey();
                    if (dnsStatistics == 0) { block = 22; continue; }
                case 20:
                    o16 = "=";
                case 21:
                    o22 = o16;
                    block = 23; continue;
                case 22:
                    o16 = "!=";
                    block = 21; continue;
                case 23:
                    o7 = ((api.r1.StatisticsTable) o7).getKey();
                    o16 = o7;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o23 = o2;
                    o2 = "\n            SELECT\n                ";
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    o2 = ",\n                ";
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o2 = "                                      AS ";
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o9);
                    o2 = ",\n                SUM(";
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o10);
                    o5 = ")         AS ";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o11);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o12);
                    o5 = ")     AS ";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o13);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o14);
                    o8 = ")        AS ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o15);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    o0 = ")    AS ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o1);
                    o0 = ")   AS ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = o17;
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    o0 = o18;
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o0 = o19;
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = "\n            FROM ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = o20;
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = "\n            WHERE ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = o21;
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = " BETWEEN ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    l1 = minAvgTime;
                    ((api.java.lang.StringBuilder) o7).append(l1);
                    o0 = " AND ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    l1 = maxAvgTime;
                    ((api.java.lang.StringBuilder) o7).append(l1);
                    o0 = "\n            AND ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = o23;
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = " ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = o22;
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = " \'com.adguard.dns\'\n            GROUP BY ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = o16;
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = "\n        ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o7).$toString();
                    o0 = api.V7.o.g(o0);
                    o8 = self;
                    o9 = ((api.X0.SimplifiedConnectionsStatisticsAssistant) o8).databaseRowAccess;
                    o10 = api.X0.SimplifiedConnectionsStatisticsAssistant$c.$allocate();
                    o1 = o10;
                    o2 = timeRangeUnit;
                    o3 = self;
                    o4 = simplifiedConnectionsStatisticsReducer;
                    i5 = dnsStatistics;
                    l6 = now;
                    ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) o1).$init(o2, o3, o4, i5, l6);
                    ((api.kotlin.jvm.functions.Function2) o9).invoke(o0, o10);
                    return;
            }
        }
    }
}
