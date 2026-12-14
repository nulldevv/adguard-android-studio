package v7;

/** CapturedTypeConstructor.kt */
public final class d$a extends kotlin.jvm.internal.r implements B6.a {
    public final I7.l0 e;

    public d$a(I7.l0 item) {
        super(0);
        this.e = item;
    }

    public final I7.G a() {
        I7.l0 item = this.e;
        I7.G item2 = item.getType();
        kotlin.jvm.internal.p.e((Object) item2, "getType(...)");
        return item2;
    }

    public Object invoke() {
        I7.G item = this.a();
        return item;
    }
}
