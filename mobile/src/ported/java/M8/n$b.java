package M8;

/** Sequences.kt */
public final class n$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final M8.n$b e;

    static {
        M8.n$b item = new M8.n$b();
        e = item;
    }

    public n$b() {
        super(1);
    }

    public final java.util.Iterator a(M8.h it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return it.iterator();
    }

    public Object invoke(Object object) {
        M8.h item = (M8.h) object;
        java.util.Iterator iterator = this.a(item);
        return iterator;
    }
}
