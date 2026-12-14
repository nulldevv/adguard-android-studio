package U7;

/** Sequences.kt */
public final class g implements U7.h {
    public final B6.a a;
    public final kotlin.jvm.functions.Function1 b;

    public g(B6.a getInitialValue, kotlin.jvm.functions.Function1 getNextValue) {
        kotlin.jvm.internal.p.f((Object) getInitialValue, "getInitialValue");
        kotlin.jvm.internal.p.f((Object) getNextValue, "getNextValue");
        this.a = getInitialValue;
        this.b = getNextValue;
    }

    public static final B6.a b(U7.g item) {
        return item.a;
    }

    public static final kotlin.jvm.functions.Function1 c(U7.g item) {
        return item.b;
    }

    public java.util.Iterator iterator() {
        U7.g$a item = new U7.g$a(this);
        return item;
    }
}
