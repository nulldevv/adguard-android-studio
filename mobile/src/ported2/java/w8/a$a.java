package w8;

/** AbstractDeserializedPackageFragmentProvider.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final w8.a e;

    public a$a(w8.a item) {
        super(1);
        this.e = item;
    }

    public final J7.L a(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        w8.a item = this.e;
        w8.o item2 = item.d(fqName);
        if (item2 == null) {
            return null;
        }
        w8.a item3 = this.e;
        w8.k item4 = item3.e();
        item2.I0(item4);
        return item2;
    }

    public Object invoke(Object object) {
        i8.c item = (i8.c) object;
        J7.L item2 = this.a(item);
        return item2;
    }
}
