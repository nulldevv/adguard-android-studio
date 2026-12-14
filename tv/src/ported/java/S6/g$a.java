package S6;

/** Annotations.kt */
public final class g$a {
    public static final S6.g$a a;
    public static final S6.g b;

    static {
        S6.g$a item = new S6.g$a();
        a = item;
        S6.g$a$a item2 = new S6.g$a$a();
        b = item2;
    }

    public g$a() {}

    public final S6.g a(java.util.List annotations) {
        kotlin.jvm.internal.p.f((Object) annotations, "annotations");
        boolean flag = annotations.isEmpty();
        if (!flag) {
            S6.h item = new S6.h(annotations);
            return item;
        }
        S6.g item2 = S6.g$a.b;
        return item2;
    }

    public final S6.g b() {
        return S6.g$a.b;
    }
}
