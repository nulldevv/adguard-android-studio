package v2;
import y4.p;
import y4.d$b;
import v2.r;
import v2.q;
import i5.d;
import e7.E;
import e.l;
import E4.i;
import D4.j;

/** RelatedToCreateShorcutXiaomiExtensions.kt */
public final class q$a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final int i;

    public q$a$b$a(android.app.Activity activity, int value) {
        super(1);
        this.e = activity;
        this.i = value;
    }

    public static void a(android.app.Activity activity, int value, p item, j item2) {
        v2.q$a$b$a.c(activity, value, item, item2);
    }

    private static final void c(android.app.Activity activity, int value, p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) activity, "$activity");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        q.a(activity);
        dialog.e(value);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.Jz;
        item2.h(value);
        android.app.Activity activity = this.e;
        int value2 = this.i;
        r item3 = new r(activity, value2);
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
