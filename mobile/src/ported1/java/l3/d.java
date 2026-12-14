package l3;

/** KitHttpClient.kt */
public final class d {
    private d() {}

    public static final Q3.a a(Q3.i executor) {
        kotlin.jvm.internal.p.g((Object) executor, "executor");
        C3.q item = C3.q.a;
        Class type = R3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item2 = item.b(kClass);
        l3.d$a item3 = new l3.d$a(item2);
        R3.a item4 = new R3.a(executor, (kotlin.jvm.functions.Function1) item3);
        return item4;
    }
}
