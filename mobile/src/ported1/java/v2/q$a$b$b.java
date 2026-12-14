package v2;
import y4.p;
import y4.d$b;
import v2.s;
import t7.a;
import i5.d;
import e7.E;
import e.l;
import E4.i;
import D4.j;

/** RelatedToCreateShorcutXiaomiExtensions.kt */
public final class q$a$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a e;
    public final int i;

    public q$a$b$b(a item, int value) {
        super(1);
        this.e = item;
        this.i = value;
    }

    public static void a(a item, int value, p item2, j item3) {
        v2.q$a$b$b.c(item, value, item2, item3);
    }

    public static final void c(a item, int value, p dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$doNotShowAgainAction");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        item.invoke();
        dialog.e(value);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.c();
        int value = l.Iz;
        item2.h(value);
        a item3 = this.e;
        int value2 = this.i;
        s item4 = new s(item3, value2);
        item.d((d$b) item4);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
