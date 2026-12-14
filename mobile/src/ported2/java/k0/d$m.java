package k0;

/** TimelineTerminal_N86.kt */
public final class d$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k0.d$m e;

    static {
        k0.d$m item = new k0.d$m();
        e = item;
    }

    public d$m() {
        super(1);
    }

    public final Integer a(c4.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        H1.h$a item = H1.h.n;
        Object object = it.q("value", (X3.a) item);
        H1.h item2 = (H1.h) object;
        if (item2 == null) {
            return null;
        }
        int value = item2.a();
        Integer integer = Integer.valueOf(value);
        return integer;
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        Integer integer = this.a(item);
        return integer;
    }
}
