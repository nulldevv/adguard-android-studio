package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$s0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$s0(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final T1.a a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = s1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        s1.a item3 = (s1.a) object;
        return new T1.a(context, item3);
    }

    public Object invoke() {
        T1.a item = this.a();
        return item;
    }
}
