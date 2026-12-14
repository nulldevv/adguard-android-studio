package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$Q0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$Q0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final V2.k a() {
        v3.e item = this.e;
        Class type = G.m.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        G.m item2 = (G.m) object;
        v3.e item3 = this.e;
        Class type2 = h.l.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        h.l item4 = (h.l) object2;
        v3.e item5 = this.e;
        Class type3 = z1.d.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        z1.d item6 = (z1.d) object3;
        return new V2.k(item2, item4, item6);
    }

    public Object invoke() {
        V2.k item = this.a();
        return item;
    }
}
