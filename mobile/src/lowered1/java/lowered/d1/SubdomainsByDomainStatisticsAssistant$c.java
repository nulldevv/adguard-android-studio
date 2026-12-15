package lowered.d1;

/** SubdomainsByDomainStatisticsAssistant.kt (d1.k$c) */
public final class SubdomainsByDomainStatisticsAssistant$c {
    /** Ljava/util/HashMap; */
    public Object e;
    public String i;

    /** <init>(Ljava/util/HashMap;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.d1.SubdomainsByDomainStatisticsAssistant$c) self).e = arg1;
        ((api.d1.SubdomainsByDomainStatisticsAssistant$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lh4/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o9 = null;
        long l3 = 0L, l5 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        o0 = api.C1.StatisticsTable.ColumnServerAddress;
                        o0 = ((api.C1.StatisticsTable) o0).getKey();
                        o0 = ((api.h4.Row) arg1).d(o0);
                        if (o0 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o1 = api.d1.SubdomainsByDomainStatisticsAssistant$b.ColumnTotalBlockedAds;
                        o1 = ((api.d1.SubdomainsByDomainStatisticsAssistant$b) o1).getKey();
                        o1 = ((api.h4.Row) arg1).a(o1);
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        l3 = ((api.java.lang.Long) o1).longValue();
                        o1 = api.d1.SubdomainsByDomainStatisticsAssistant$b.ColumnTotalBlockedTrackers;
                        o1 = ((api.d1.SubdomainsByDomainStatisticsAssistant$b) o1).getKey();
                        o1 = ((api.h4.Row) arg1).a(o1);
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        l5 = ((api.java.lang.Long) o1).longValue();
                        o1 = api.d1.SubdomainsByDomainStatisticsAssistant$b.ColumnTotalRequests;
                        o1 = ((api.d1.SubdomainsByDomainStatisticsAssistant$b) o1).getKey();
                        arg1 = ((api.h4.Row) arg1).a(o1);
                        if (arg1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        l7 = ((api.java.lang.Long) arg1).longValue();
                        arg1 = ((api.d1.SubdomainsByDomainStatisticsAssistant$c) self).e;
                        o9 = api.c1.DomainRequestsStatisticsData.$allocate();
                        o1 = o9;
                        o2 = o0;
                        ((api.c1.DomainRequestsStatisticsData) o1).$init(o2, l3, l5, l7);
                        ((api.java.util.Map) arg1).put(o0, o9);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = api.d1.SubdomainsByDomainStatisticsAssistant.a();
                        o0 = "Failed to get total requests";
                        ((api.C3.Logger) arg1).error(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = api.d1.SubdomainsByDomainStatisticsAssistant.a();
                        o0 = "Failed to get blocked trackers";
                        ((api.C3.Logger) arg1).error(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        arg1 = api.d1.SubdomainsByDomainStatisticsAssistant.a();
                        o0 = "Failed to get blocked ads";
                        ((api.C3.Logger) arg1).error(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    return;
                case 12:
                    o0 = api.d1.SubdomainsByDomainStatisticsAssistant.a();
                    o1 = ((api.d1.SubdomainsByDomainStatisticsAssistant$c) self).i;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to get subdomains statistics for domain with query ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(o1, arg1);
                case 13:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h4.Row.class);
        ((api.d1.SubdomainsByDomainStatisticsAssistant$c) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
