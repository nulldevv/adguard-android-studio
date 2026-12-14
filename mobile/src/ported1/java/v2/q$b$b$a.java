package v2;
import y4.d$b;
import y4.b;
import v2.u;
import v2.q;
import t7.a;
import i5.d;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RelatedToCreateShorcutXiaomiExtensions.kt */
public final class q$b$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final a i;
    public final kotlin.jvm.internal.D j;

    public q$b$b$a(android.app.Activity activity, a item, kotlin.jvm.internal.D item2) {
        super(1);
        this.e = activity;
        this.i = item;
        this.j = item2;
    }

    public static void a(android.app.Activity activity, a item, kotlin.jvm.internal.D item2, b item3, j item4) {
        v2.q$b$b$a.c(activity, item, item2, item3, item4);
    }

    public static final void c(android.app.Activity activity, a item, kotlin.jvm.internal.D item2, b dialog, j item3) {
        kotlin.jvm.internal.p.g((Object) activity, "$activity");
        kotlin.jvm.internal.p.g((Object) item, "$onDismissAction");
        kotlin.jvm.internal.p.g((Object) item2, "$dismissActionCalled");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        q.a(activity);
        ((y4.d) dialog).dismiss();
        item.invoke();
        item2.e = true;
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.Jz;
        item2.h(value);
        android.app.Activity activity = this.e;
        a item3 = this.i;
        kotlin.jvm.internal.D item4 = this.j;
        u item5 = new u(activity, item3, item4);
        item.e((d$b) item5);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
