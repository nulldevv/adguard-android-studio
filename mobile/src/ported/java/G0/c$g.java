package G0;

/** NotificationManager.kt */
public final class c$g extends kotlin.jvm.internal.r implements t7.a {
    public final G0.c e;
    public final int i;
    public final boolean j;

    public c$g(G0.c item, int value, boolean flag) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        G0.c item = this.e;
        G0.c$g$c item2 = new G0.c$g$c(item);
        Object object = G0.c.B(item, (t7.a) item2);
        android.content.Context context = (android.content.Context) object;
        G0.c item3 = this.e;
        C3.a item4 = G0.c.C();
        G0.c$g$a item5 = G0.c$g$a.e;
        int value = this.i;
        boolean flag = this.j;
        G0.c$g$b item6 = new G0.c$g$b(value, flag, context);
        G0.c.G(item3, (C3.n) item4, (t7.a) item5, (t7.a) item6);
    }
}
