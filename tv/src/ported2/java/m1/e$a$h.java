package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$h extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public e$a$h(y2.e item) {
        super(0);
        this.e = item;
    }

    public final b2.k a() {
        y2.e item = this.e;
        Class type = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        com.adguard.android.management.filtering.a item2 = (com.adguard.android.management.filtering.a) object;
        y2.e item3 = this.e;
        Class type2 = p2.M.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        p2.M item4 = (p2.M) object2;
        return new b2.k(item2, item4);
    }

    public Object invoke() {
        b2.k item = this.a();
        return item;
    }
}
