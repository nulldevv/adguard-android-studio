package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$x extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$x(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final I.a a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = t4.n.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        t4.n item3 = (t4.n) object;
        y2.e item4 = this.i;
        Class type2 = T2.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        T2.a item5 = (T2.a) object2;
        y2.e item6 = this.i;
        Class type3 = p2.M.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        p2.M item7 = (p2.M) object3;
        return new I.a(context, item3, item5, item7);
    }

    public Object invoke() {
        I.a item = this.a();
        return item;
    }
}
