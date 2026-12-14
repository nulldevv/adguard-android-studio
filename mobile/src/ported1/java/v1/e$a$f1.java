package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$f1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$f1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final c5.r a() {
        v3.e item = this.e;
        Class type = s2.p.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        s2.p item2 = (s2.p) object;
        return item2.e();
    }

    public Object invoke() {
        c5.r item = this.a();
        return item;
    }
}
