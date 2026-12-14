package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$w0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$w0(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final l1.a$a a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = T0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        T0.a item3 = (T0.a) object;
        y2.e item4 = this.i;
        Class type2 = p2.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        p2.e item5 = (p2.e) object2;
        return new l1.a$a(context, item3, item5);
    }

    public Object invoke() {
        l1.a$a item = this.a();
        return item;
    }
}
