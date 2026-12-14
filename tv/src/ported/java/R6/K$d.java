package R6;

/** NotFoundClasses.kt */
public final class K$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final R6.K e;

    public K$d(R6.K item) {
        super(1);
        this.e = item;
    }

    public final R6.L a(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        R6.K item = this.e;
        R6.H item2 = R6.K.a(item);
        U6.m item3 = new U6.m(item2, fqName);
        return item3;
    }

    public Object invoke(Object object) {
        q7.c item = (q7.c) object;
        R6.L item2 = this.a(item);
        return item2;
    }
}
