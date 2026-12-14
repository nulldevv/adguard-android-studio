package M8;

/** Sequences.kt */
public final class e implements M8.h {
    public final M8.h a;
    public final boolean b;
    public final kotlin.jvm.functions.Function1 c;

    public e(M8.h sequence, boolean flag, kotlin.jvm.functions.Function1 predicate) {
        kotlin.jvm.internal.p.g((Object) sequence, "sequence");
        kotlin.jvm.internal.p.g((Object) predicate, "predicate");
        this.a = sequence;
        this.b = flag;
        this.c = predicate;
    }

    public static final kotlin.jvm.functions.Function1 c(M8.e item) {
        return item.c;
    }

    public static final boolean d(M8.e item) {
        return item.b;
    }

    public static final M8.h e(M8.e item) {
        return item.a;
    }

    public java.util.Iterator iterator() {
        M8.e$a item = new M8.e$a(this);
        return item;
    }
}
