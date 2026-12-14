package B0;

/** NotificationManager.kt */
public final class c$h extends kotlin.jvm.internal.r implements B6.a {
    public final B0.c e;
    public final boolean i;
    public final CharSequence j;

    public c$h(B0.c item, boolean flag, CharSequence charSequence) {
        super(0);
        this.e = item;
        this.i = flag;
        this.j = charSequence;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        B0.c item = this.e;
        B0.c$h$c item2 = new B0.c$h$c(item);
        Object object = B0.c.B(item, (B6.a) item2);
        android.content.Context context = (android.content.Context) object;
        B0.c item3 = this.e;
        F2.a item4 = B0.c.C();
        B0.c$h$a item5 = B0.c$h$a.e;
        boolean flag = this.i;
        CharSequence charSequence = this.j;
        B0.c$h$b item6 = new B0.c$h$b(flag, charSequence, context);
        B0.c.G(item3, (F2.n) item4, (B6.a) item5, (B6.a) item6);
    }
}
