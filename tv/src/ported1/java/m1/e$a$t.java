package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$t extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public e$a$t(y2.e item) {
        super(0);
        this.e = item;
    }

    public final b2.v a() {
        y2.e item = this.e;
        Class type = w.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        w.b item2 = (w.b) object;
        y2.e item3 = this.e;
        Class type2 = p2.M.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        p2.M item4 = (p2.M) object2;
        return new b2.v(item2, item4);
    }

    public Object invoke() {
        b2.v item = this.a();
        return item;
    }
}
