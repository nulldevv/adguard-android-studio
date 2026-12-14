package k0;

/** TimelineTerminal_N86.kt */
public final class d$F extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final k0.d e;

    public d$F(k0.d item) {
        super(1);
        this.e = item;
    }

    public final String a(X3.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        k0.d item = this.e;
        X3.c item2 = k0.d.l(item);
        return item2.c(it);
    }

    public Object invoke(Object object) {
        X3.b item = (X3.b) object;
        String text = this.a(item);
        return text;
    }
}
