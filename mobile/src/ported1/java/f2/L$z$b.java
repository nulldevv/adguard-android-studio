package f2;
import i5.d;
import f2.L$z$b$b;
import f2.L$z$b$a;
import e7.E;
import e.l;
import H0.a;
import F4.c;
import C4.f;

/** TabFragment.kt */
public final class L$z$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final s1.d e;

    public L$z$b(s1.d item) {
        super(1);
        this.e = item;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.Dx;
        item2.h(value);
        s1.d item3 = this.e;
        a item4 = item3.b();
        if (item4 != null) {
            f item5 = item.h();
            L$z$b$a item6 = new L$z$b$a(item4);
            item5.i((kotlin.jvm.functions.Function1) item6);
            L$z$b$b item7 = L$z$b$b.e;
            item.d((kotlin.jvm.functions.Function1) item7);
            return;
        }
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
