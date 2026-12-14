package X0;

/** CompanyStatisticsAssistant.kt */
public final class e {
    public static final X0.e$a c;
    public static final F2.n d;
    public final W0.b a;
    public final kotlin.jvm.functions.Function2 b;

    static {
        X0.e$a item = new X0.e$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = X0.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        d = item3;
    }

    public e(W0.b statisticsDataResolver, kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.f((Object) statisticsDataResolver, "statisticsDataResolver");
        kotlin.jvm.internal.p.f((Object) databaseRowAccess, "databaseRowAccess");
        this.a = statisticsDataResolver;
        this.b = databaseRowAccess;
    }
}
