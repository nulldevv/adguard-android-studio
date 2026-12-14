package b8;

/** AbstractBinaryClassAnnotationAndConstantLoader.kt */
public final class a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b8.a e;

    public a$d(b8.a item) {
        super(1);
        this.e = item;
    }

    public final b8.d a(b8.t kotlinClass) {
        kotlin.jvm.internal.p.g((Object) kotlinClass, "kotlinClass");
        b8.a item = this.e;
        return b8.a.B(item, kotlinClass);
    }

    public Object invoke(Object object) {
        b8.t item = (b8.t) object;
        b8.d item2 = this.a(item);
        return item2;
    }
}
