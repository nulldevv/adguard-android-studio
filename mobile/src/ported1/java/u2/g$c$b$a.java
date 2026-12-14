package u2;
import y4.d$b;
import y4.b;
import t7.a;
import i5.d;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RelatedToAnnoyanceFiltersConsentExtensions.kt */
public final class g$c$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final a i;

    public g$c$b$a(kotlin.jvm.internal.D item, a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public static void a(kotlin.jvm.internal.D item, a item2, b item3, j item4) {
        u2.g$c$b$a.c(item, item2, item3, item4);
    }

    public static final void c(kotlin.jvm.internal.D item, a item2, b dialog, j item3) {
        kotlin.jvm.internal.p.g((Object) item, "$approved");
        kotlin.jvm.internal.p.g((Object) item2, "$onEnabledButtonTapped");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        item.e = true;
        item2.invoke();
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.B1;
        item2.h(value);
        kotlin.jvm.internal.D item3 = this.e;
        a item4 = this.i;
        u2.j item5 = new u2.j(item3, item4);
        item.e((d$b) item5);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
