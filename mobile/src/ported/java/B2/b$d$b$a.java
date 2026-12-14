package B2;
import y4.d$b;
import y4.b;
import t7.a;
import i5.d;
import g5.k;
import e7.E;
import e.l;
import D4.j;
import D4.e;
import B2.g;

/** RelatedToUsageAccessExtensions.kt */
public final class b$d$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final a i;

    public b$d$b$a(android.app.Activity activity, a item) {
        super(1);
        this.e = activity;
        this.i = item;
    }

    public static void a(android.app.Activity activity, a item, b item2, j item3) {
        B2.b$d$b$a.c(activity, item, item2, item3);
    }

    public static final void c(android.app.Activity activity, a item, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) activity, "$activity");
        kotlin.jvm.internal.p.g((Object) item, "$navigationFallbackBehavior");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        k item3 = k.a;
        k.t(item3, (android.content.Context) activity, item, (a) null, 4, (Object) null);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.mv;
        item2.h(value);
        android.app.Activity activity = this.e;
        a item3 = this.i;
        g item4 = new g(activity, item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
