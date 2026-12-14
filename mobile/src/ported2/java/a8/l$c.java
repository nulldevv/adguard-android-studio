package a8;

/** signatureEnhancement.kt */
public final class l$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a8.l$c e;

    static {
        a8.l$c item = new a8.l$c();
        e = item;
    }

    public l$c() {
        super(1);
    }

    public final A8.G a(J7.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        A8.G item = ((J7.a) it).getReturnType();
        kotlin.jvm.internal.p.d((Object) item);
        return item;
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        A8.G item2 = this.a(item);
        return item2;
    }
}
