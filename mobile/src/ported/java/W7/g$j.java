package W7;

/** LazyJavaClassMemberScope.kt */
public final class g$j extends kotlin.jvm.internal.r implements t7.a {
    public final W7.g e;

    public g$j(W7.g item) {
        super(0);
        this.e = item;
    }

    public final java.util.Set a() {
        W7.g item = this.e;
        Z7.g item2 = W7.g.Q(item);
        java.util.Collection collection = item2.K();
        return f7.q.d1((Iterable) collection);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
