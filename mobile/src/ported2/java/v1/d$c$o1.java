package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$o1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$o1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final Q3.b a() {
        v3.e item = this.e;
        Class type = D1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        D1.a item2 = (D1.a) object;
        String text = item2.d();
        String text2 = item2.b();
        return new Q3.b(text, text2);
    }

    public Object invoke() {
        Q3.b item = this.a();
        return item;
    }
}
