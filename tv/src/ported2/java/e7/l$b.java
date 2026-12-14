package e7;

/** LazyJavaStaticClassScope.kt */
public final class l$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final q7.f e;

    public l$b(q7.f item) {
        super(1);
        this.e = item;
    }

    public final java.util.Collection a(B7.h it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        q7.f item = this.e;
        Z6.d item2 = Z6.d.WHEN_GET_SUPER_MEMBERS;
        return it.c(item, (Z6.b) item2);
    }

    public Object invoke(Object object) {
        B7.h item = (B7.h) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
