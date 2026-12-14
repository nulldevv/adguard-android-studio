package lowered.d1;

/** d1.i */
public final class i {
    /** Ld1/i$a; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** LF5/f; */
    public Object a;
    /** Lc1/l; */
    public Object b;
    /** Lkotlin/jvm/functions/Function2; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.d1.i$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.d1.i$a) o0).$init(o1);
        api.d1.i.d = o0;
        o0 = api.C3.q.a;
        o1 = api.d1.i.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.d1.i.e = o0;
        return;
    }

    /** <init>(LF5/f;Lc1/l;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "statisticsDataResolver";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "databaseRowAccess";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.d1.i) self).a = arg1;
        ((api.d1.i) self).b = arg2;
        ((api.d1.i) self).c = arg3;
        return;
    }

    /** a()LC3/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.d1.i.e;
        return o0;
    }

    /** b(Ld1/i;)LF5/f; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.d1.i) arg1).a;
        return arg1;
    }

    /** c(Ld1/i;)Lc1/l; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.d1.i) arg1).b;
        return arg1;
    }

    /** d(ZJJJLh1/c;LL5/l;)V */
    public static void d(Object self, int arg1, long arg2, long arg3, long arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i0 = 0, i5 = 0, i7 = 0;
        long l1 = 0L, l3 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l1 = arg2;
                    l3 = arg3;
                    o5 = arg6;
                    o0 = "simplifiedConnectionsStatisticsReducer";
                    o6 = arg5;
                    api.kotlin.jvm.internal.p.g(o6, o0);
                    o0 = "timeRangeUnit";
                    api.kotlin.jvm.internal.p.g(o5, o0);
                    o0 = api.d1.i.e;
                    if (arg1 == 0) { block = 2; continue; }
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
                    ((api.C3.n) o0).debug(o7);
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
                    o7 = api.d1.i.e;
                    o8 = "Failed to get UTC offset";
                    ((api.C3.n) o7).debug(o8, o0);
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
                    i7 = (o5 instanceof api.L5.d ? 1 : 0);
                    o8 = "yyyy-MM-dd HH:mm:ss";
                    o9 = "strftime(\'%Y-%m-%d %H:00:00\', ";
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.C1.b.ColumnAverageTime;
                    o0 = ((api.C1.b) o0).getKey();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o9);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = " / 1000, \'unixepoch\')";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    o0 = api.e7.t.a(o0, o8);
                    block = 19; continue;
                case 14:
                    i7 = (o5 instanceof api.L5.f ? 1 : 0);
                    o10 = ")";
                    if (i7 == 0) { block = 16; continue; }
                case 15:
                    o5 = api.C1.b.ColumnAverageTime;
                    o7 = ((api.C1.b) o5).getKey();
                    o5 = ((api.C1.b) o5).getKey();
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
                    o0 = api.e7.t.a(o0, o8);
                    block = 19; continue;
                case 16:
                    i5 = (o5 instanceof api.L5.e ? 1 : 0);
                    o7 = " / 1000, \'unixepoch\'";
                    if (i5 == 0) { block = 18; continue; }
                case 17:
                    o5 = api.C1.b.ColumnAverageTime;
                    o5 = ((api.C1.b) o5).getKey();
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
                    o0 = api.e7.t.a(o0, o5);
                    block = 19; continue;
                case 18:
                    o5 = api.C1.b.ColumnAverageTime;
                    o5 = ((api.C1.b) o5).getKey();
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
                    o0 = api.e7.t.a(o0, o5);
                case 19:
                    o5 = ((api.e7.n) o0).a();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o7 = api.C1.b.ColumnNetworkType;
                    o8 = ((api.C1.b) o7).getKey();
                    o9 = api.d1.i$b.ColumnTimeGroup;
                    o9 = ((api.d1.i$b) o9).getKey();
                    o10 = api.C1.b.ColumnBytesSent;
                    o10 = ((api.C1.b) o10).getKey();
                    o11 = api.d1.i$b.ColumnTotalBytesSent;
                    o11 = ((api.d1.i$b) o11).getKey();
                    o12 = api.C1.b.ColumnBytesReceived;
                    o12 = ((api.C1.b) o12).getKey();
                    o13 = api.d1.i$b.ColumnTotalBytesReceived;
                    o13 = ((api.d1.i$b) o13).getKey();
                    o14 = api.C1.b.ColumnBytesSaved;
                    o14 = ((api.C1.b) o14).getKey();
                    o15 = api.d1.i$b.ColumnTotalBytesSaved;
                    o15 = ((api.d1.i$b) o15).getKey();
                    o16 = api.C1.b.ColumnBlockedAds;
                    o6 = ((api.C1.b) o16).getKey();
                    o16 = api.d1.i$b.ColumnTotalBlockedAds;
                    arg6 = o0;
                    o0 = ((api.d1.i$b) o16).getKey();
                    o16 = api.C1.b.ColumnBlockedThreats;
                    o3 = ((api.C1.b) o16).getKey();
                    o4 = api.d1.i$b.ColumnTotalBlockedThreats;
                    o4 = ((api.d1.i$b) o4).getKey();
                    o16 = api.C1.b.ColumnBlockedTrackers;
                    o1 = ((api.C1.b) o16).getKey();
                    o2 = api.d1.i$b.ColumnTotalBlockedTrackers;
                    o2 = ((api.d1.i$b) o2).getKey();
                    o16 = api.C1.b.ColumnTotalRequests;
                    o17 = o2;
                    o2 = ((api.C1.b) o16).getKey();
                    o16 = api.d1.i$b.ColumnTotalRequests;
                    o18 = o2;
                    o2 = ((api.d1.i$b) o16).getKey();
                    o16 = api.C1.b.TableName;
                    o19 = o2;
                    o2 = ((api.C1.b) o16).getKey();
                    o16 = api.C1.b.ColumnAverageTime;
                    o20 = o2;
                    o2 = ((api.C1.b) o16).getKey();
                    o16 = api.C1.b.ColumnPackageName;
                    o21 = o2;
                    o2 = ((api.C1.b) o16).getKey();
                    if (arg1 == 0) { block = 22; continue; }
                case 20:
                    o16 = "=";
                case 21:
                    o22 = o16;
                    block = 23; continue;
                case 22:
                    o16 = "!=";
                    block = 21; continue;
                case 23:
                    o7 = ((api.C1.b) o7).getKey();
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
                    l1 = arg2;
                    ((api.java.lang.StringBuilder) o7).append(l1);
                    o0 = " AND ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    l1 = arg3;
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
                    o0 = api.N8.o.g(o0);
                    o8 = self;
                    o9 = ((api.d1.i) o8).c;
                    o10 = api.d1.i$c.$allocate();
                    o1 = o10;
                    o2 = arg6;
                    o3 = self;
                    o4 = arg5;
                    i5 = arg1;
                    l6 = arg4;
                    ((api.d1.i$c) o1).$init(o2, o3, o4, i5, l6);
                    ((api.kotlin.jvm.functions.Function2) o9).invoke(o0, o10);
                    return;
            }
        }
    }
}
