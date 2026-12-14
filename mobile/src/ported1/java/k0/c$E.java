package k0;

/** TimelineTerminal_N85.kt */
public final class c$E extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final k0.c e;

    public c$E(k0.c item) {
        super(1);
        this.e = item;
    }

    public final String a(X3.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        k0.c item = this.e;
        X3.c item2 = k0.c.l(item);
        return item2.c(it);
    }

    public Object invoke(Object object) {
        X3.b item = (X3.b) object;
        String text = this.a(item);
        return text;
    }
}
