package lowered.d1;

/** CompanyDomainsStatisticsAssistant.kt (d1.d$c) */
public final class CompanyDomainsStatisticsAssistant$c {
    /** Ljava/util/HashMap; */
    public Object e;
    public String i;

    /** <init>(Ljava/util/HashMap;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.d1.CompanyDomainsStatisticsAssistant$c) self).e = arg1;
        ((api.d1.CompanyDomainsStatisticsAssistant$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lh4/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null;
        long l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L;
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
                        o2 = api.d1.CompanyDomainsStatisticsAssistant$b.ColumnDomain;
                        o2 = ((api.d1.CompanyDomainsStatisticsAssistant$b) o2).getKey();
                        o2 = ((api.h4.Row) o0).d(o2);
                        if (o2 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        o3 = api.d1.CompanyDomainsStatisticsAssistant$b.ColumnSumBlockedAds;
                        o3 = ((api.d1.CompanyDomainsStatisticsAssistant$b) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        l11 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.d1.CompanyDomainsStatisticsAssistant$b.ColumnSumBlockedTrackers;
                        o3 = ((api.d1.CompanyDomainsStatisticsAssistant$b) o3).getKey();
                        o3 = ((api.h4.Row) o0).a(o3);
                        if (o3 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        l13 = ((api.java.lang.Long) o3).longValue();
                        o3 = api.d1.CompanyDomainsStatisticsAssistant$b.ColumnSumTotalRequests;
                        o3 = ((api.d1.CompanyDomainsStatisticsAssistant$b) o3).getKey();
                        o0 = ((api.h4.Row) o0).a(o3);
                        if (o0 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        l15 = ((api.java.lang.Long) o0).longValue();
                        o0 = ((api.d1.CompanyDomainsStatisticsAssistant$c) o1).e;
                        o3 = ((api.java.util.Map) o0).get(o2);
                        if (o3 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o9 = api.c1.DomainRequestsStatisticsData.$allocate();
                        l7 = 0L;
                        l17 = 0L;
                        l5 = 0L;
                        o3 = o9;
                        o4 = o2;
                        o1 = o9;
                        l9 = l17;
                        ((api.c1.DomainRequestsStatisticsData) o3).$init(o4, l5, l7, l9);
                        ((api.java.util.Map) o0).put(o2, o1);
                        o3 = o1;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o4 = o3;
                        o4 = bridge.Runtime.cast(o4, api.c1.DomainRequestsStatisticsData.class);
                        l5 = l11;
                        l7 = l13;
                        l9 = l15;
                        ((api.c1.DomainRequestsStatisticsData) o4).e(l5, l7, l9);
                        o2 = self;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o0 = api.d1.CompanyDomainsStatisticsAssistant.a();
                        o1 = "Failed to get total requests";
                        ((api.C3.Logger) o0).error(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o0 = api.d1.CompanyDomainsStatisticsAssistant.a();
                        o1 = "Failed to get blocked trackers";
                        ((api.C3.Logger) o0).error(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o0 = api.d1.CompanyDomainsStatisticsAssistant.a();
                        o1 = "Failed to get blocked ads";
                        ((api.C3.Logger) o0).error(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    return;
                case 14:
                    o1 = api.d1.CompanyDomainsStatisticsAssistant.a();
                    o2 = self;
                    o3 = ((api.d1.CompanyDomainsStatisticsAssistant$c) o2).i;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Failed to get domains statistics for company with query ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o1).error(o3, o0);
                case 15:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h4.Row.class);
        ((api.d1.CompanyDomainsStatisticsAssistant$c) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
