package U7;

/** _Sequences.kt */
public final class p$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final U7.p$c e;

    static {
        U7.p$c item = new U7.p$c();
        e = item;
    }

    public p$c() {
        super(1, U7.h.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
    }

    public Object invoke(Object object) {
        U7.h item = (U7.h) object;
        java.util.Iterator iterator = this.t(item);
        return iterator;
    }

    public final java.util.Iterator t(U7.h p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        return p0.iterator();
    }
}
