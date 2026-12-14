package j;

/** ApplySettingsManager.kt */
public final class a {
    public static final j.a$a f;
    public static final F2.n g;
    public final w.b a;
    public final com.adguard.android.management.filtering.a b;
    public final E0.a c;
    public final v.a d;
    public final a3.c e;

    static {
        j.a$a item = new j.a$a((kotlin.jvm.internal.h) null);
        f = item;
        F2.q item2 = F2.q.a;
        Class type = j.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        g = item3;
    }

    public a(w.b dnsFilteringManager, com.adguard.android.management.filtering.a filteringManager, E0.a plusManager, v.a distributionManager, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) dnsFilteringManager, "dnsFilteringManager");
        kotlin.jvm.internal.p.f((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.f((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.f((Object) distributionManager, "distributionManager");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = dnsFilteringManager;
        this.b = filteringManager;
        this.c = plusManager;
        this.d = distributionManager;
        this.e = jsonSerializer;
    }
}
