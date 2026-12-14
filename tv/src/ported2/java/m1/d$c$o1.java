package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$o1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$o1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final T2.b a() {
        y2.e item = this.e;
        Class type = s1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        s1.a item2 = (s1.a) object;
        String text = item2.d();
        String text2 = item2.b();
        return new T2.b(text, text2);
    }

    public Object invoke() {
        T2.b item = this.a();
        return item;
    }
}
