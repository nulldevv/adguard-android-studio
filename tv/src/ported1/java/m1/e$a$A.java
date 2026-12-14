package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$A extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public e$a$A(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final b2.A a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = p2.M.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        p2.M item3 = (p2.M) object;
        return new b2.A(context, item3);
    }

    public Object invoke() {
        b2.A item = this.a();
        return item;
    }
}
