package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$h extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$h(v3.e item) {
        super(0);
        this.e = item;
    }

    public final K3.c a() {
        v3.e item = this.e;
        Class type = B.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        K3.g item2 = (K3.g) object;
        v3.e item3 = this.e;
        Class type2 = B.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        K3.g item4 = (K3.g) object2;
        return new K3.c((K3.g) null, item2, item4, 5);
    }

    public Object invoke() {
        K3.c item = this.a();
        return item;
    }
}
