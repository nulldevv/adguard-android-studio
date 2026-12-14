package a7;

/** JavaNullabilityAnnotationSettings.kt */
public final class E$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a7.E e;

    public E$a(a7.E item) {
        super(1);
        this.e = item;
    }

    public final Object a(q7.c item) {
        kotlin.jvm.internal.p.c((Object) item);
        a7.E item2 = this.e;
        java.util.Map map = item2.b();
        return q7.e.a(item, map);
    }

    public Object invoke(Object object) {
        q7.c item = (q7.c) object;
        return this.a(item);
    }
}
