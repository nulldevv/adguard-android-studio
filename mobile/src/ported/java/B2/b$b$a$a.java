package B2;

/** RelatedToUsageAccessExtensions.kt */
public final class b$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public b$b$a$a(int value) {
        super(1);
        this.e = value;
    }

    public static void a(y4.b item, D4.j item2) {
        B2.b$b$a$a.c(item, item2);
    }

    private static final void c(y4.b dialog, D4.j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(D4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        i5.d item2 = item.d();
        int value = this.e;
        item2.h(value);
        B2.d item3 = new B2.d();
        item.e((y4.d$b) item3);
    }

    public Object invoke(Object object) {
        D4.e item = (D4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
