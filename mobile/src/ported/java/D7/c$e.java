package D7;

/** caches.kt */
public final class c$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D7.c$e e;

    static {
        D7.c$e item = new D7.c$e();
        e = item;
    }

    public c$e() {
        super(1);
    }

    public final D7.t a(Class it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return new D7.t(it);
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        D7.t item = this.a(type);
        return item;
    }
}
