package lowered.X0;

/** SimplifiedConnectionsStatisticsAssistant.kt (X0.i$c) */
public final class SimplifiedConnectionsStatisticsAssistant$c {
    public String e;
    /** LX0/i; */
    public Object i;
    /** Lb1/c; */
    public Object j;
    public boolean k;
    public long l;

    /** <init>(Ljava/lang/String;LX0/i;Lb1/c;ZJ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, long arg5) throws Throwable {
        int iA1 = 0;
        ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) self).e = arg1;
        ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) self).i = arg2;
        ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) self).j = arg3;
        ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) self).k = arg4;
        ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lk3/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null, o11 = null;
        int i2 = 0, i10 = 0;
        long l2 = 0L, l5 = 0L, l7 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l28 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o2 = "row";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                case 1:
                    try {
                        o2 = api.r1.StatisticsTable.ColumnNetworkType;
                        o2 = ((api.r1.StatisticsTable) o2).getKey();
                        o2 = ((api.k3.Row) o0).b(o2);
                        o3 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTimeGroup;
                        o3 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o3).getKey();
                        o3 = ((api.k3.Row) o0).d(o3);
                        if (o2 == null) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        if (o3 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o4 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBytesSent;
                        o4 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o4).getKey();
                        o4 = ((api.k3.Row) o0).a(o4);
                        l5 = 0L;
                        if (o4 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        l7 = ((api.java.lang.Long) o4).longValue();
                        l12 = l7;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        l12 = l5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o4 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBytesReceived;
                        o4 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o4).getKey();
                        o4 = ((api.k3.Row) o0).a(o4);
                        if (o4 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        l7 = ((api.java.lang.Long) o4).longValue();
                        l14 = l7;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        l14 = l5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o4 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBytesSaved;
                        o4 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o4).getKey();
                        o4 = ((api.k3.Row) o0).a(o4);
                        if (o4 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        l7 = ((api.java.lang.Long) o4).longValue();
                        l16 = l7;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        l16 = l5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        o4 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBlockedAds;
                        o4 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o4).getKey();
                        o4 = ((api.k3.Row) o0).a(o4);
                        if (o4 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        l7 = ((api.java.lang.Long) o4).longValue();
                        l18 = l7;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    try {
                        l18 = l5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    try {
                        o4 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBlockedThreats;
                        o4 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o4).getKey();
                        o4 = ((api.k3.Row) o0).a(o4);
                        if (o4 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    try {
                        l7 = ((api.java.lang.Long) o4).longValue();
                        l20 = l7;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    try {
                        l20 = l5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 20:
                    try {
                        o4 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalBlockedTrackers;
                        o4 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o4).getKey();
                        o4 = ((api.k3.Row) o0).a(o4);
                        if (o4 == null) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 21:
                    try {
                        l7 = ((api.java.lang.Long) o4).longValue();
                        l22 = l7;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 22:
                    try {
                        l22 = l5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 23:
                    try {
                        o4 = api.X0.SimplifiedConnectionsStatisticsAssistant$b.ColumnTotalRequests;
                        o4 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$b) o4).getKey();
                        o0 = ((api.k3.Row) o0).a(o4);
                        if (o0 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 24:
                    try {
                        l5 = ((api.java.lang.Long) o0).longValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 25:
                    try {
                        l24 = l5;
                        o0 = api.java.text.SimpleDateFormat.$allocate();
                        o4 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) o1).e;
                        o5 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) o1).i;
                        o5 = api.X0.SimplifiedConnectionsStatisticsAssistant.b(o5);
                        o5 = ((api.B4.Localization) o5).a();
                        o5 = ((api.B4.LocaleInfo) o5).b();
                        o5 = ((api.B4.Locale) o5).a();
                        ((api.java.text.SimpleDateFormat) o0).$init(o4, o5);
                        o0 = ((api.java.text.DateFormat) o0).parse(o3);
                        if (o0 == null) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 26:
                    try {
                        l26 = ((api.java.util.Date) o0).getTime();
                        o9 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) o1).j;
                        i10 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) o1).k;
                        o0 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) o1).i;
                        o0 = api.X0.SimplifiedConnectionsStatisticsAssistant.c(o0);
                        i2 = ((api.java.lang.Integer) o2).intValue();
                        o11 = ((api.W0.StatisticsDataResolver) o0).a(i2);
                        l2 = ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) o1).l;
                        l28 = l2;
                        ((api.b1.SimplifiedConnectionsStatisticsReducer) o9).j(i10, o11, l12, l14, l16, l18, l20, l22, l24, l26, l28);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 27:
                    block = 30; continue;
                case 28:
                    return;
                case 29:
                    o2 = api.X0.SimplifiedConnectionsStatisticsAssistant.a();
                    o3 = "An error occurred while accessing the cursor\'s row";
                    ((api.F2.Logger) o2).error(o3, o0);
                case 30:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k3.Row.class);
        ((api.X0.SimplifiedConnectionsStatisticsAssistant$c) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
