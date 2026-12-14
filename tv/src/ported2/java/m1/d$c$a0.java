package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$a0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$a0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final S0.a a() {
        y2.e item = this.e;
        Class type = t1.P.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t1.P item2 = (t1.P) object;
        y2.e item3 = this.e;
        Class type2 = U0.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        U0.a item4 = (U0.a) object2;
        y2.e item5 = this.e;
        Class type3 = S0.b.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        S0.b item6 = (S0.b) object3;
        y2.e item7 = this.e;
        Class type4 = p2.e.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        p2.e item8 = (p2.e) object4;
        y2.e item9 = this.e;
        Class type5 = p2.M.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        p2.M item10 = (p2.M) object5;
        S0.d item11 = new S0.d(item2, item4, item6, item8, item10);
        return item11;
    }

    public Object invoke() {
        S0.a item = this.a();
        return item;
    }
}
