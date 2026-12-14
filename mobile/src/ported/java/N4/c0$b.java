package N4;

/** SwipeHandlers.kt */
public final class c0$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N4.c0 e;

    public c0$b(N4.c0 item) {
        super(1);
        this.e = item;
    }

    public final R4.h$a a(N4.S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        N4.c0 item2 = this.e;
        android.graphics.drawable.Drawable drawable = N4.c0.l(item2);
        return new R4.h$a(drawable);
    }

    public Object invoke(Object object) {
        N4.S item = (N4.S) object;
        R4.h$a item2 = this.a(item);
        return item2;
    }
}
