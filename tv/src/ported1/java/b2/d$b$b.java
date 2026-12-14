package b2;
import w.b;
import m6.E;
import b2.d;

/** TvAddUserRuleViewModel.kt */
public final class d$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final d e;

    public d$b$b(d item) {
        super(1);
        this.e = item;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        d item = this.e;
        b item2 = d.b(item);
        item2.t(it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        E item = E.a;
        return item;
    }
}
