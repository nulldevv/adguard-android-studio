package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$G extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public e$a$G(y2.e item) {
        super(0);
        this.e = item;
    }

    public final S1.a a() {
        y2.e item = this.e;
        Class type = U0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        U0.a item2 = (U0.a) object;
        S1.h item3 = new S1.h(item2);
        return item3;
    }

    public Object invoke() {
        S1.a item = this.a();
        return item;
    }
}
