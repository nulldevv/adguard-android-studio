package lowered.d1;

/** ApplicationStatisticsAssistant.kt (d1.c$c) */
public final class ApplicationStatisticsAssistant$c {
    /** Lkotlin/jvm/internal/F; */
    public Object e;
    /** Lkotlin/jvm/internal/F; */
    public Object i;
    /** Lkotlin/jvm/internal/F; */
    public Object j;
    /** Lkotlin/jvm/internal/F; */
    public Object k;
    /** Lkotlin/jvm/internal/F; */
    public Object l;
    /** Lkotlin/jvm/internal/F; */
    public Object m;
    /** Ljava/util/ArrayList; */
    public Object n;
    /** Ljava/util/ArrayList; */
    public Object o;
    /** Lkotlin/jvm/internal/F; */
    public Object p;
    /** Ld1/c; */
    public Object q;
    /** Ljava/util/HashMap; */
    public Object r;

    /** <init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/util/ArrayList;Lkotlin/jvm/internal/F;Ld1/c;Ljava/util/HashMap;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        int iA1 = 0;
        ((api.d1.ApplicationStatisticsAssistant$c) self).e = arg1;
        ((api.d1.ApplicationStatisticsAssistant$c) self).i = arg2;
        ((api.d1.ApplicationStatisticsAssistant$c) self).j = arg3;
        ((api.d1.ApplicationStatisticsAssistant$c) self).k = arg4;
        ((api.d1.ApplicationStatisticsAssistant$c) self).l = arg5;
        ((api.d1.ApplicationStatisticsAssistant$c) self).m = arg6;
        ((api.d1.ApplicationStatisticsAssistant$c) self).n = arg7;
        ((api.d1.ApplicationStatisticsAssistant$c) self).o = arg8;
        ((api.d1.ApplicationStatisticsAssistant$c) self).p = arg9;
        ((api.d1.ApplicationStatisticsAssistant$c) self).q = arg10;
        ((api.d1.ApplicationStatisticsAssistant$c) self).r = arg11;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lh4/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i5 = 0;
        long l3 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L, l27 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o2 = "row";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
                case 1:
                    try {
                        o2 = api.C1.StatisticsTable.ColumnBytesSent;
                        o2 = ((api.C1.StatisticsTable) o2).getKey();
                        o2 = ((api.h4.Row) o0).a(o2);
                        if (o2 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    try {
                        l6 = ((api.java.lang.Long) o2).longValue();
                        o2 = api.C1.StatisticsTable.ColumnBytesReceived;
                        o2 = ((api.C1.StatisticsTable) o2).getKey();
                        o2 = ((api.h4.Row) o0).a(o2);
                        if (o2 == null) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    try {
                        l8 = ((api.java.lang.Long) o2).longValue();
                        o2 = api.C1.StatisticsTable.ColumnBytesSaved;
                        o2 = ((api.C1.StatisticsTable) o2).getKey();
                        o2 = ((api.h4.Row) o0).a(o2);
                        if (o2 == null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        l10 = ((api.java.lang.Long) o2).longValue();
                        o2 = api.C1.StatisticsTable.ColumnBlockedAds;
                        o2 = ((api.C1.StatisticsTable) o2).getKey();
                        o2 = ((api.h4.Row) o0).a(o2);
                        if (o2 == null) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        l21 = ((api.java.lang.Long) o2).longValue();
                        o2 = api.C1.StatisticsTable.ColumnBlockedTrackers;
                        o2 = ((api.C1.StatisticsTable) o2).getKey();
                        o2 = ((api.h4.Row) o0).a(o2);
                        if (o2 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        l23 = ((api.java.lang.Long) o2).longValue();
                        o2 = api.C1.StatisticsTable.ColumnTotalRequests;
                        o2 = ((api.C1.StatisticsTable) o2).getKey();
                        o2 = ((api.h4.Row) o0).a(o2);
                        if (o2 == null) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        l25 = ((api.java.lang.Long) o2).longValue();
                        o2 = api.C1.StatisticsTable.ColumnAverageTime;
                        o2 = ((api.C1.StatisticsTable) o2).getKey();
                        o2 = ((api.h4.Row) o0).a(o2);
                        if (o2 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        l27 = ((api.java.lang.Long) o2).longValue();
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).e;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o2).e;
                        l3 = l3 + l6;
                        ((api.kotlin.jvm.internal.Ref$F) o2).e = l3;
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).i;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o2).e;
                        l3 = l3 + l8;
                        ((api.kotlin.jvm.internal.Ref$F) o2).e = l3;
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).j;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o2).e;
                        l3 = l3 + l10;
                        ((api.kotlin.jvm.internal.Ref$F) o2).e = l3;
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).k;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o2).e;
                        l3 = l3 + l21;
                        ((api.kotlin.jvm.internal.Ref$F) o2).e = l3;
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).l;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o2).e;
                        l3 = l3 + l23;
                        ((api.kotlin.jvm.internal.Ref$F) o2).e = l3;
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).m;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o2).e;
                        l3 = l3 + l25;
                        ((api.kotlin.jvm.internal.Ref$F) o2).e = l3;
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).n;
                        o3 = api.c1.LongPoints3.$allocate();
                        l13 = api.java.lang.System.currentTimeMillis();
                        o12 = o3;
                        l15 = l21;
                        l17 = l23;
                        l19 = l25;
                        ((api.c1.LongPoints3) o12).$init(l13, l15, l17, l19);
                        ((api.java.util.ArrayList) o2).add(o3);
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).o;
                        o12 = api.c1.LongPoints3.$allocate();
                        l4 = api.java.lang.System.currentTimeMillis();
                        o3 = o12;
                        ((api.c1.LongPoints3) o3).$init(l4, l6, l8, l10);
                        ((api.java.util.ArrayList) o2).add(o12);
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).p;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o2).e;
                        i5 = Long.compare(l3, l27);
                        if (i5 <= 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        l3 = l27;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        ((api.kotlin.jvm.internal.Ref$F) o2).e = l3;
                        o2 = api.d1.ApplicationStatisticsAssistant$b.ColumnCompanyId;
                        o2 = ((api.d1.ApplicationStatisticsAssistant$b) o2).getKey();
                        o0 = ((api.h4.Row) o0).d(o2);
                        if (o0 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        o0 = api.x3.StringExtensions.e(o0);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        i0 = 0;
                        o0 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        if (o0 == null) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).q;
                        o2 = api.d1.ApplicationStatisticsAssistant.a(o2);
                        o13 = ((api.W2.AppsAndCompaniesStatisticsAssistant) o2).e(o0);
                        if (o13 == null) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        o0 = ((api.d1.ApplicationStatisticsAssistant$c) o1).r;
                        o2 = ((api.d1.ApplicationStatisticsAssistant$c) o1).q;
                        o3 = ((api.t1.Company) o13).e();
                        o4 = ((api.java.util.Map) o0).get(o3);
                        if (o4 != null) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        o4 = api.c1.CompanyRequestsStatisticsData.$allocate();
                        o2 = api.d1.ApplicationStatisticsAssistant.a(o2);
                        o5 = ((api.t1.Company) o13).f();
                        o14 = ((api.W2.AppsAndCompaniesStatisticsAssistant) o2).g(o5);
                        o12 = o4;
                        l15 = l21;
                        l17 = l23;
                        l19 = l25;
                        ((api.c1.CompanyRequestsStatisticsData) o12).$init(o13, o14, l15, l17, l19);
                        ((api.java.util.Map) o0).put(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        o4 = bridge.Runtime.cast(o4, api.c1.CompanyRequestsStatisticsData.class);
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        o0 = api.d1.ApplicationStatisticsAssistant.b();
                        o2 = "Failed to get average time";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    try {
                        o0 = api.d1.ApplicationStatisticsAssistant.b();
                        o2 = "Failed to get total requests";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 21:
                    try {
                        o0 = api.d1.ApplicationStatisticsAssistant.b();
                        o2 = "Failed to get blocked trackers";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 22:
                    try {
                        o0 = api.d1.ApplicationStatisticsAssistant.b();
                        o2 = "Failed to get blocked ads";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 23:
                    try {
                        o0 = api.d1.ApplicationStatisticsAssistant.b();
                        o2 = "Failed to get bytes saved";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 24:
                    try {
                        o0 = api.d1.ApplicationStatisticsAssistant.b();
                        o2 = "Failed to get bytes received";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 25:
                    try {
                        o0 = api.d1.ApplicationStatisticsAssistant.b();
                        o2 = "Failed to get bytes sent";
                        ((api.C3.Logger) o0).error(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 26:
                    return;
                case 27:
                    o2 = api.d1.ApplicationStatisticsAssistant.b();
                    o3 = "An error occurred while accessing the cursor\'s row";
                    ((api.C3.Logger) o2).error(o3, o0);
                case 28:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h4.Row.class);
        ((api.d1.ApplicationStatisticsAssistant$c) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
