package K7;

/** Annotations.kt */
public final class g$a {
    public static final K7.g$a a;
    public static final K7.g b;

    static {
        K7.g$a item = new K7.g$a();
        a = item;
        K7.g$a$a item2 = new K7.g$a$a();
        b = item2;
    }

    public g$a() {}

    public final K7.g a(java.util.List annotations) {
        kotlin.jvm.internal.p.g((Object) annotations, "annotations");
        boolean flag = annotations.isEmpty();
        if (!flag) {
            K7.h item = new K7.h(annotations);
            return item;
        }
        K7.g item2 = K7.g$a.b;
        return item2;
    }

    public final K7.g b() {
        return K7.g$a.b;
    }
}
