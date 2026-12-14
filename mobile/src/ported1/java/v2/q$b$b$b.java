package v2;
import y4.d$b;
import y4.b;
import v2.v;
import t7.a;
import i5.d;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RelatedToCreateShorcutXiaomiExtensions.kt */
public final class q$b$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a e;

    public q$b$b$b(a item) {
        super(1);
        this.e = item;
    }

    public static void a(a item, b item2, j item3) {
        v2.q$b$b$b.c(item, item2, item3);
    }

    private static final void c(a item, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$doNotShowAgainAction");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        item.invoke();
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.d();
        int value = l.Iz;
        item2.h(value);
        a item3 = this.e;
        v item4 = new v(item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
