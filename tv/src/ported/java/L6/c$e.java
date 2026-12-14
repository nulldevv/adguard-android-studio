package L6;

/** caches.kt */
public final class c$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L6.c$e e;

    static {
        L6.c$e item = new L6.c$e();
        e = item;
    }

    public c$e() {
        super(1);
    }

    public final L6.t a(Class it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        return new L6.t(it);
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        L6.t item = this.a(type);
        return item;
    }
}
