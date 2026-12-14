package s4;

/** RoutingActivity.kt */
public final class a$b extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public a$b(String text) {
        super(0);
        this.e = text;
    }

    public final m3.L a() {
        v3.d item = v3.d.a;
        Class type = m3.N.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.f((Object) kClass, (String) null);
        m3.N item2 = (m3.N) object;
        String text = this.e;
        return item2.b(text);
    }

    public Object invoke() {
        m3.L item = this.a();
        return item;
    }
}
