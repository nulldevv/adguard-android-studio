package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$g2 extends kotlin.jvm.internal.r implements t7.a {
    public final h4.c e;
    public final v3.e i;

    public d$c$g2(h4.c item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final h4.a a() {
        h4.c item = this.e;
        v3.e item2 = this.i;
        Class type = l4.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        l4.c item3 = (l4.c) object;
        v3.e item4 = this.i;
        Class type2 = e4.f.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        e4.f item5 = (e4.f) object2;
        v3.e item6 = this.i;
        Class type3 = m3.N.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        m3.N item7 = (m3.N) object3;
        h4.b item8 = new h4.b(item, item3, item5, item7);
        v3.e item9 = this.i;
        Class type4 = z1.d.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item9.b((Object) kClass4, (String) null);
        z1.d item10 = (z1.d) object4;
        java.util.Map map = item10.f();
        java.util.Set set = item10.g();
        v3.e item11 = this.i;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type3);
        Object object5 = item11.b((Object) kClass5, (String) null);
        m3.N item12 = (m3.N) object5;
        B1.f item13 = new B1.f((h4.a) item8, map, set, item12);
        return item13;
    }

    public Object invoke() {
        h4.a item = this.a();
        return item;
    }
}
