package e7;

/** LazyJavaClassMemberScope.kt */
public final class g$k$a extends kotlin.jvm.internal.r implements B6.a {
    public final e7.g e;

    public g$k$a(e7.g item) {
        super(0);
        this.e = item;
    }

    public final java.util.Set a() {
        e7.g item = this.e;
        java.util.Set set = ((e7.j) item).b();
        e7.g item2 = this.e;
        java.util.Set set2 = ((e7.j) item2).d();
        return n6.V.l(set, (Iterable) set2);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
