package o2;
import y4.p;
import y4.d$b;
import o2.Y;
import i5.d;
import e7.E;
import e.l;
import E4.i;
import D4.j;

/** LowLevelSettingActions.kt */
public final class O$u$f$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.O$u$f$a$a e;

    static {
        o2.O$u$f$a$a item = new o2.O$u$f$a$a();
        e = item;
    }

    public O$u$f$a$a() {
        super(1);
    }

    public static void a(p item, j item2) {
        o2.O$u$f$a$a.c(item, item2);
    }

    private static final void c(p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.Go;
        item2.h(value);
        Y item3 = new Y();
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
