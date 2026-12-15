package lowered.d1;

/** PersistentStatisticsMergeAssistant.kt (d1.h) */
public final class PersistentStatisticsMergeAssistant {
    /** Ld1/h$a; */
    public static Object b;
    /** LC3/n; */
    public static Object c;
    /** Lh4/a; */
    public Object dbAdapter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.d1.PersistentStatisticsMergeAssistant$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.d1.PersistentStatisticsMergeAssistant$a) o0).$init(o1);
        api.d1.PersistentStatisticsMergeAssistant.b = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.d1.PersistentStatisticsMergeAssistant.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.d1.PersistentStatisticsMergeAssistant.c = o0;
        return;
    }

    /** <init>(Lh4/a;)V */
    public static void initialize(Object self, Object dbAdapter) throws Throwable {
        Object o0 = null;
        o0 = "dbAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(dbAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.d1.PersistentStatisticsMergeAssistant) self).dbAdapter = dbAdapter;
        return;
    }

    /** a(J)V */
    public static void a(Object self, long minTime) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null;
        long l3 = 0L, l5 = 0L, l8 = 0L, l19 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ", ";
                    o1 = "         INTEGER NOT NULL,\n                       ";
                    o2 = "      INTEGER NOT NULL,\n                       ";
                    o3 = "        INTEGER NOT NULL,\n                       ";
                    o4 = " (\n                       ";
                    o5 = ")),\n                       MAX(0, SUM(";
                    o6 = ",\n                       ";
                    o7 = api.d1.PersistentStatisticsMergeAssistant.c;
                    o8 = "Starting single-pass statistics merge";
                    ((api.C3.Logger) o7).info(o8);
                    l8 = api.java.lang.System.currentTimeMillis();
                case 1:
                    try {
                        o10 = api.d1.PersistentStatisticsMergeAssistant$b.MergedTable;
                        o11 = ((api.d1.PersistentStatisticsMergeAssistant$b) o10).getKey();
                        o12 = api.C1.StatisticsTable.ColumnPackageName;
                        o13 = ((api.C1.StatisticsTable) o12).getKey();
                        o14 = api.C1.StatisticsTable.ColumnNetworkType;
                        o15 = ((api.C1.StatisticsTable) o14).getKey();
                        o16 = api.C1.StatisticsTable.ColumnBytesSent;
                        o17 = o7;
                        o7 = ((api.C1.StatisticsTable) o16).getKey();
                        o18 = api.C1.StatisticsTable.ColumnBytesReceived;
                        l19 = l8;
                        o8 = ((api.C1.StatisticsTable) o18).getKey();
                        o9 = api.C1.StatisticsTable.ColumnBytesSaved;
                        o21 = o0;
                        o0 = ((api.C1.StatisticsTable) o9).getKey();
                        o22 = api.C1.StatisticsTable.ColumnBlockedAds;
                        o23 = o5;
                        o5 = ((api.C1.StatisticsTable) o22).getKey();
                        o24 = api.C1.StatisticsTable.ColumnBlockedThreats;
                        o25 = o6;
                        o6 = ((api.C1.StatisticsTable) o24).getKey();
                        o26 = api.C1.StatisticsTable.ColumnBlockedTrackers;
                        o27 = o9;
                        o9 = ((api.C1.StatisticsTable) o26).getKey();
                        o28 = api.C1.StatisticsTable.ColumnTotalRequests;
                        o29 = o14;
                        o14 = ((api.C1.StatisticsTable) o28).getKey();
                        o30 = api.C1.StatisticsTable.ColumnAverageTime;
                        o31 = o12;
                        o12 = ((api.C1.StatisticsTable) o30).getKey();
                        o32 = api.C1.StatisticsTable.ColumnServerAddress;
                        o33 = o10;
                        o10 = ((api.C1.StatisticsTable) o32).getKey();
                        o34 = api.C1.StatisticsTable.ColumnUid;
                        o35 = o10;
                        o10 = ((api.C1.StatisticsTable) o34).getKey();
                        o34 = o10;
                        o10 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o10).$init();
                        o36 = o12;
                        o12 = "\n                   CREATE TABLE ";
                        ((api.java.lang.StringBuilder) o10).append(o12);
                        ((api.java.lang.StringBuilder) o10).append(o11);
                        ((api.java.lang.StringBuilder) o10).append(o4);
                        ((api.java.lang.StringBuilder) o10).append(o13);
                        o11 = "        TEXT NOT NULL,\n                       ";
                        ((api.java.lang.StringBuilder) o10).append(o11);
                        ((api.java.lang.StringBuilder) o10).append(o15);
                        ((api.java.lang.StringBuilder) o10).append(o3);
                        ((api.java.lang.StringBuilder) o10).append(o7);
                        o7 = "          INTEGER NOT NULL,\n                       ";
                        ((api.java.lang.StringBuilder) o10).append(o7);
                        ((api.java.lang.StringBuilder) o10).append(o8);
                        ((api.java.lang.StringBuilder) o10).append(o2);
                        ((api.java.lang.StringBuilder) o10).append(o0);
                        ((api.java.lang.StringBuilder) o10).append(o1);
                        ((api.java.lang.StringBuilder) o10).append(o5);
                        ((api.java.lang.StringBuilder) o10).append(o1);
                        ((api.java.lang.StringBuilder) o10).append(o6);
                        o0 = "     INTEGER NOT NULL,\n                       ";
                        ((api.java.lang.StringBuilder) o10).append(o0);
                        ((api.java.lang.StringBuilder) o10).append(o9);
                        o0 = "    INTEGER NOT NULL,\n                       ";
                        ((api.java.lang.StringBuilder) o10).append(o0);
                        ((api.java.lang.StringBuilder) o10).append(o14);
                        ((api.java.lang.StringBuilder) o10).append(o2);
                        o0 = o36;
                        ((api.java.lang.StringBuilder) o10).append(o0);
                        ((api.java.lang.StringBuilder) o10).append(o3);
                        o0 = o35;
                        ((api.java.lang.StringBuilder) o10).append(o0);
                        o0 = "      TEXT,\n                       ";
                        ((api.java.lang.StringBuilder) o10).append(o0);
                        o0 = o34;
                        ((api.java.lang.StringBuilder) o10).append(o0);
                        o0 = "                INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL\n                   )\n               ";
                        ((api.java.lang.StringBuilder) o10).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o10).$toString();
                        o0 = api.N8.o.g(o0);
                        o1 = ((api.d1.PersistentStatisticsMergeAssistant$b) o33).getKey();
                        o2 = ((api.C1.StatisticsTable) o31).getKey();
                        o3 = ((api.C1.StatisticsTable) o29).getKey();
                        o5 = ((api.C1.StatisticsTable) o16).getKey();
                        o6 = ((api.C1.StatisticsTable) o18).getKey();
                        o7 = ((api.C1.StatisticsTable) o27).getKey();
                        o8 = ((api.C1.StatisticsTable) o22).getKey();
                        o9 = ((api.C1.StatisticsTable) o24).getKey();
                        o10 = ((api.C1.StatisticsTable) o26).getKey();
                        o11 = ((api.C1.StatisticsTable) o28).getKey();
                        o12 = ((api.C1.StatisticsTable) o30).getKey();
                        o13 = ((api.C1.StatisticsTable) o32).getKey();
                        o14 = ((api.C1.StatisticsTable) o31).getKey();
                        o15 = ((api.C1.StatisticsTable) o29).getKey();
                        o34 = o0;
                        o0 = ((api.C1.StatisticsTable) o16).getKey();
                        o16 = o0;
                        o0 = ((api.C1.StatisticsTable) o18).getKey();
                        o18 = o0;
                        o0 = ((api.C1.StatisticsTable) o27).getKey();
                        o27 = o0;
                        o0 = ((api.C1.StatisticsTable) o22).getKey();
                        o22 = o0;
                        o0 = ((api.C1.StatisticsTable) o24).getKey();
                        o24 = o0;
                        o0 = ((api.C1.StatisticsTable) o26).getKey();
                        o26 = o0;
                        o0 = ((api.C1.StatisticsTable) o28).getKey();
                        o28 = o0;
                        o0 = ((api.C1.StatisticsTable) o30).getKey();
                        o35 = o0;
                        o0 = ((api.C1.StatisticsTable) o32).getKey();
                        o36 = api.C1.StatisticsTable.TableName;
                        o37 = o0;
                        o0 = ((api.C1.StatisticsTable) o36).getKey();
                        o38 = o0;
                        o0 = ((api.C1.StatisticsTable) o30).getKey();
                        o39 = o0;
                        o0 = ((api.C1.StatisticsTable) o31).getKey();
                        o31 = o0;
                        o0 = ((api.C1.StatisticsTable) o32).getKey();
                        o32 = o0;
                        o0 = ((api.C1.StatisticsTable) o29).getKey();
                        o29 = o0;
                        o0 = ((api.C1.StatisticsTable) o30).getKey();
                        o30 = o0;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o40 = o15;
                        o15 = "\n                   INSERT INTO ";
                        ((api.java.lang.StringBuilder) o0).append(o15);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o4);
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o1 = o25;
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o6);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o7);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o8);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o9);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o10);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o11);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o12);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o13);
                        o2 = "\n                   )\n                   SELECT\n                       ";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        ((api.java.lang.StringBuilder) o0).append(o14);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o2 = o40;
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o2 = ",\n                       MAX(0, SUM(";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o2 = o16;
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o2 = o23;
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o3 = o18;
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o3 = o27;
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o3 = o22;
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o3 = o24;
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o3 = o26;
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o2 = o28;
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o2 = ")),\n                       TRUNCATE_TIME(";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o2 = o35;
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o2 = o21;
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        l3 = l19;
                        ((api.java.lang.StringBuilder) o0).append(l3);
                        o5 = "),\n                       ";
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        o5 = o37;
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        o5 = "\n                   FROM ";
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        o5 = o38;
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        o5 = "\n                   WHERE ";
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        o5 = o39;
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        o5 = " >= ";
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        l5 = minTime;
                        ((api.java.lang.StringBuilder) o0).append(l5);
                        o5 = "\n                   GROUP BY \n                       ";
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        o5 = o31;
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o5 = o32;
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = o29;
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ",\n                       TRUNCATE_TIME(";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = o30;
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        ((api.java.lang.StringBuilder) o0).append(l3);
                        o1 = ")\n               ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        o0 = api.N8.o.g(o0);
                        o1 = ((api.C1.StatisticsTable) o36).getKey();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "DROP TABLE IF EXISTS ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        o2 = ((api.d1.PersistentStatisticsMergeAssistant$b) o33).getKey();
                        o3 = ((api.C1.StatisticsTable) o36).getKey();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "ALTER TABLE ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = " RENAME TO ";
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    o3 = self;
                case 3:
                    try {
                        o4 = ((api.d1.PersistentStatisticsMergeAssistant) o3).dbAdapter;
                        o5 = o34;
                        o0 = new api.java.lang.String[] {(api.java.lang.String) o5, (api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2};
                        o0 = api.f7.q.p(o0);
                        ((api.h4.DatabaseAdapter) o4).C0(o0);
                        o0 = "Merge transaction succeeded";
                        o1 = o17;
                        ((api.C3.Logger) o1).info(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 8; continue;
                case 5:
                    o0 = caughtError;
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o3 = self;
                case 7:
                    o1 = api.d1.PersistentStatisticsMergeAssistant.c;
                    o2 = "Failed merge";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 8:
                    o0 = api.d1.PersistentStatisticsMergeAssistant.c;
                    o1 = "Merge done. New stats count";
                    ((api.C3.Logger) o0).info(o1);
                    return;
            }
        }
    }
}
