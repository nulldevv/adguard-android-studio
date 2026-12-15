package lowered.d1;

/** DomainStatisticsAssistant.kt (d1.f$c) */
public final class DomainStatisticsAssistant$c {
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
    public String o;
    /** Ljava/util/HashMap; */
    public Object p;
    /** Ljava/util/HashMap; */
    public Object q;
    /** Lkotlin/jvm/internal/F; */
    public Object r;

    /** <init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/jvm/internal/F;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        int iA1 = 0;
        ((api.d1.DomainStatisticsAssistant$c) self).e = arg1;
        ((api.d1.DomainStatisticsAssistant$c) self).i = arg2;
        ((api.d1.DomainStatisticsAssistant$c) self).j = arg3;
        ((api.d1.DomainStatisticsAssistant$c) self).k = arg4;
        ((api.d1.DomainStatisticsAssistant$c) self).l = arg5;
        ((api.d1.DomainStatisticsAssistant$c) self).m = arg6;
        ((api.d1.DomainStatisticsAssistant$c) self).n = arg7;
        ((api.d1.DomainStatisticsAssistant$c) self).o = arg8;
        ((api.d1.DomainStatisticsAssistant$c) self).p = arg9;
        ((api.d1.DomainStatisticsAssistant$c) self).q = arg10;
        ((api.d1.DomainStatisticsAssistant$c) self).r = arg11;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lh4/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l13 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l28 = 0L;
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
                        o2 = api.C1.StatisticsTable.ColumnServerAddress;
                        o2 = ((api.C1.StatisticsTable) o2).getKey();
                        o2 = ((api.h4.Row) o0).d(o2);
                        o3 = api.C1.StatisticsTable.ColumnPackageName;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o12 = ((api.h4.Row) o0).d(o3);
                        if (o2 == null) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.lang.CharSequence) o2).length();
                        if (i3 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 3:
                    try {
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 4:
                    try {
                        if (o12 == null) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 5:
                    try {
                        i3 = ((api.java.lang.CharSequence) o12).length();
                        if (i3 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 6:
                    try {
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 7:
                    try {
                        o3 = api.C1.StatisticsTable.ColumnAverageTime;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 8:
                    try {
                        l9 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnBlockedAds;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 9:
                    try {
                        l22 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnBlockedTrackers;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 10:
                    try {
                        l24 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnTotalRequests;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 11:
                    try {
                        l26 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.C1.StatisticsTable.ColumnBytesSaved;
                        o3 = ((api.C1.StatisticsTable) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 12:
                    try {
                        l3 = ((api.java.lang.Long) o3).longValue();
                        o5 = api.C1.StatisticsTable.ColumnBytesSent;
                        o5 = ((api.C1.StatisticsTable) o5).getKey();
                        o5 = ((api.h4.Row) o0).a(o5);
                        if (o5 == null) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 13:
                    try {
                        l5 = ((api.java.lang.Long) o5).longValue();
                        o7 = api.C1.StatisticsTable.ColumnBytesReceived;
                        o7 = ((api.C1.StatisticsTable) o7).getKey();
                        o0 = ((api.h4.Row) o0).a(o7);
                        if (o0 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 14:
                    try {
                        l7 = ((api.java.lang.Long) o0).longValue();
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).e;
                        l13 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l13 = l13 + l5;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l13;
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).i;
                        l13 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l13 = l13 + l7;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l13;
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).j;
                        l13 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l13 = l13 + l3;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l13;
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).k;
                        l13 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l13 = l13 + l22;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l13;
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).l;
                        l13 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l13 = l13 + l24;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l13;
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).m;
                        l13 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l13 = l13 + l26;
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l13;
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).n;
                        o11 = api.c1.LongPoints3.$allocate();
                        o13 = o11;
                        l14 = l9;
                        l16 = l22;
                        l18 = l24;
                        l20 = l26;
                        ((api.c1.LongPoints3) o13).$init(l14, l16, l18, l20);
                        ((api.java.util.ArrayList) o0).add(o11);
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).n;
                        o11 = api.c1.LongPoints3.$allocate();
                        o13 = o11;
                        l14 = l9;
                        l16 = l3;
                        l18 = l5;
                        l20 = l7;
                        ((api.c1.LongPoints3) o13).$init(l14, l16, l18, l20);
                        ((api.java.util.ArrayList) o0).add(o11);
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).o;
                        i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                        if (i0 != 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 15:
                    try {
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).p;
                        o3 = ((api.java.util.Map) o0).get(o2);
                        if (o3 != null) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    try {
                        o11 = api.c1.DomainRequestsStatisticsData.$allocate();
                        l7 = 0L;
                        l13 = 0L;
                        l5 = 0L;
                        o3 = o11;
                        o4 = o2;
                        l28 = l9;
                        l9 = l13;
                        ((api.c1.DomainRequestsStatisticsData) o3).$init(o4, l5, l7, l9);
                        ((api.java.util.Map) o0).put(o2, o11);
                        o3 = o11;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o0 = caughtError;
                        block = 33; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 18:
                    try {
                        l28 = l9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 19:
                    try {
                        o13 = o3;
                        o13 = bridge.Runtime.cast(o13, api.c1.DomainRequestsStatisticsData.class);
                        l14 = l22;
                        l16 = l24;
                        l18 = l26;
                        ((api.c1.DomainRequestsStatisticsData) o13).e(l14, l16, l18);
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 20:
                    try {
                        l28 = l9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 21:
                    try {
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).q;
                        o2 = ((api.java.util.Map) o0).get(o12);
                        if (o2 != null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 22:
                    try {
                        o2 = api.c1.AppRequestsStatisticsData.$allocate();
                        l8 = 0L;
                        l10 = 0L;
                        l6 = 0L;
                        o4 = o2;
                        o5 = o12;
                        ((api.c1.AppRequestsStatisticsData) o4).$init(o5, l6, l8, l10);
                        ((api.java.util.Map) o0).put(o12, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 23:
                    try {
                        o13 = o2;
                        o13 = bridge.Runtime.cast(o13, api.c1.AppRequestsStatisticsData.class);
                        l14 = l22;
                        l16 = l24;
                        l18 = l26;
                        ((api.c1.AppRequestsStatisticsData) o13).d(l14, l16, l18);
                        o0 = ((api.d1.DomainStatisticsAssistant$c) o1).r;
                        l2 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                        l4 = l28;
                        i2 = Long.compare(l4, l2);
                        if (i2 >= 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 24:
                    try {
                        ((api.kotlin.jvm.internal.Ref$F) o0).e = l4;
                        block = 34; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 25:
                    try {
                        o0 = api.d1.DomainStatisticsAssistant.a();
                        o2 = "Failed to get bytes received";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 26:
                    try {
                        o0 = api.d1.DomainStatisticsAssistant.a();
                        o2 = "Failed to get bytes sent";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 27:
                    try {
                        o0 = api.d1.DomainStatisticsAssistant.a();
                        o2 = "Failed to get bytes saved";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 28:
                    try {
                        o0 = api.d1.DomainStatisticsAssistant.a();
                        o2 = "Failed to get total requests";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 29:
                    try {
                        o0 = api.d1.DomainStatisticsAssistant.a();
                        o2 = "Failed to get blocked trackers";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 30:
                    try {
                        o0 = api.d1.DomainStatisticsAssistant.a();
                        o2 = "Failed to get blocked ads";
                        ((api.C3.Logger) o0).error(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 31:
                    try {
                        o0 = api.d1.DomainStatisticsAssistant.a();
                        o2 = "Failed to get average time";
                        ((api.C3.Logger) o0).error(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 32:
                    return;
                case 33:
                    o2 = api.d1.DomainStatisticsAssistant.a();
                    o3 = "An error occurred while accessing the cursor\'s row";
                    ((api.C3.Logger) o2).error(o3, o0);
                case 34:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h4.Row.class);
        ((api.d1.DomainStatisticsAssistant$c) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
