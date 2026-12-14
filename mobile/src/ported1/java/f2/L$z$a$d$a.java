package f2;
import y4.p;
import y4.d$b;
import i5.d;
import f2.m0;
import e7.E;
import e.l;
import E4.i;
import D4.j;

/** TabFragment.kt */
public final class L$z$a$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final f2.L$z$a$d$a e;

    static {
        f2.L$z$a$d$a item = new f2.L$z$a$d$a();
        e = item;
    }

    public L$z$a$d$a() {
        super(1);
    }

    public static void a(p item, j item2) {
        f2.L$z$a$d$a.c(item, item2);
    }

    private static final void c(p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.c();
        int value = l.x5;
        item2.h(value);
        m0 item3 = new m0();
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
