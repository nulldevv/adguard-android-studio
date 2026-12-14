package t6;

/** ContinuationImpl.kt */
public abstract class k extends t6.j implements kotlin.jvm.internal.l {
    private final int arity;

    public k(int value) {
        this(value, (r6.d) null);
    }

    public k(int value, r6.d item) {
        super(item);
        this.arity = value;
    }

    public int getArity() {
        return this.arity;
    }

    public String toString() {
        r6.d item = this.getCompletion();
        if (item != null) {
            return super.toString();
        }
        String text = kotlin.jvm.internal.G.i((kotlin.jvm.internal.l) this);
        kotlin.jvm.internal.p.e((Object) text, "renderLambdaToString(...)");
        return text;
    }
}
