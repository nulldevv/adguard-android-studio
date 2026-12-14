package f2;
import i5.d;
import f2.L$z$a$d;
import f2.L$z$a$c;
import f2.L$z$a$b;
import f2.L$z$a$a;
import f2.L;
import e7.E;
import e.g;
import F4.c;

/** TabFragment.kt */
public final class L$z$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L e;
    public final s1.d i;
    public final kotlin.jvm.internal.G j;
    public final int k;

    public L$z$a(L item, s1.d item2, kotlin.jvm.internal.G item3, int value) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = value;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = g.u2;
        L item2 = this.e;
        s1.d item3 = this.i;
        L$z$a$a item4 = new L$z$a$a(item2, item3);
        item.l(value, (kotlin.jvm.functions.Function1) item4);
        d item5 = item.j();
        L item6 = this.e;
        s1.d item7 = this.i;
        L$z$a$b item8 = new L$z$a$b(item6, item7);
        item5.j((kotlin.jvm.functions.Function1) item8);
        int value2 = g.a;
        kotlin.jvm.internal.G item9 = this.j;
        s1.d item10 = this.i;
        L item11 = this.e;
        int value3 = this.k;
        L$z$a$c item12 = new L$z$a$c(item9, item10, item11, value3);
        item.e(value2, (kotlin.jvm.functions.Function1) item12);
        L$z$a$d item13 = L$z$a$d.e;
        item.d((kotlin.jvm.functions.Function1) item13);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
