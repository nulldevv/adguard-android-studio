package N4;

/** SwipeHandlers.kt */
public final class c0$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N4.c0 e;

    public c0$a(N4.c0 item) {
        super(1);
        this.e = item;
    }

    public final Integer a(N4.S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        N4.c0 item2 = this.e;
        int value = N4.c0.k(item2);
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        N4.S item = (N4.S) object;
        Integer integer = this.a(item);
        return integer;
    }
}
