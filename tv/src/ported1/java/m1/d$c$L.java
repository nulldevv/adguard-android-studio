package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$L extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$L(y2.e item) {
        super(0);
        this.e = item;
    }

    public final D.b a() {
        y2.e item = this.e;
        Class type = t1.p.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t1.p item2 = (t1.p) object;
        y2.e item3 = this.e;
        Class type2 = h.d.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        h.d item4 = (h.d) object2;
        y2.e item5 = this.e;
        Class type3 = p2.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        p2.e item6 = (p2.e) object3;
        y2.e item7 = this.e;
        Class type4 = a3.c.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        a3.c item8 = (a3.c) object4;
        y2.e item9 = this.e;
        Class type5 = p2.M.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        p2.M item10 = (p2.M) object5;
        D.b item11 = new D.b(item2, item4, item6, item8, item10);
        return item11;
    }

    public Object invoke() {
        D.b item = this.a();
        return item;
    }
}
