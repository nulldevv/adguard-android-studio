package o2;
import y4.p;
import y4.d$b;
import t7.a;
import o2.W;
import o2.O$u$d$a$a$a;
import i5.d;
import g5.k;
import e7.E;
import e.l;
import E4.i;
import D4.j;

/** LowLevelSettingActions.kt */
public final class O$u$d$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final int i;

    public O$u$d$a$a(android.app.Activity activity, int value) {
        super(1);
        this.e = activity;
        this.i = value;
    }

    public static void a(android.app.Activity activity, int value, p item, j item2) {
        o2.O$u$d$a$a.c(activity, value, item, item2);
    }

    private static final void c(android.app.Activity activity, int value, p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) activity, "$activity");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        k item2 = k.a;
        O$u$d$a$a$a item3 = new O$u$d$a$a$a(dialog, value);
        k.i(item2, (android.content.Context) activity, (a) item3, (a) null, 4, (Object) null);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.xo;
        item2.h(value);
        android.app.Activity activity = this.e;
        int value2 = this.i;
        W item3 = new W(activity, value2);
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
