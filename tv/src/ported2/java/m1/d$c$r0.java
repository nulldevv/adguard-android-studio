package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$r0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$r0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final Q3.b a() {
        y2.e item = this.e;
        Class type = B0.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        B0.c item2 = (B0.c) object;
        y2.e item3 = this.e;
        Class type2 = F.x.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        F.x item4 = (F.x) object2;
        y2.e item5 = this.e;
        Class type3 = R1.b.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        R1.b item6 = (R1.b) object3;
        y2.e item7 = this.e;
        Class type4 = p2.e.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        p2.e item8 = (p2.e) object4;
        y2.e item9 = this.e;
        Class type5 = S1.a.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        S1.a item10 = (S1.a) object5;
        R1.e item11 = new R1.e(item2, item4, item6, item8, item10);
        return item11;
    }

    public Object invoke() {
        Q3.b item = this.a();
        return item;
    }
}
