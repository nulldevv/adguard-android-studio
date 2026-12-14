package X0;

/** CompanyDomainsStatisticsAssistant.kt */
public final class d {
    public static final X0.d$a b;
    public static final F2.n c;
    public final kotlin.jvm.functions.Function2 a;

    static {
        X0.d$a item = new X0.d$a((kotlin.jvm.internal.h) null);
        b = item;
        F2.q item2 = F2.q.a;
        Class type = X0.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        c = item3;
    }

    public d(kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.f((Object) databaseRowAccess, "databaseRowAccess");
        this.a = databaseRowAccess;
    }
}
