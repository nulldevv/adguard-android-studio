package e7;

/** LazyJavaStaticClassScope.kt */
public final class l$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final e7.l$c e;

    static {
        e7.l$c item = new e7.l$c();
        e = item;
    }

    public l$c() {
        super(1);
    }

    public final java.util.Collection a(B7.h it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        java.util.Set set = it.d();
        return set;
    }

    public Object invoke(Object object) {
        B7.h item = (B7.h) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
