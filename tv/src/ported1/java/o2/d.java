package o2;

/** KitHttpClient.kt */
public final class d {
    private d() {}

    public static final T2.a a(T2.i executor) {
        kotlin.jvm.internal.p.f((Object) executor, "executor");
        F2.q item = F2.q.a;
        Class type = U2.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item2 = item.b(kClass);
        o2.d$a item3 = new o2.d$a(item2);
        U2.a item4 = new U2.a(executor, (kotlin.jvm.functions.Function1) item3);
        return item4;
    }
}
