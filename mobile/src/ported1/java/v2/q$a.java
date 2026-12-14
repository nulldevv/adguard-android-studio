package v2;
import v2.q$a$b;
import v2.q$a$a;
import t7.a;
import i5.d;
import e7.E;
import e.l;
import F4.c;
import C4.f;

/** RelatedToCreateShorcutXiaomiExtensions.kt */
public final class q$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final int i;
    public final a j;

    public q$a(android.app.Activity activity, int value, a item) {
        super(1);
        this.e = activity;
        this.i = value;
        this.j = item;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        d item2 = item.j();
        int value = l.Lz;
        item2.h(value);
        f item3 = item.h();
        q$a$a item4 = q$a$a.e;
        item3.i((kotlin.jvm.functions.Function1) item4);
        android.app.Activity activity = this.e;
        int value2 = this.i;
        a item5 = this.j;
        q$a$b item6 = new q$a$b(activity, value2, item5);
        item.d((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
