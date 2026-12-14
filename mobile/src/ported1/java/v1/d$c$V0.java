package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$V0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$V0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final E1.P a() {
        v3.e item = this.e;
        Class type = o4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        o4.b item2 = (o4.b) object;
        v3.e item3 = this.e;
        Class type2 = X3.c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        X3.c item4 = (X3.c) object2;
        v3.e item5 = this.e;
        Class type3 = q4.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        l4.c item6 = (l4.c) object3;
        E1.Q item7 = new E1.Q(item2, item4, item6);
        return item7;
    }

    public Object invoke() {
        E1.P item = this.a();
        return item;
    }
}
