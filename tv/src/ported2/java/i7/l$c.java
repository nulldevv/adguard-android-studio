package i7;

/** signatureEnhancement.kt */
public final class l$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final i7.l$c e;

    static {
        i7.l$c item = new i7.l$c();
        e = item;
    }

    public l$c() {
        super(1);
    }

    public final I7.G a(R6.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        I7.G item = ((R6.a) it).getReturnType();
        kotlin.jvm.internal.p.c((Object) item);
        return item;
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        I7.G item2 = this.a(item);
        return item2;
    }
}
