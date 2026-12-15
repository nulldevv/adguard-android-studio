package lowered.d1;

/** AggregatedAppStatisticsAssistant.kt (d1.a$c) */
public final class AggregatedAppStatisticsAssistant$c {
    /** Ld1/a; */
    public Object e;
    /** Ljava/util/ArrayList; */
    public Object i;

    /** <init>(Ld1/a;Ljava/util/ArrayList;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.d1.AggregatedAppStatisticsAssistant$c) self).e = arg1;
        ((api.d1.AggregatedAppStatisticsAssistant$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lh4/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        o0 = api.d1.AggregatedAppStatisticsAssistant$b.ColumnPackageName;
                        o0 = ((api.d1.AggregatedAppStatisticsAssistant$b) o0).getKey();
                        o2 = ((api.h4.Row) arg1).d(o0);
                        o0 = api.d1.AggregatedAppStatisticsAssistant$b.ColumnNetworkType;
                        o0 = ((api.d1.AggregatedAppStatisticsAssistant$b) o0).getKey();
                        o0 = ((api.h4.Row) arg1).b(o0);
                        if (o2 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = api.d1.AggregatedAppStatisticsAssistant$b.ColumnBlockedAds;
                        o1 = ((api.d1.AggregatedAppStatisticsAssistant$b) o1).getKey();
                        o1 = ((api.h4.Row) arg1).a(o1);
                        l3 = 0L;
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        l5 = ((api.java.lang.Long) o1).longValue();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        l5 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o1 = api.d1.AggregatedAppStatisticsAssistant$b.ColumnBlockedTrackers;
                        o1 = ((api.d1.AggregatedAppStatisticsAssistant$b) o1).getKey();
                        o1 = ((api.h4.Row) arg1).a(o1);
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        l7 = ((api.java.lang.Long) o1).longValue();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        l7 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o1 = api.d1.AggregatedAppStatisticsAssistant$b.ColumnTotalRequests;
                        o1 = ((api.d1.AggregatedAppStatisticsAssistant$b) o1).getKey();
                        arg1 = ((api.h4.Row) arg1).a(o1);
                        if (arg1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        l3 = ((api.java.lang.Long) arg1).longValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        l9 = l3;
                        arg1 = api.c1.AggregatedAppStatistics.$allocate();
                        o1 = ((api.d1.AggregatedAppStatisticsAssistant$c) self).e;
                        o1 = api.d1.AggregatedAppStatisticsAssistant.b(o1);
                        i0 = ((api.java.lang.Integer) o0).intValue();
                        o3 = ((api.c1.StatisticsDataResolver) o1).a(i0);
                        o1 = arg1;
                        l4 = l5;
                        l6 = l7;
                        l8 = l9;
                        ((api.c1.AggregatedAppStatistics) o1).$init(o2, o3, l4, l6, l8);
                        o0 = ((api.d1.AggregatedAppStatisticsAssistant$c) self).i;
                        ((api.java.util.ArrayList) o0).add(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    return;
                case 16:
                    o0 = api.d1.AggregatedAppStatisticsAssistant.a();
                    o1 = "An error occurred while accessing the cursor\'s row";
                    ((api.C3.Logger) o0).error(o1, arg1);
                case 17:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h4.Row.class);
        ((api.d1.AggregatedAppStatisticsAssistant$c) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
