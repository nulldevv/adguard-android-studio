package W7;

/** LazyJavaClassMemberScope.kt */
public final class g$k$a extends kotlin.jvm.internal.r implements t7.a {
    public final W7.g e;

    public g$k$a(W7.g item) {
        super(0);
        this.e = item;
    }

    public final java.util.Set a() {
        W7.g item = this.e;
        java.util.Set set = ((W7.j) item).b();
        W7.g item2 = this.e;
        java.util.Set set2 = ((W7.j) item2).d();
        return f7.V.l(set, (Iterable) set2);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
