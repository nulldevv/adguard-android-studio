package X0;

/** SubdomainsByDomainStatisticsAssistant.kt */
public final class k {
    public static final X0.k$a b;
    public static final F2.n c;
    public final kotlin.jvm.functions.Function2 a;

    static {
        X0.k$a item = new X0.k$a((kotlin.jvm.internal.h) null);
        b = item;
        F2.q item2 = F2.q.a;
        Class type = X0.k.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        c = item3;
    }

    public k(kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.f((Object) databaseRowAccess, "databaseRowAccess");
        this.a = databaseRowAccess;
    }
}
