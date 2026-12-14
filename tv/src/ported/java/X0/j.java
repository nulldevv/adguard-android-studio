package X0;

/** SubdomainStatisticsAssistant.kt */
public final class j {
    public static final X0.j$a b;
    public static final F2.n c;
    public final kotlin.jvm.functions.Function2 a;

    static {
        X0.j$a item = new X0.j$a((kotlin.jvm.internal.h) null);
        b = item;
        F2.q item2 = F2.q.a;
        Class type = X0.j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        c = item3;
    }

    public j(kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.f((Object) databaseRowAccess, "databaseRowAccess");
        this.a = databaseRowAccess;
    }
}
