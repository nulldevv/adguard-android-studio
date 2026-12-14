package f7;

/** SetsJVM.kt */
public class W {
    public W() {}

    public static java.util.Set a(java.util.Set builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        g7.h item = (g7.h) builder;
        return item.b();
    }

    public static java.util.Set b() {
        g7.h item = new g7.h();
        return item;
    }

    public static java.util.Set c(Object object) {
        java.util.Set set = java.util.Collections.singleton(object);
        kotlin.jvm.internal.p.f((Object) set, "singleton(...)");
        return set;
    }
}
