package l7;

/** ContinuationImpl.kt */
public abstract class k extends l7.j implements kotlin.jvm.internal.l {
    private final int arity;

    public k(int value) {
        this(value, (j7.d) null);
    }

    public k(int value, j7.d item) {
        super(item);
        this.arity = value;
    }

    public int getArity() {
        return this.arity;
    }

    public String toString() {
        j7.d item = this.getCompletion();
        if (item != null) {
            return super.toString();
        }
        String text = kotlin.jvm.internal.H.i((kotlin.jvm.internal.l) this);
        kotlin.jvm.internal.p.f((Object) text, "renderLambdaToString(...)");
        return text;
    }
}
