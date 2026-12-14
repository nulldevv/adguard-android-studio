package E4;

/** ActButtons.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;

    public b$b(t7.a item) {
        super(1);
        this.e = item;
    }

    public static void a(t7.a item, y4.p item2, D4.j item3) {
        E4.b$b.c(item, item2, item3);
    }

    public static final void c(t7.a item, y4.p dialog, D4.j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$block");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        item.invoke();
        ((y4.d) dialog).dismiss();
    }

    public final void b(E4.i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        i5.d item2 = item.c();
        int value = E4.b.b();
        item2.h(value);
        t7.a item3 = this.e;
        E4.c item4 = new E4.c(item3);
        item.d((y4.d$b) item4);
    }

    public Object invoke(Object object) {
        E4.i item = (E4.i) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
