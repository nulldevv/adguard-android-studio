package j7;

/** AbstractBinaryClassAnnotationAndConstantLoader.kt */
public final class a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final j7.a e;

    public a$d(j7.a item) {
        super(1);
        this.e = item;
    }

    public final j7.d a(j7.t kotlinClass) {
        kotlin.jvm.internal.p.f((Object) kotlinClass, "kotlinClass");
        j7.a item = this.e;
        return j7.a.B(item, kotlinClass);
    }

    public Object invoke(Object object) {
        j7.t item = (j7.t) object;
        j7.d item2 = this.a(item);
        return item2;
    }
}
