package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$t0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$t0(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final R1.b a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = U0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        U0.a item3 = (U0.a) object;
        y2.e item4 = this.i;
        Class type2 = s1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        s1.a item5 = (s1.a) object2;
        y2.e item6 = this.i;
        Class type3 = B4.f.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        B4.f item7 = (B4.f) object3;
        y2.e item8 = this.i;
        Class type4 = T1.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        T1.a item9 = (T1.a) object4;
        y2.e item10 = this.i;
        Class type5 = p2.e.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        p2.e item11 = (p2.e) object5;
        R1.b item12 = new R1.b(context, item3, item5, item7, item9, item11);
        return item12;
    }

    public Object invoke() {
        R1.b item = this.a();
        return item;
    }
}
