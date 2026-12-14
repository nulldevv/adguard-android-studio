package w2;
import y4.p;
import y4.d$b;
import w2.n;
import i5.d;
import e7.E;
import e.l;
import E4.i;
import D4.j;

/** RelatedToLicenseExtensions.kt */
public final class i$b$b$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final w2.i$b$b$b$a e;

    static {
        w2.i$b$b$b$a item = new w2.i$b$b$b$a();
        e = item;
    }

    public i$b$b$b$a() {
        super(1);
    }

    public static void a(p item, j item2) {
        w2.i$b$b$b$a.c(item, item2);
    }

    private static final void c(p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.x5;
        item2.h(value);
        n item3 = new n();
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
