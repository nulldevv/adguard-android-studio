package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$N extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$N(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final I0.a a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = t1.N.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        t1.N item3 = (t1.N) object;
        I0.b item4 = new I0.b(context, item3);
        return item4;
    }

    public Object invoke() {
        I0.a item = this.a();
        return item;
    }
}
