package S7;

/** JavaNullabilityAnnotationSettings.kt */
public final class E$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final S7.E e;

    public E$a(S7.E item) {
        super(1);
        this.e = item;
    }

    public final Object a(i8.c item) {
        kotlin.jvm.internal.p.d((Object) item);
        S7.E item2 = this.e;
        java.util.Map map = item2.b();
        return i8.e.a(item, map);
    }

    public Object invoke(Object object) {
        i8.c item = (i8.c) object;
        return this.a(item);
    }
}
