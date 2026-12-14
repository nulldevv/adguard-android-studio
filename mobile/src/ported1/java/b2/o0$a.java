package b2;
import i5.d;
import e7.E;
import e.l;
import b2.o0$a$a;
import C4.f;
import C4.b;
import C4.a;

/** RelatedToWatchdogExtension.kt */
public final class o0$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;

    public o0$a(t7.a item) {
        super(1);
        this.e = item;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Fs;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.Es;
        item3.g(value2);
        t7.a item4 = this.e;
        o0$a$a item5 = new o0$a$a(item4);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
