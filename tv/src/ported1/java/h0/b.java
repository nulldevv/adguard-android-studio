package h0;

/** ImpExSettingsByLinkManagerImpl.kt */
public final class b implements h0.a {
    public static final h0.b$a k;
    public static final F2.n l;
    public final w.b a;
    public final com.adguard.android.management.filtering.a b;
    public final A.f c;
    public final S0.a d;
    public final H.g e;
    public final E0.a f;
    public final s1.a g;
    public final v.a h;
    public final p2.M i;
    public final p2.K j;

    static {
        h0.b$a item = new h0.b$a((kotlin.jvm.internal.h) null);
        k = item;
        F2.q item2 = F2.q.a;
        Class type = h0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        l = item3;
    }

    public b(w.b dnsFilteringManager, com.adguard.android.management.filtering.a filteringManager, A.f extensionManager, S0.a protectionSettingsManager, H.g httpsFilteringManager, E0.a plusManager, s1.a configurations, v.a distributionManager, p2.M threading) {
        kotlin.jvm.internal.p.f((Object) dnsFilteringManager, "dnsFilteringManager");
        kotlin.jvm.internal.p.f((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.f((Object) extensionManager, "extensionManager");
        kotlin.jvm.internal.p.f((Object) protectionSettingsManager, "protectionSettingsManager");
        kotlin.jvm.internal.p.f((Object) httpsFilteringManager, "httpsFilteringManager");
        kotlin.jvm.internal.p.f((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.f((Object) configurations, "configurations");
        kotlin.jvm.internal.p.f((Object) distributionManager, "distributionManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = dnsFilteringManager;
        this.b = filteringManager;
        this.c = extensionManager;
        this.d = protectionSettingsManager;
        this.e = httpsFilteringManager;
        this.f = plusManager;
        this.g = configurations;
        this.h = distributionManager;
        this.i = threading;
        p2.K item = threading.b("imp-ex-settings-by-link");
        this.j = item;
    }
}
