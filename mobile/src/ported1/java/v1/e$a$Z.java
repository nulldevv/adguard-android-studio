package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$Z extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$Z(v3.e item) {
        super(0);
        this.e = item;
    }

    public final y2.f a() {
        v3.e item = this.e;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        m3.e item2 = (m3.e) object;
        y2.h item3 = new y2.h(item2, (y2.d) null, 2, (kotlin.jvm.internal.h) null);
        return item3;
    }

    public Object invoke() {
        y2.f item = this.a();
        return item;
    }
}
