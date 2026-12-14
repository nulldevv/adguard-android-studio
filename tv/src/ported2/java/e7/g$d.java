package e7;

/** LazyJavaClassMemberScope.kt */
public final class g$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final e7.g e;

    public g$d(e7.g item) {
        super(1);
        this.e = item;
    }

    public final java.util.Collection a(q7.f it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        e7.g item = this.e;
        return e7.g.T(item, it);
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
