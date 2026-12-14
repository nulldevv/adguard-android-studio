package e7;

/** LazyJavaClassMemberScope.kt */
public final class g$j extends kotlin.jvm.internal.r implements B6.a {
    public final e7.g e;

    public g$j(e7.g item) {
        super(0);
        this.e = item;
    }

    public final java.util.Set a() {
        e7.g item = this.e;
        h7.g item2 = e7.g.Q(item);
        java.util.Collection collection = item2.K();
        return n6.q.d1((Iterable) collection);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
