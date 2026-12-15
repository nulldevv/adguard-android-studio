package lowered.d1;

/** CompanyStatisticsAssistant.kt (d1.e$c) */
public final class CompanyStatisticsAssistant$c {
    /** Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public Object e;
    /** Lkotlin/jvm/internal/F; */
    public Object i;
    /** Lkotlin/jvm/internal/F; */
    public Object j;
    /** Lkotlin/jvm/internal/F; */
    public Object k;
    /** Ljava/util/ArrayList; */
    public Object l;
    /** Lkotlin/jvm/internal/F; */
    public Object m;
    /** Lkotlin/jvm/internal/F; */
    public Object n;
    /** Lkotlin/jvm/internal/F; */
    public Object o;
    /** Ljava/util/ArrayList; */
    public Object p;
    /** Ljava/util/HashMap; */
    public Object q;
    /** Ljava/util/HashMap; */
    public Object r;
    /** Lkotlin/jvm/internal/F; */
    public Object s;
    /** Ld1/e; */
    public Object t;

    /** <init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/jvm/internal/F;Ld1/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13) throws Throwable {
        int iA1 = 0;
        ((api.d1.CompanyStatisticsAssistant$c) self).e = arg1;
        ((api.d1.CompanyStatisticsAssistant$c) self).i = arg2;
        ((api.d1.CompanyStatisticsAssistant$c) self).j = arg3;
        ((api.d1.CompanyStatisticsAssistant$c) self).k = arg4;
        ((api.d1.CompanyStatisticsAssistant$c) self).l = arg5;
        ((api.d1.CompanyStatisticsAssistant$c) self).m = arg6;
        ((api.d1.CompanyStatisticsAssistant$c) self).n = arg7;
        ((api.d1.CompanyStatisticsAssistant$c) self).o = arg8;
        ((api.d1.CompanyStatisticsAssistant$c) self).p = arg9;
        ((api.d1.CompanyStatisticsAssistant$c) self).q = arg10;
        ((api.d1.CompanyStatisticsAssistant$c) self).r = arg11;
        ((api.d1.CompanyStatisticsAssistant$c) self).s = arg12;
        ((api.d1.CompanyStatisticsAssistant$c) self).t = arg13;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lh4/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o11 = null, o12 = null, o13 = null, o14 = null, o28 = null;
        int i0 = 0, i4 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L;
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
                        o2 = api.d1.CompanyStatisticsAssistant$b.ColumnDomain;
                        o2 = ((api.d1.CompanyStatisticsAssistant$b) o2).getKey();
                        o2 = ((api.h4.Row) o0).d(o2);
                        o3 = api.C1.StatisticsTable.ColumnPackageName;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o12 = ((api.h4.Row) o0).d(o3);
                        if (o2 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 2:
                    try {
                        if (o12 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 3:
                    try {
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 4:
                    try {
                        o3 = api.C1.StatisticsTable.ColumnAverageTime;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 5:
                    try {
                        l9 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnBlockedAds;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 35; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 6:
                    try {
                        l22 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnBlockedTrackers;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 7:
                    try {
                        l24 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnTotalRequests;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 8:
                    try {
                        l26 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnBytesSaved;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    try {
                        l3 = ((api.java.lang.Long) o3).longValue();
                        o5 = api.C1.StatisticsTable.ColumnBytesSent;
                        o5 = ((api.C1.StatisticsTable) o5).getKey();
                        o5 = ((api.h4.Row) o0).a(o5);
                        if (o5 == null) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    try {
                        l5 = ((api.java.lang.Long) o5).longValue();
                        o7 = api.C1.StatisticsTable.ColumnBytesReceived;
                        o7 = ((api.C1.StatisticsTable) o7).getKey();
                        o7 = ((api.h4.Row) o0).a(o7);
                        if (o7 == null) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 11:
                    try {
                        l7 = ((api.java.lang.Long) o7).longValue();
                        o11 = api.C1.StatisticsTable.ColumnNetworkType;
                        o11 = ((api.C1.StatisticsTable) o11).getKey();
                        o0 = ((api.h4.Row) o0).b(o11);
                        if (o0 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        o11 = ((api.d1.CompanyStatisticsAssistant$c) o1).t;
                        i0 = ((api.java.lang.Number) o0).intValue();
                        o11 = api.d1.CompanyStatisticsAssistant.b(o11);
                        o0 = ((api.c1.StatisticsDataResolver) o11).a(i0);
                        if (o0 != null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = caughtError;
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Any;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        o11 = ((api.d1.CompanyStatisticsAssistant$c) o1).e;
                        if (o11 == null) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    try {
                        if (o0 != o11) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 18:
                    try {
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 19:
                    try {
                        i0 = 0;
                        o0 = null;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 20:
                    try {
                        i0 = 1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 21:
                    try {
                        o11 = ((api.d1.CompanyStatisticsAssistant$c) o1).i;
                        l13 = ((api.kotlin.jvm.internal.Ref$F) o11).e;
                        l13 = l13 + l22;
                        ((api.kotlin.jvm.internal.Ref$F) o11).e = l13;
                        o11 = ((api.d1.CompanyStatisticsAssistant$c) o1).j;
                        l13 = ((api.kotlin.jvm.internal.Ref$F) o11).e;
                        l13 = l13 + l24;
                        ((api.kotlin.jvm.internal.Ref$F) o11).e = l13;
                        o11 = ((api.d1.CompanyStatisticsAssistant$c) o1).k;
                        l13 = ((api.kotlin.jvm.internal.Ref$F) o11).e;
                        l13 = l13 + l26;
                        ((api.kotlin.jvm.internal.Ref$F) o11).e = l13;
                        o11 = ((api.d1.CompanyStatisticsAssistant$c) o1).l;
                        o14 = api.c1.LongPoints3.$allocate();
                        o13 = o14;
                        o28 = o12;
                        o12 = o14;
                        l14 = l9;
                        l16 = l22;
                        l18 = l24;
                        l20 = l26;
                        ((api.c1.LongPoints3) o13).$init(l14, l16, l18, l20);
                        ((api.java.util.ArrayList) o11).add(o12);
                        if (i0 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 22:
                    try {
                        o0 = ((api.d1.CompanyStatisticsAssistant$c) o1).m;
                        l11 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l11 = l11 + l5;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l11;
                        o0 = ((api.d1.CompanyStatisticsAssistant$c) o1).n;
                        l11 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l11 = l11 + l7;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l11;
                        o0 = ((api.d1.CompanyStatisticsAssistant$c) o1).o;
                        l11 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l11 = l11 + l3;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l11;
                        o0 = ((api.d1.CompanyStatisticsAssistant$c) o1).p;
                        o11 = api.c1.LongPoints3.$allocate();
                        o13 = o11;
                        l14 = l9;
                        l16 = l3;
                        l18 = l5;
                        l20 = l7;
                        ((api.c1.LongPoints3) o13).$init(l14, l16, l18, l20);
                        ((api.java.util.ArrayList) o0).add(o11);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 23:
                    try {
                        o0 = ((api.d1.CompanyStatisticsAssistant$c) o1).q;
                        o3 = ((api.java.util.Map) o0).get(o2);
                        if (o3 != null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 24:
                    try {
                        o11 = api.c1.DomainRequestsStatisticsData.$allocate();
                        l7 = 0L;
                        l12 = 0L;
                        l5 = 0L;
                        o3 = o11;
                        o4 = o2;
                        l14 = l9;
                        l9 = l12;
                        ((api.c1.DomainRequestsStatisticsData) o3).$init(o4, l5, l7, l9);
                        ((api.java.util.Map) o0).put(o2, o11);
                        o3 = o11;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 25:
                    try {
                        l14 = l9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 26:
                    try {
                        o13 = o3;
                        o13 = bridge.Runtime.cast(o13, api.c1.DomainRequestsStatisticsData.class);
                        l2 = l14;
                        l14 = l22;
                        l16 = l24;
                        l18 = l26;
                        ((api.c1.DomainRequestsStatisticsData) o13).e(l14, l16, l18);
                        o0 = ((api.d1.CompanyStatisticsAssistant$c) o1).r;
                        o12 = o28;
                        o4 = ((api.java.util.Map) o0).get(o12);
                        if (o4 != null) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 27:
                    try {
                        o13 = api.c1.AppRequestsStatisticsData.$allocate();
                        l8 = 0L;
                        l10 = 0L;
                        l6 = 0L;
                        o4 = o13;
                        o5 = o12;
                        ((api.c1.AppRequestsStatisticsData) o4).$init(o5, l6, l8, l10);
                        ((api.java.util.Map) o0).put(o12, o13);
                        o4 = o13;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 28:
                    try {
                        o13 = o4;
                        o13 = bridge.Runtime.cast(o13, api.c1.AppRequestsStatisticsData.class);
                        l14 = l22;
                        l16 = l24;
                        l18 = l26;
                        ((api.c1.AppRequestsStatisticsData) o13).d(l14, l16, l18);
                        o0 = ((api.d1.CompanyStatisticsAssistant$c) o1).s;
                        l4 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        i4 = Long.compare(l2, l4);
                        if (i4 >= 0) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 29:
                    try {
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l2;
                        block = 39; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 30:
                    try {
                        o0 = api.d1.CompanyStatisticsAssistant.a();
                        o2 = "Failed to get bytes received";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 31:
                    try {
                        o0 = api.d1.CompanyStatisticsAssistant.a();
                        o2 = "Failed to get bytes sent";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 32:
                    try {
                        o0 = api.d1.CompanyStatisticsAssistant.a();
                        o2 = "Failed to get bytes saved";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 33:
                    try {
                        o0 = api.d1.CompanyStatisticsAssistant.a();
                        o2 = "Failed to get total requests";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 34:
                    try {
                        o0 = api.d1.CompanyStatisticsAssistant.a();
                        o2 = "Failed to get blocked trackers";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 35:
                    try {
                        o0 = api.d1.CompanyStatisticsAssistant.a();
                        o2 = "Failed to get blocked ads";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 36:
                    try {
                        o0 = api.d1.CompanyStatisticsAssistant.a();
                        o2 = "Failed to get average time";
                        ((api.C3.Logger) o0).error(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 37:
                    return;
                case 38:
                    o2 = api.d1.CompanyStatisticsAssistant.a();
                    o3 = "An error occurred while accessing the cursor\'s row";
                    ((api.C3.Logger) o2).error(o3, o0);
                case 39:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h4.Row.class);
        ((api.d1.CompanyStatisticsAssistant$c) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
