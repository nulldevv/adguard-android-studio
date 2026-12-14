package B7;

/** SubstitutingScope.kt */
public final class m$a extends kotlin.jvm.internal.r implements B6.a {
    public final B7.m e;

    public m$a(B7.m item) {
        super(0);
        this.e = item;
    }

    public final java.util.Collection a() {
        B7.m item = this.e;
        B7.h item2 = B7.m.h(item);
        java.util.Collection collection = B7.k$a.a((B7.k) item2, (B7.d) null, (kotlin.jvm.functions.Function1) null, 3, (Object) null);
        return B7.m.i(item, collection);
    }

    public Object invoke() {
        java.util.Collection collection = this.a();
        return collection;
    }
}
