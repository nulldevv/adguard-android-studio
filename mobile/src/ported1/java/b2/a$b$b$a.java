package b2;
import y4.d$b;
import y4.b;
import t7.a;
import i5.d;
import e7.E;
import e.l;
import b2.c;
import D4.j;
import D4.e;

/** AdGuardVPNIntegrationSupport.kt */
public final class a$b$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a e;

    public a$b$b$a(a item) {
        super(1);
        this.e = item;
    }

    public static void a(a item, b item2, j item3) {
        b2.a$b$b$a.c(item, item2, item3);
    }

    public static final void c(a item, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$negativeButtonAction");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        item.invoke();
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.W0;
        item2.h(value);
        a item3 = this.e;
        c item4 = new c(item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
