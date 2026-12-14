package U7;

/** Sequences.kt */
public final class n$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final U7.n$b e;

    static {
        U7.n$b item = new U7.n$b();
        e = item;
    }

    public n$b() {
        super(1);
    }

    public final java.util.Iterator a(U7.h it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        return it.iterator();
    }

    public Object invoke(Object object) {
        U7.h item = (U7.h) object;
        java.util.Iterator iterator = this.a(item);
        return iterator;
    }
}
