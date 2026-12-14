package h;
import p2.j;
import m6.E;
import h.e$e;
import P2.d;

/** CRLiteManager.kt */
public final class e$e$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final e$e e;
    public final j i;

    public e$e$c$a(e$e item, j item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(d it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        e$e item = this.e;
        j item2 = this.i;
        e$e.e(item, it, item2);
    }

    public Object invoke(Object object) {
        d item = (d) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
