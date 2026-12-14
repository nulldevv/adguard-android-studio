package X0;

/** ApplicationStatisticsAssistant.kt */
public final class c {
    public static final X0.c$a c;
    public static final F2.n d;
    public final a2.a a;
    public final kotlin.jvm.functions.Function2 b;

    static {
        X0.c$a item = new X0.c$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = X0.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        d = item3;
    }

    public c(a2.a appsAndCompaniesStatisticsAssistant, kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.f((Object) appsAndCompaniesStatisticsAssistant, "appsAndCompaniesStatisticsAssistant");
        kotlin.jvm.internal.p.f((Object) databaseRowAccess, "databaseRowAccess");
        this.a = appsAndCompaniesStatisticsAssistant;
        this.b = databaseRowAccess;
    }
}
