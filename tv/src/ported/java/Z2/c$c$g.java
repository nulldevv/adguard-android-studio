package Z2;

/** CommonRespawnConfigurator.kt */
public final class c$c$g extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public c$c$g(y2.e item) {
        super(0);
        this.e = item;
    }

    public final i3.a a() {
        y2.e item = this.e;
        Class type = q3.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        q3.h item2 = (q3.h) object;
        i3.b item3 = new i3.b(item2);
        return item3;
    }

    public Object invoke() {
        i3.a item = this.a();
        return item;
    }
}
