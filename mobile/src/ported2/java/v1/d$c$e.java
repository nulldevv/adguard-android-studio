package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$e extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$e(v3.e item) {
        super(0);
        this.e = item;
    }

    public final K3.b a() {
        v3.e item = this.e;
        Class type = K3.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        K3.c item2 = (K3.c) object;
        v3.e item3 = this.e;
        Class type2 = K3.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        K3.e item4 = (K3.e) object2;
        return new K3.b(item2, item4);
    }

    public Object invoke() {
        K3.b item = this.a();
        return item;
    }
}
