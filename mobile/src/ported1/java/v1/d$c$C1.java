package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$C1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$C1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final M.g a() {
        v3.e item = this.e;
        Class type = r4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        r4.b item2 = (r4.b) object;
        v3.e item3 = this.e;
        Class type2 = X3.c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        X3.c item4 = (X3.c) object2;
        M.h item5 = new M.h(item2, item4);
        return item5;
    }

    public Object invoke() {
        M.g item = this.a();
        return item;
    }
}
