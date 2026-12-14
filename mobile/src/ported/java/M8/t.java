package M8;

/** Sequences.kt */
public final class t implements M8.h {
    public final M8.h a;
    public final kotlin.jvm.functions.Function1 b;

    public t(M8.h sequence, kotlin.jvm.functions.Function1 transformer) {
        kotlin.jvm.internal.p.g((Object) sequence, "sequence");
        kotlin.jvm.internal.p.g((Object) transformer, "transformer");
        this.a = sequence;
        this.b = transformer;
    }

    public static final M8.h c(M8.t item) {
        return item.a;
    }

    public static final kotlin.jvm.functions.Function1 d(M8.t item) {
        return item.b;
    }

    public final M8.h e(kotlin.jvm.functions.Function1 iterator) {
        kotlin.jvm.internal.p.g((Object) iterator, "iterator");
        M8.h item = this.a;
        kotlin.jvm.functions.Function1 function1 = this.b;
        M8.f item2 = new M8.f(item, function1, iterator);
        return item2;
    }

    public java.util.Iterator iterator() {
        M8.t$a item = new M8.t$a(this);
        return item;
    }
}
