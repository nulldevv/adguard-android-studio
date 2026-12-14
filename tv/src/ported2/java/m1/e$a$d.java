package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$d extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public e$a$d(y2.e item) {
        super(0);
        this.e = item;
    }

    public final b2.g a() {
        y2.e item = this.e;
        Class type = s1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        s1.h item2 = (s1.h) object;
        return new b2.g(item2);
    }

    public Object invoke() {
        b2.g item = this.a();
        return item;
    }
}
