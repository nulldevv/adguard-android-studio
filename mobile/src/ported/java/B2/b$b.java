package B2;
import y4.d$c;
import i5.d;
import e7.E;
import e.g;
import C4.f;
import C4.b;
import C4.a;
import B2.c;
import B2.b$b$a;

/** RelatedToUsageAccessExtensions.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final int i;
    public final int j;
    public final t7.a k;

    public b$b(int value, int value2, int value3, t7.a item) {
        super(1);
        this.e = value;
        this.i = value2;
        this.j = value3;
        this.k = item;
    }

    public static void a(t7.a item, y4.b item2) {
        B2.b$b.c(item, item2);
    }

    private static final void c(t7.a item, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$onDismissAction");
        kotlin.jvm.internal.p.g((Object) it, "it");
        item.invoke();
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.S;
        b.E(item, value, (kotlin.jvm.functions.Function1) null, 2, (Object) null);
        d item2 = ((a) item).v();
        int value2 = this.e;
        item2.h(value2);
        f item3 = ((a) item).o();
        int value3 = this.i;
        item3.g(value3);
        int value4 = this.j;
        b$b$a item4 = new b$b$a(value4);
        item.A((kotlin.jvm.functions.Function1) item4);
        t7.a item5 = this.k;
        c item6 = new c(item5);
        ((a) item).w((d$c) item6);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
