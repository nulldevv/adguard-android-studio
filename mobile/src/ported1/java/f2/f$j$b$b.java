package f2;
import y4.d$b;
import y4.b;
import i5.d;
import f2.i;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** BrowserHomeFragment.kt */
public final class f$j$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final f2.f$j$b$b e;

    static {
        f2.f$j$b$b item = new f2.f$j$b$b();
        e = item;
    }

    public f$j$b$b() {
        super(1);
    }

    public static void a(b item, j item2) {
        f2.f$j$b$b.c(item, item2);
    }

    private static final void c(b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.d();
        int value = l.hA;
        item2.h(value);
        i item3 = new i();
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
