package v2;
import y4.d$c;
import v2.t;
import v2.q$b$b;
import v2.q$b$a;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** RelatedToCreateShorcutXiaomiExtensions.kt */
public final class q$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final t7.a i;
    public final t7.a j;

    public q$b(android.app.Activity activity, t7.a item, t7.a item2) {
        super(1);
        this.e = activity;
        this.i = item;
        this.j = item2;
    }

    public static void a(kotlin.jvm.internal.D item, t7.a item2, y4.b item3) {
        v2.q$b.c(item, item2, item3);
    }

    public static final void c(kotlin.jvm.internal.D item, t7.a item2, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$dismissActionCalled");
        kotlin.jvm.internal.p.g((Object) item2, "$onDismissAction");
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = item.e;
        if (flag) {
            return;
        }
        item2.invoke();
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        kotlin.jvm.internal.D item2 = new kotlin.jvm.internal.D();
        d item3 = ((a) item).v();
        int value = l.Lz;
        item3.h(value);
        f item4 = ((a) item).o();
        q$b$a item5 = q$b$a.e;
        item4.i((kotlin.jvm.functions.Function1) item5);
        android.app.Activity activity = this.e;
        t7.a item6 = this.i;
        t7.a item7 = this.j;
        q$b$b item8 = new q$b$b(activity, item6, item2, item7);
        item.A((kotlin.jvm.functions.Function1) item8);
        t7.a item9 = this.i;
        t item10 = new t(item2, item9);
        ((a) item).w((d$c) item10);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
