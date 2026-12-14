package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$g2 extends kotlin.jvm.internal.r implements B6.a {
    public final k3.c e;
    public final y2.e i;

    public d$c$g2(k3.c item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final k3.a a() {
        k3.c item = this.e;
        y2.e item2 = this.i;
        Class type = o3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        o3.a item3 = (o3.a) object;
        y2.e item4 = this.i;
        Class type2 = h3.f.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        h3.f item5 = (h3.f) object2;
        y2.e item6 = this.i;
        Class type3 = p2.M.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        p2.M item7 = (p2.M) object3;
        k3.b item8 = new k3.b(item, item3, item5, item7);
        y2.e item9 = this.i;
        Class type4 = o1.d.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item9.b((Object) kClass4, (String) null);
        o1.d item10 = (o1.d) object4;
        java.util.Map map = item10.e();
        java.util.Set set = item10.f();
        y2.e item11 = this.i;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type3);
        Object object5 = item11.b((Object) kClass5, (String) null);
        p2.M item12 = (p2.M) object5;
        q1.f item13 = new q1.f((k3.a) item8, map, set, item12);
        return item13;
    }

    public Object invoke() {
        k3.a item = this.a();
        return item;
    }
}
