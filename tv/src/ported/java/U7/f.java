package U7;

/** Sequences.kt */
public final class f implements U7.h {
    public final U7.h a;
    public final kotlin.jvm.functions.Function1 b;
    public final kotlin.jvm.functions.Function1 c;

    public f(U7.h sequence, kotlin.jvm.functions.Function1 transformer, kotlin.jvm.functions.Function1 iterator) {
        kotlin.jvm.internal.p.f((Object) sequence, "sequence");
        kotlin.jvm.internal.p.f((Object) transformer, "transformer");
        kotlin.jvm.internal.p.f((Object) iterator, "iterator");
        this.a = sequence;
        this.b = transformer;
        this.c = iterator;
    }

    public static final kotlin.jvm.functions.Function1 b(U7.f item) {
        return item.c;
    }

    public static final U7.h c(U7.f item) {
        return item.a;
    }

    public static final kotlin.jvm.functions.Function1 d(U7.f item) {
        return item.b;
    }

    public java.util.Iterator iterator() {
        U7.f$a item = new U7.f$a(this);
        return item;
    }
}
