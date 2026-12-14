package U7;

/** Sequences.kt */
public final class r implements U7.h {
    public final U7.h a;
    public final kotlin.jvm.functions.Function1 b;

    public r(U7.h sequence, kotlin.jvm.functions.Function1 transformer) {
        kotlin.jvm.internal.p.f((Object) sequence, "sequence");
        kotlin.jvm.internal.p.f((Object) transformer, "transformer");
        this.a = sequence;
        this.b = transformer;
    }

    public static final U7.h b(U7.r item) {
        return item.a;
    }

    public static final kotlin.jvm.functions.Function1 c(U7.r item) {
        return item.b;
    }

    public final U7.h d(kotlin.jvm.functions.Function1 iterator) {
        kotlin.jvm.internal.p.f((Object) iterator, "iterator");
        U7.h item = this.a;
        kotlin.jvm.functions.Function1 function1 = this.b;
        U7.f item2 = new U7.f(item, function1, iterator);
        return item2;
    }

    public java.util.Iterator iterator() {
        U7.r$a item = new U7.r$a(this);
        return item;
    }
}
