package W7;

/** LazyJavaStaticClassScope.kt */
public final class l$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i8.f e;

    public l$b(i8.f item) {
        super(1);
        this.e = item;
    }

    public final java.util.Collection a(t8.h it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        i8.f item = this.e;
        R7.d item2 = R7.d.WHEN_GET_SUPER_MEMBERS;
        return it.a(item, (R7.b) item2);
    }

    public Object invoke(Object object) {
        t8.h item = (t8.h) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
