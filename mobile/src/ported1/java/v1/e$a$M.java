package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$M extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$M(v3.e item) {
        super(0);
        this.e = item;
    }

    public final o2.s a() {
        v3.e item = this.e;
        Class type = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        com.adguard.android.management.filtering.a item2 = (com.adguard.android.management.filtering.a) object;
        v3.e item3 = this.e;
        Class type2 = C.d.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        C.d item4 = (C.d) object2;
        v3.e item5 = this.e;
        Class type3 = K0.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        K0.a item6 = (K0.a) object3;
        return new o2.s(item2, item4, item6);
    }

    public Object invoke() {
        o2.s item = this.a();
        return item;
    }
}
