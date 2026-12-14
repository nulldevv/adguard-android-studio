package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$A0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$A0(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final H0.g a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = B0.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        B0.c item3 = (B0.c) object;
        y2.e item4 = this.i;
        Class type2 = d1.c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        d1.c item5 = (d1.c) object2;
        y2.e item6 = this.i;
        Class type3 = M2.s.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        M2.s item7 = (M2.s) object3;
        y2.e item8 = this.i;
        Class type4 = Q1.h.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        Q1.h item9 = (Q1.h) object4;
        y2.e item10 = this.i;
        Class type5 = p2.M.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        p2.M item11 = (p2.M) object5;
        H0.h item12 = new H0.h(context, item3, item5, item7, item9, item11);
        return item12;
    }

    public Object invoke() {
        H0.g item = this.a();
        return item;
    }
}
