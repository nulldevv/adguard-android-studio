package a8;

/** signatureEnhancement.kt */
public final class l$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a8.l$b e;

    static {
        a8.l$b item = new a8.l$b();
        e = item;
    }

    public l$b() {
        super(1);
    }

    public final A8.G a(J7.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        J7.Y item = ((J7.a) it).e0();
        kotlin.jvm.internal.p.d((Object) item);
        A8.G item2 = ((J7.j0) item).getType();
        kotlin.jvm.internal.p.f((Object) item2, "getType(...)");
        return item2;
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        A8.G item2 = this.a(item);
        return item2;
    }
}
