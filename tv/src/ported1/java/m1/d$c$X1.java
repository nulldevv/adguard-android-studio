package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$X1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$X1(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final k.b a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = B0.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        B0.c item3 = (B0.c) object;
        y2.e item4 = this.i;
        Class type2 = t1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        t1.a item5 = (t1.a) object2;
        y2.e item6 = this.i;
        Class type3 = p2.M.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        p2.M item7 = (p2.M) object3;
        k.c item8 = new k.c(context, item3, item5, item7);
        return item8;
    }

    public Object invoke() {
        k.b item = this.a();
        return item;
    }
}
