package N4;

/** SwipeHandlers.kt */
public final class d0$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N4.d0 e;

    public d0$a(N4.d0 item) {
        super(1);
        this.e = item;
    }

    public final Integer a(N4.S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        N4.d0 item2 = this.e;
        int value = N4.d0.k(item2);
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        N4.S item = (N4.S) object;
        Integer integer = this.a(item);
        return integer;
    }
}
