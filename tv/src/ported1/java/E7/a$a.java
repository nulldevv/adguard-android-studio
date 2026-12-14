package E7;

/** AbstractDeserializedPackageFragmentProvider.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E7.a e;

    public a$a(E7.a item) {
        super(1);
        this.e = item;
    }

    public final R6.L a(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        E7.a item = this.e;
        E7.o item2 = item.d(fqName);
        if (item2 == null) {
            return null;
        }
        E7.a item3 = this.e;
        E7.k item4 = item3.e();
        item2.I0(item4);
        return item2;
    }

    public Object invoke(Object object) {
        q7.c item = (q7.c) object;
        R6.L item2 = this.a(item);
        return item2;
    }
}
