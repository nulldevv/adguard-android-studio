package X7;

/** CoroutineContext.kt */
public final class L0 implements r6.g$b, r6.g$c {
    public static final X7.L0 e;

    static {
        X7.L0 item = new X7.L0();
        e = item;
    }

    public L0() {}

    public Object fold(Object object, kotlin.jvm.functions.Function2 function2) {
        return r6.g$b$a.a((r6.g$b) this, object, function2);
    }

    public r6.g$b get(r6.g$c item) {
        return r6.g$b$a.b((r6.g$b) this, item);
    }

    public r6.g$c getKey() {
        return this;
    }

    public r6.g minusKey(r6.g$c item) {
        return r6.g$b$a.c((r6.g$b) this, item);
    }

    public r6.g plus(r6.g item) {
        return r6.g$b$a.d((r6.g$b) this, item);
    }
}
