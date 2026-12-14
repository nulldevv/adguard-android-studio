package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$W extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$W(v3.e item) {
        super(0);
        this.e = item;
    }

    public final o2.r a() {
        v3.e item = this.e;
        Class type = C.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        C.d item2 = (C.d) object;
        v3.e item3 = this.e;
        Class type2 = K0.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        K0.a item4 = (K0.a) object2;
        v3.e item5 = this.e;
        Class type3 = F5.f.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        F5.f item6 = (F5.f) object3;
        return new o2.r(item2, item4, item6);
    }

    public Object invoke() {
        o2.r item = this.a();
        return item;
    }
}
