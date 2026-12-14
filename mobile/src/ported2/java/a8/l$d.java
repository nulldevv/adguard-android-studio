package a8;

/** signatureEnhancement.kt */
public final class l$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J7.k0 e;

    public l$d(J7.k0 item) {
        super(1);
        this.e = item;
    }

    public final A8.G a(J7.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.util.List list = ((J7.a) it).i();
        J7.k0 item = this.e;
        int value = item.f();
        Object object = list.get(value);
        J7.k0 item2 = (J7.k0) object;
        A8.G item3 = ((J7.j0) item2).getType();
        kotlin.jvm.internal.p.f((Object) item3, "getType(...)");
        return item3;
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        A8.G item2 = this.a(item);
        return item2;
    }
}
