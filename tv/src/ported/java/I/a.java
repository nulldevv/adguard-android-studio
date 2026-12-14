package I;

/** IconsProvider.kt */
public final class a {
    public static final I.a$a e;
    public static final F2.n f;
    public final android.content.Context a;
    public final t4.n b;
    public final T2.a c;
    public final p2.M d;

    static {
        I.a$a item = new I.a$a((kotlin.jvm.internal.h) null);
        e = item;
        F2.q item2 = F2.q.a;
        Class type = I.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        f = item3;
    }

    public a(android.content.Context context, t4.n iconCache, T2.a httpClient, p2.M threading) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) iconCache, "iconCache");
        kotlin.jvm.internal.p.f((Object) httpClient, "httpClient");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = context;
        this.b = iconCache;
        this.c = httpClient;
        this.d = threading;
    }
}
