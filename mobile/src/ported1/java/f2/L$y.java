package f2;
import i5.d;
import f2.L$y$b;
import f2.L$y$a;
import f2.L;
import e7.E;
import e.l;
import e.g;
import C4.b;
import C4.a;

/** TabFragment.kt */
public final class L$y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final String i;
    public final L j;

    public L$y(java.util.List list, String text, L item) {
        super(1);
        this.e = list;
        this.i = text;
        this.j = item;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Rz;
        item2.h(value);
        int value2 = g.o5;
        java.util.List list = this.e;
        String text = this.i;
        L item3 = this.j;
        L$y$a item4 = new L$y$a(list, text, item3);
        item.C(value2, (kotlin.jvm.functions.Function1) item4);
        L$y$b item5 = L$y$b.e;
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
