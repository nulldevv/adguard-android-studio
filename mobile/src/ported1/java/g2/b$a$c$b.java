package g2;
import y4.d$b;
import y4.b;
import g2.d;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$a$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final g2.b$a$c$b e;

    static {
        g2.b$a$c$b item = new g2.b$a$c$b();
        e = item;
    }

    public b$a$c$b() {
        super(1);
    }

    public static void a(b item, j item2) {
        g2.b$a$c$b.c(item, item2);
    }

    private static final void c(b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        i5.d item2 = item.d();
        int value = l.xf;
        item2.h(value);
        d item3 = new d();
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
