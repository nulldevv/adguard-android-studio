package M8;

/** _Sequences.kt */
public final class p$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final M8.p$c e;

    static {
        M8.p$c item = new M8.p$c();
        e = item;
    }

    public p$c() {
        super(1, M8.h.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
    }

    public final java.util.Iterator b(M8.h p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return p0.iterator();
    }

    public Object invoke(Object object) {
        M8.h item = (M8.h) object;
        java.util.Iterator iterator = this.b(item);
        return iterator;
    }
}
