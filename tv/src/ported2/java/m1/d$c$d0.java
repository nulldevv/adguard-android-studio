package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$d0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$d0(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final T0.a a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = t1.S.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        t1.S item3 = (t1.S) object;
        T0.b item4 = new T0.b(context, item3);
        return item4;
    }

    public Object invoke() {
        T0.a item = this.a();
        return item;
    }
}
