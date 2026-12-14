package M8;

/** Sequences.kt */
public final class s implements M8.h {
    public final M8.h a;
    public final kotlin.jvm.functions.Function1 b;

    public s(M8.h sequence, kotlin.jvm.functions.Function1 predicate) {
        kotlin.jvm.internal.p.g((Object) sequence, "sequence");
        kotlin.jvm.internal.p.g((Object) predicate, "predicate");
        this.a = sequence;
        this.b = predicate;
    }

    public static final kotlin.jvm.functions.Function1 c(M8.s item) {
        return item.b;
    }

    public static final M8.h d(M8.s item) {
        return item.a;
    }

    public java.util.Iterator iterator() {
        M8.s$a item = new M8.s$a(this);
        return item;
    }
}
