package M8;

/** Sequences.kt */
public final class f implements M8.h {
    public final M8.h a;
    public final kotlin.jvm.functions.Function1 b;
    public final kotlin.jvm.functions.Function1 c;

    public f(M8.h sequence, kotlin.jvm.functions.Function1 transformer, kotlin.jvm.functions.Function1 iterator) {
        kotlin.jvm.internal.p.g((Object) sequence, "sequence");
        kotlin.jvm.internal.p.g((Object) transformer, "transformer");
        kotlin.jvm.internal.p.g((Object) iterator, "iterator");
        this.a = sequence;
        this.b = transformer;
        this.c = iterator;
    }

    public static final kotlin.jvm.functions.Function1 c(M8.f item) {
        return item.c;
    }

    public static final M8.h d(M8.f item) {
        return item.a;
    }

    public static final kotlin.jvm.functions.Function1 e(M8.f item) {
        return item.b;
    }

    public java.util.Iterator iterator() {
        M8.f$a item = new M8.f$a(this);
        return item;
    }
}
