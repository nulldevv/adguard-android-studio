package g2;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$d$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;

    public b$d$b$b(boolean flag) {
        super(1);
        this.e = flag;
    }

    public static void a(b item, j item2) {
        g2.b$d$b$b.c(item, item2);
    }

    private static final void c(b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.d();
        boolean flag = this.e;
        if (!flag) {
            int value = l.Rs;
            item2.h(value);
            g2.j item3 = new g2.j();
            item.e((d$b) item3);
            return;
        }
        int value2 = l.xf;
        item2.h(value2);
        g2.j item4 = new g2.j();
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
