package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$J extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$J(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final D0.c a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = s1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        s1.a item3 = (s1.a) object;
        y2.e item4 = this.i;
        Class type2 = p2.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        p2.e item5 = (p2.e) object2;
        y2.e item6 = this.i;
        Class type3 = U0.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        U0.a item7 = (U0.a) object3;
        y2.e item8 = this.i;
        Class type4 = D0.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        D0.a item9 = (D0.a) object4;
        D0.c item10 = new D0.c(context, item3, item5, item7, item9);
        return item10;
    }

    public Object invoke() {
        D0.c item = this.a();
        return item;
    }
}
