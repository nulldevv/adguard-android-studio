package J7;

/** NotFoundClasses.kt */
public final class K$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J7.K e;

    public K$d(J7.K item) {
        super(1);
        this.e = item;
    }

    public final J7.L a(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        J7.K item = this.e;
        J7.H item2 = J7.K.a(item);
        M7.m item3 = new M7.m(item2, fqName);
        return item3;
    }

    public Object invoke(Object object) {
        i8.c item = (i8.c) object;
        J7.L item2 = this.a(item);
        return item2;
    }
}
