package W7;

/** LazyJavaClassMemberScope.kt */
public final class g$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W7.g e;

    public g$d(W7.g item) {
        super(1);
        this.e = item;
    }

    public final java.util.Collection a(i8.f it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        W7.g item = this.e;
        return W7.g.T(item, it);
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
