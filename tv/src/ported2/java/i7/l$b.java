package i7;

/** signatureEnhancement.kt */
public final class l$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final i7.l$b e;

    static {
        i7.l$b item = new i7.l$b();
        e = item;
    }

    public l$b() {
        super(1);
    }

    public final I7.G a(R6.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        R6.Y item = ((R6.a) it).h0();
        kotlin.jvm.internal.p.c((Object) item);
        I7.G item2 = ((R6.j0) item).getType();
        kotlin.jvm.internal.p.e((Object) item2, "getType(...)");
        return item2;
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        I7.G item2 = this.a(item);
        return item2;
    }
}
