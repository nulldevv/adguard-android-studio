package M8;

/** Sequences.kt */
public final class g implements M8.h {
    public final t7.a a;
    public final kotlin.jvm.functions.Function1 b;

    public g(t7.a getInitialValue, kotlin.jvm.functions.Function1 getNextValue) {
        kotlin.jvm.internal.p.g((Object) getInitialValue, "getInitialValue");
        kotlin.jvm.internal.p.g((Object) getNextValue, "getNextValue");
        this.a = getInitialValue;
        this.b = getNextValue;
    }

    public static final t7.a c(M8.g item) {
        return item.a;
    }

    public static final kotlin.jvm.functions.Function1 d(M8.g item) {
        return item.b;
    }

    public java.util.Iterator iterator() {
        M8.g$a item = new M8.g$a(this);
        return item;
    }
}
