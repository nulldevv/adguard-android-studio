package X0;

/** AggregatedCompaniesStatisticsAssistant.kt */
public final class b {
    public static final X0.b$a c;
    public static final F2.n d;
    public final a2.a a;
    public final kotlin.jvm.functions.Function2 b;

    static {
        X0.b$a item = new X0.b$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = X0.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        d = item3;
    }

    public b(a2.a appsAndCompaniesStatisticsAssistant, kotlin.jvm.functions.Function2 databaseCursorAccess) {
        kotlin.jvm.internal.p.f((Object) appsAndCompaniesStatisticsAssistant, "appsAndCompaniesStatisticsAssistant");
        kotlin.jvm.internal.p.f((Object) databaseCursorAccess, "databaseCursorAccess");
        this.a = appsAndCompaniesStatisticsAssistant;
        this.b = databaseCursorAccess;
    }
}
