package lowered.d1;

/** AggregatedCompaniesStatisticsAssistant.kt (d1.b$c) */
public final class AggregatedCompaniesStatisticsAssistant$c {
    /** Ld1/b; */
    public Object e;
    /** Ljava/util/HashMap; */
    public Object i;

    /** <init>(Ld1/b;Ljava/util/HashMap;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.d1.AggregatedCompaniesStatisticsAssistant$c) self).e = arg1;
        ((api.d1.AggregatedCompaniesStatisticsAssistant$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lh4/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.d1.AggregatedCompaniesStatisticsAssistant$c) self).e;
                        arg1 = api.d1.AggregatedCompaniesStatisticsAssistant.a(o0, arg1);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.e7.Tuples$n) arg1).a();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        arg1 = ((api.e7.Tuples$n) arg1).b();
                        arg1 = bridge.Runtime.cast(arg1, api.c1.AggregatedCompanyStatistics.class);
                        o1 = ((api.d1.AggregatedCompaniesStatisticsAssistant$c) self).i;
                        o2 = api.d1.AggregatedCompaniesStatisticsAssistant$c$a.$allocate();
                        ((api.d1.AggregatedCompaniesStatisticsAssistant$c$a) o2).$init(arg1);
                        api.x3.MutableMapExtensions.a(o1, o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o0 = api.d1.AggregatedCompaniesStatisticsAssistant.b();
                    o1 = "An error occurred while accessing the cursor\'s row";
                    ((api.C3.Logger) o0).error(o1, arg1);
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h4.Row.class);
        ((api.d1.AggregatedCompaniesStatisticsAssistant$c) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
