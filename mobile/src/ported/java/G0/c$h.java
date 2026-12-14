package G0;

/** NotificationManager.kt */
public final class c$h extends kotlin.jvm.internal.r implements t7.a {
    public final G0.c e;
    public final boolean i;
    public final CharSequence j;

    public c$h(G0.c item, boolean flag, CharSequence charSequence) {
        super(0);
        this.e = item;
        this.i = flag;
        this.j = charSequence;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        G0.c item = this.e;
        G0.c$h$c item2 = new G0.c$h$c(item);
        Object object = G0.c.B(item, (t7.a) item2);
        android.content.Context context = (android.content.Context) object;
        G0.c item3 = this.e;
        C3.a item4 = G0.c.C();
        G0.c$h$a item5 = G0.c$h$a.e;
        boolean flag = this.i;
        CharSequence charSequence = this.j;
        G0.c$h$b item6 = new G0.c$h$b(flag, charSequence, context);
        G0.c.G(item3, (C3.n) item4, (t7.a) item5, (t7.a) item6);
    }
}
