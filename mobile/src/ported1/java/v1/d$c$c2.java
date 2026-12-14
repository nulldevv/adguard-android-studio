package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$c2 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$c2(v3.e item) {
        super(0);
        this.e = item;
    }

    public final F3.h a() {
        v3.e item = this.e;
        Class type = F3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (F3.h) object;
    }

    public Object invoke() {
        F3.h item = this.a();
        return item;
    }
}
