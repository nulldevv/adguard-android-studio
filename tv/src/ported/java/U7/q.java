package U7;

/** Sequences.kt */
public final class q implements U7.h {
    public final U7.h a;
    public final kotlin.jvm.functions.Function1 b;

    public q(U7.h sequence, kotlin.jvm.functions.Function1 predicate) {
        kotlin.jvm.internal.p.f((Object) sequence, "sequence");
        kotlin.jvm.internal.p.f((Object) predicate, "predicate");
        this.a = sequence;
        this.b = predicate;
    }

    public static final kotlin.jvm.functions.Function1 b(U7.q item) {
        return item.b;
    }

    public static final U7.h c(U7.q item) {
        return item.a;
    }

    public java.util.Iterator iterator() {
        U7.q$a item = new U7.q$a(this);
        return item;
    }
}
