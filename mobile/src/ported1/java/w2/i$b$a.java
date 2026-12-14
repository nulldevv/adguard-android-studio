package w2;
import z.e;
import w2.i$b$a$a;
import t7.a;
import i5.d;
import e7.E;
import e.l;
import e.g;
import F4.c;
import C4.f;

/** RelatedToLicenseExtensions.kt */
public final class i$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a e;
    public final int i;
    public final android.app.Activity j;
    public final e k;

    public i$b$a(a item, int value, android.app.Activity activity, e item2) {
        super(1);
        this.e = item;
        this.i = value;
        this.j = activity;
        this.k = item2;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = g.j5;
        a item2 = this.e;
        int value2 = this.i;
        android.app.Activity activity = this.j;
        e item3 = this.k;
        i$b$a$a item4 = new i$b$a$a(item2, value2, activity, item3);
        item.l(value, (kotlin.jvm.functions.Function1) item4);
        d item5 = item.j();
        int value3 = l.p4;
        item5.h(value3);
        f item6 = item.h();
        int value4 = l.o4;
        item6.g(value4);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
