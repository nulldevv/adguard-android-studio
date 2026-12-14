package P8;

/** CoroutineContext.kt */
public final class L0 implements j7.g$b, j7.g$c {
    public static final P8.L0 e;

    static {
        P8.L0 item = new P8.L0();
        e = item;
    }

    public L0() {}

    public Object fold(Object object, kotlin.jvm.functions.Function2 function2) {
        return j7.g$b$a.a((j7.g$b) this, object, function2);
    }

    public j7.g$b get(j7.g$c item) {
        return j7.g$b$a.b((j7.g$b) this, item);
    }

    public j7.g$c getKey() {
        return this;
    }

    public j7.g minusKey(j7.g$c item) {
        return j7.g$b$a.c((j7.g$b) this, item);
    }

    public j7.g plus(j7.g item) {
        return j7.g$b$a.d((j7.g$b) this, item);
    }
}
