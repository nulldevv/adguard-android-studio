package f2;
import y4.d$b;
import y4.b;
import i5.d;
import f2.g0;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** TabFragment.kt */
public final class L$y$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final f2.L$y$b$a e;

    static {
        f2.L$y$b$a item = new f2.L$y$b$a();
        e = item;
    }

    public L$y$b$a() {
        super(1);
    }

    public static void a(b item, j item2) {
        f2.L$y$b$a.c(item, item2);
    }

    private static final void c(b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.d();
        int value = l.Qz;
        item2.h(value);
        g0 item3 = new g0();
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
