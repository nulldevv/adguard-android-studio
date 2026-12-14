package B0;

/** NotificationManager.kt */
public final class c$g extends kotlin.jvm.internal.r implements B6.a {
    public final B0.c e;
    public final int i;
    public final boolean j;

    public c$g(B0.c item, int value, boolean flag) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        B0.c item = this.e;
        B0.c$g$c item2 = new B0.c$g$c(item);
        Object object = B0.c.B(item, (B6.a) item2);
        android.content.Context context = (android.content.Context) object;
        B0.c item3 = this.e;
        F2.a item4 = B0.c.C();
        B0.c$g$a item5 = B0.c$g$a.e;
        int value = this.i;
        boolean flag = this.j;
        B0.c$g$b item6 = new B0.c$g$b(value, flag, context);
        B0.c.G(item3, (F2.n) item4, (B6.a) item5, (B6.a) item6);
    }
}
