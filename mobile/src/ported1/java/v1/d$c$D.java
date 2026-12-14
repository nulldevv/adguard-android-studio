package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$D extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$D(v3.e item) {
        super(0);
        this.e = item;
    }

    public final h.g a() {
        v3.e item = this.e;
        Class type = h.k.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        h.k item2 = (h.k) object;
        v3.e item3 = this.e;
        Class type2 = a1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        a1.a item4 = (a1.a) object2;
        h.h item5 = new h.h(item2, item4);
        return item5;
    }

    public Object invoke() {
        h.g item = this.a();
        return item;
    }
}
