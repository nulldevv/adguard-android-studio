package w8;

/** DeserializedPackageFragmentImpl.kt */
public final class p$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final w8.p e;

    public p$a(w8.p item) {
        super(1);
        this.e = item;
    }

    public final J7.b0 a(i8.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        w8.p item = this.e;
        y8.f item2 = w8.p.J0(item);
        if (item2 == null) {
            J7.b0 item3 = J7.b0.a;
            kotlin.jvm.internal.p.f((Object) item3, "NO_SOURCE");
            return item3;
        }
        return item2;
    }

    public Object invoke(Object object) {
        i8.b item = (i8.b) object;
        J7.b0 item2 = this.a(item);
        return item2;
    }
}
