package i7;

/** signatureEnhancement.kt */
public final class l$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final R6.k0 e;

    public l$d(R6.k0 item) {
        super(1);
        this.e = item;
    }

    public final I7.G a(R6.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        java.util.List list = ((R6.a) it).i();
        R6.k0 item = this.e;
        int value = item.f();
        Object object = list.get(value);
        R6.k0 item2 = (R6.k0) object;
        I7.G item3 = ((R6.j0) item2).getType();
        kotlin.jvm.internal.p.e((Object) item3, "getType(...)");
        return item3;
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        I7.G item2 = this.a(item);
        return item2;
    }
}
