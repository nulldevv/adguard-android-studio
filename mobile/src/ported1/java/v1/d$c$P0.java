package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$P0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;
    public final v1.d i;

    public d$c$P0(v3.e item, v1.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final E1.B a() {
        v3.e item = this.e;
        Class type = o4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        o4.b item2 = (o4.b) object;
        v1.d item3 = this.i;
        v3.e item4 = this.e;
        o4.b item5 = v1.d.D(item3, item4, "encrypted-certificates");
        v3.e item6 = this.e;
        Class type2 = X3.c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item6.b((Object) kClass2, (String) null);
        X3.c item7 = (X3.c) object2;
        E1.C item8 = new E1.C(item2, item5, item7);
        return item8;
    }

    public Object invoke() {
        E1.B item = this.a();
        return item;
    }
}
