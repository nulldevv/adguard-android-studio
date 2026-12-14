package i;
import m6.E;
import i.d;

/** ApplicationUpdateManager.kt */
public final class d$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final d e;
    public final String i;
    public final String j;

    public d$g(d item, String text, String text2) {
        super(1);
        this.e = item;
        this.i = text;
        this.j = text2;
    }

    public final void a(q2.d item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$processData");
        d item2 = this.e;
        String text = this.i;
        String text2 = this.j;
        d.W1(item2, item, text, text2);
    }

    public Object invoke(Object object) {
        q2.d item = (q2.d) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
