package b2;
import y4.d$b;
import y4.b;
import t7.a;
import i5.d;
import e7.E;
import e.l;
import b2.f;
import D4.j;
import D4.e;

/** AdGuardVPNIntegrationSupport.kt */
public final class a$c$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a e;

    public a$c$b$a(a item) {
        super(1);
        this.e = item;
    }

    public static void a(a item, b item2, j item3) {
        b2.a$c$b$a.c(item, item2, item3);
    }

    private static final void c(a item, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$positiveButtonAction");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        item.invoke();
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.Y0;
        item2.h(value);
        a item3 = this.e;
        f item4 = new f(item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
