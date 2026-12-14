package k0;

/** TimelineTerminal_N87.kt */
public final class e$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k0.e$n e;

    static {
        k0.e$n item = new k0.e$n();
        e = item;
    }

    public e$n() {
        super(1);
    }

    public final Integer a(c4.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        L1.j$a item = L1.j.l;
        Object object = it.q("value", (X3.a) item);
        L1.j item2 = (L1.j) object;
        if (item2 == null) {
            return Integer.valueOf(0);
        }
        int value = item2.a();
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        Integer integer = this.a(item);
        return integer;
    }
}
