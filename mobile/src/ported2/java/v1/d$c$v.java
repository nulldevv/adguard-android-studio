package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$v extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$v(v3.e item) {
        super(0);
        this.e = item;
    }

    public final v2.z a() {
        v3.e item = this.e;
        Class type = Q3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        Q3.a item2 = (Q3.a) object;
        v3.e item3 = this.e;
        Class type2 = X3.c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        X3.c item4 = (X3.c) object2;
        v2.h item5 = new v2.h(item2, item4);
        return item5;
    }

    public Object invoke() {
        v2.z item = this.a();
        return item;
    }
}
