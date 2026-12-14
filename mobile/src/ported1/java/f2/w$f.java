package f2;
import i5.d;
import f2.w$f$a;
import f2.w;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** OpenedTabsFragment.kt */
public final class w$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final w e;

    public w$f(w item) {
        super(1);
        this.e = item;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Zs;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.Ys;
        item3.g(value2);
        w item4 = this.e;
        w$f$a item5 = new w$f$a(item4);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
