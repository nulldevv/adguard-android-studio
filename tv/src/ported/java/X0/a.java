package X0;

/** AggregatedAppStatisticsAssistant.kt */
public final class a {
    public static final X0.a$a c;
    public static final F2.n d;
    public final W0.b a;
    public final kotlin.jvm.functions.Function2 b;

    static {
        X0.a$a item = new X0.a$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = X0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        d = item3;
    }

    public a(W0.b statisticsDataResolver, kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.f((Object) statisticsDataResolver, "statisticsDataResolver");
        kotlin.jvm.internal.p.f((Object) databaseRowAccess, "databaseRowAccess");
        this.a = statisticsDataResolver;
        this.b = databaseRowAccess;
    }
}
