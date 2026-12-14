package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$D1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$D1(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final J.m a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = t3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        t3.a item3 = (t3.a) object;
        y2.e item4 = this.i;
        Class type2 = u3.b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        u3.b item5 = (u3.b) object2;
        y2.e item6 = this.i;
        Class type3 = a3.c.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        a3.c item7 = (a3.c) object3;
        y2.e item8 = this.i;
        Class type4 = p2.M.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        p2.M item9 = (p2.M) object4;
        J.m item10 = new J.m(context, item3, item5, item7, item9);
        return item10;
    }

    public Object invoke() {
        J.m item = this.a();
        return item;
    }
}
