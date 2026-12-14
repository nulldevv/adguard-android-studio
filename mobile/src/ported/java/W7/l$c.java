package W7;

/** LazyJavaStaticClassScope.kt */
public final class l$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final W7.l$c e;

    static {
        W7.l$c item = new W7.l$c();
        e = item;
    }

    public l$c() {
        super(1);
    }

    public final java.util.Collection a(t8.h it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.util.Set set = it.d();
        return set;
    }

    public Object invoke(Object object) {
        t8.h item = (t8.h) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
