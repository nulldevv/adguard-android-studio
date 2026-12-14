package v3;

/** RoutingActivity.kt */
public final class a$b extends kotlin.jvm.internal.r implements B6.a {
    public final String e;

    public a$b(String text) {
        super(0);
        this.e = text;
    }

    public final p2.K a() {
        y2.d item = y2.d.a;
        Class type = p2.M.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.f((Object) kClass, (String) null);
        p2.M item2 = (p2.M) object;
        String text = this.e;
        return item2.b(text);
    }

    public Object invoke() {
        p2.K item = this.a();
        return item;
    }
}
