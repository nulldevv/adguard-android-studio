package W3;

/** CommonRespawnConfigurator.kt */
public final class c$c$g extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public c$c$g(v3.e item) {
        super(0);
        this.e = item;
    }

    public final f4.a a() {
        v3.e item = this.e;
        Class type = n4.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        n4.h item2 = (n4.h) object;
        f4.b item3 = new f4.b(item2);
        return item3;
    }

    public Object invoke() {
        f4.a item = this.a();
        return item;
    }
}
