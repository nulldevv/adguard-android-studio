package U7;

/** Sequences.kt */
public final class e implements U7.h {
    public final U7.h a;
    public final boolean b;
    public final kotlin.jvm.functions.Function1 c;

    public e(U7.h sequence, boolean flag, kotlin.jvm.functions.Function1 predicate) {
        kotlin.jvm.internal.p.f((Object) sequence, "sequence");
        kotlin.jvm.internal.p.f((Object) predicate, "predicate");
        this.a = sequence;
        this.b = flag;
        this.c = predicate;
    }

    public static final kotlin.jvm.functions.Function1 b(U7.e item) {
        return item.c;
    }

    public static final boolean c(U7.e item) {
        return item.b;
    }

    public static final U7.h d(U7.e item) {
        return item.a;
    }

    public java.util.Iterator iterator() {
        U7.e$a item = new U7.e$a(this);
        return item;
    }
}
