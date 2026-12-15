package lowered.d1;

/** SubdomainStatisticsAssistant.kt (d1.j$b) */
public final class SubdomainStatisticsAssistant$b {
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
    /** Lkotlin/jvm/internal/F; */
    public Object n;
    /** Ljava/util/ArrayList; */
    public Object o;
    /** Ljava/util/ArrayList; */
    public Object p;
    /** Ljava/util/HashMap; */
    public Object q;

    /** <init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/HashMap;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        int iA1 = 0;
        ((api.d1.SubdomainStatisticsAssistant$b) self).e = arg1;
        ((api.d1.SubdomainStatisticsAssistant$b) self).i = arg2;
        ((api.d1.SubdomainStatisticsAssistant$b) self).j = arg3;
        ((api.d1.SubdomainStatisticsAssistant$b) self).k = arg4;
        ((api.d1.SubdomainStatisticsAssistant$b) self).l = arg5;
        ((api.d1.SubdomainStatisticsAssistant$b) self).m = arg6;
        ((api.d1.SubdomainStatisticsAssistant$b) self).n = arg7;
        ((api.d1.SubdomainStatisticsAssistant$b) self).o = arg8;
        ((api.d1.SubdomainStatisticsAssistant$b) self).p = arg9;
        ((api.d1.SubdomainStatisticsAssistant$b) self).q = arg10;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lh4/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o11 = null, o13 = null;
        int i3 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L;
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
                        o2 = api.C1.StatisticsTable.ColumnPackageName;
                        o2 = ((api.C1.StatisticsTable) o2).getKey();
                        o2 = ((api.h4.Row) o0).d(o2);
                        if (o2 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    try {
                        o3 = api.C1.StatisticsTable.ColumnBytesSaved;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        l7 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnBytesSent;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        l11 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnBytesReceived;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        l9 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnTotalRequests;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        l22 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnBlockedAds;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        l24 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnBlockedTrackers;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        l26 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnAverageTime;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o0 = ((api.h4.Row) o0).a(o3);
                        if (o0 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        l5 = ((api.java.lang.Long) o0).longValue();
                        o0 = ((api.d1.SubdomainStatisticsAssistant$b) o1).e;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l3 = l3 + l11;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l3;
                        o0 = ((api.d1.SubdomainStatisticsAssistant$b) o1).i;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l3 = l3 + l9;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l3;
                        o0 = ((api.d1.SubdomainStatisticsAssistant$b) o1).j;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l3 = l3 + l7;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l3;
                        o0 = ((api.d1.SubdomainStatisticsAssistant$b) o1).k;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l3 = l3 + l24;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l3;
                        o0 = ((api.d1.SubdomainStatisticsAssistant$b) o1).l;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l3 = l3 + l26;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l3;
                        o0 = ((api.d1.SubdomainStatisticsAssistant$b) o1).m;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l3 = l3 + l22;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l3;
                        o0 = ((api.d1.SubdomainStatisticsAssistant$b) o1).n;
                        l3 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        i3 = Long.compare(l5, l3);
                        if (i3 >= 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l5;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o0 = ((api.d1.SubdomainStatisticsAssistant$b) o1).o;
                        o3 = api.c1.LongPoints3.$allocate();
                        o13 = o3;
                        l14 = l5;
                        l16 = l24;
                        l18 = l26;
                        l20 = l22;
                        ((api.c1.LongPoints3) o13).$init(l14, l16, l18, l20);
                        ((api.java.util.ArrayList) o0).add(o3);
                        o0 = ((api.d1.SubdomainStatisticsAssistant$b) o1).p;
                        o3 = api.c1.LongPoints3.$allocate();
                        o4 = o3;
                        ((api.c1.LongPoints3) o4).$init(l5, l7, l9, l11);
                        ((api.java.util.ArrayList) o0).add(o3);
                        o0 = ((api.d1.SubdomainStatisticsAssistant$b) o1).q;
                        o3 = ((api.java.util.Map) o0).get(o2);
                        if (o3 != null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        o11 = api.c1.AppRequestsStatisticsData.$allocate();
                        l7 = 0L;
                        l9 = 0L;
                        l5 = 0L;
                        o3 = o11;
                        o4 = o2;
                        ((api.c1.AppRequestsStatisticsData) o3).$init(o4, l5, l7, l9);
                        ((api.java.util.Map) o0).put(o2, o11);
                        o3 = o11;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        o13 = o3;
                        o13 = bridge.Runtime.cast(o13, api.c1.AppRequestsStatisticsData.class);
                        l14 = l24;
                        l16 = l26;
                        l18 = l22;
                        ((api.c1.AppRequestsStatisticsData) o13).d(l14, l16, l18);
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        o0 = api.d1.SubdomainStatisticsAssistant.a();
                        o2 = "Failed to get average time";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        o0 = api.d1.SubdomainStatisticsAssistant.a();
                        o2 = "Failed to get blocked trackers";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        o0 = api.d1.SubdomainStatisticsAssistant.a();
                        o2 = "Failed to get blocked ads";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        o0 = api.d1.SubdomainStatisticsAssistant.a();
                        o2 = "Failed to get total requests";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    try {
                        o0 = api.d1.SubdomainStatisticsAssistant.a();
                        o2 = "Failed to get bytes received";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 21:
                    try {
                        o0 = api.d1.SubdomainStatisticsAssistant.a();
                        o2 = "Failed to get bytes sent";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 22:
                    try {
                        o0 = api.d1.SubdomainStatisticsAssistant.a();
                        o2 = "Failed to get bytes saved";
                        ((api.C3.Logger) o0).error(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 23:
                    return;
                case 24:
                    o2 = api.d1.SubdomainStatisticsAssistant.a();
                    o3 = "An error occurred while accessing the cursor\'s row";
                    ((api.C3.Logger) o2).error(o3, o0);
                case 25:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h4.Row.class);
        ((api.d1.SubdomainStatisticsAssistant$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
