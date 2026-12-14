package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$j extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$j(y2.e item) {
        super(0);
        this.e = item;
    }

    public final M2.s a() {
        y2.e item = this.e;
        Class type = M2.u.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        M2.u item2 = (M2.u) object;
        y2.e item3 = this.e;
        Class type2 = M2.r.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        M2.r item4 = (M2.r) object2;
        y2.e item5 = this.e;
        Class type3 = M2.w.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        M2.w item6 = (M2.w) object3;
        y2.e item7 = this.e;
        Class type4 = p2.M.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        p2.M item8 = (p2.M) object4;
        y2.e item9 = this.e;
        Class type5 = N2.b.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        N2.d item10 = (N2.d) object5;
        M2.t item11 = new M2.t(item2, item4, item6, item8, item10);
        return item11;
    }

    public Object invoke() {
        M2.s item = this.a();
        return item;
    }
}
