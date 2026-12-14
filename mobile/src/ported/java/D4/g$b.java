package D4;

/** Buttons.kt */
public final class g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;

    public g$b(t7.a item) {
        super(1);
        this.e = item;
    }

    public static void a(t7.a item, y4.b item2, D4.j item3) {
        D4.g$b.c(item, item2, item3);
    }

    private static final void c(t7.a item, y4.b dialog, D4.j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$block");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        item.invoke();
        ((y4.d) dialog).dismiss();
    }

    public final void b(D4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        i5.d item2 = item.d();
        int value = D4.g.b();
        item2.h(value);
        t7.a item3 = this.e;
        D4.h item4 = new D4.h(item3);
        item.e((y4.d$b) item4);
    }

    public Object invoke(Object object) {
        D4.e item = (D4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
