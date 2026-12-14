package Q6;

/** JvmBuiltInsCustomizer.kt */
public final class i$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final q7.f e;

    public i$h(q7.f item) {
        super(1);
        this.e = item;
    }

    public final java.util.Collection a(B7.h it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        q7.f item = this.e;
        Z6.d item2 = Z6.d.FROM_BUILTINS;
        return it.a(item, (Z6.b) item2);
    }

    public Object invoke(Object object) {
        B7.h item = (B7.h) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
