package n6;

/** SetsJVM.kt */
public class W {
    public W() {}

    public static java.util.Set a(java.util.Set builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        o6.h item = (o6.h) builder;
        return item.b();
    }

    public static java.util.Set b() {
        o6.h item = new o6.h();
        return item;
    }

    public static java.util.Set c(Object object) {
        java.util.Set set = java.util.Collections.singleton(object);
        kotlin.jvm.internal.p.e((Object) set, "singleton(...)");
        return set;
    }
}
