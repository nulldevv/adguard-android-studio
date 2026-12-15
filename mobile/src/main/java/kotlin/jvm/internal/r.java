package kotlin.jvm.internal;

import java.io.Serializable;

/** Lambda.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016\u00a2\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000e"},
    d2 = {"Lkotlin/jvm/internal/r;", "R", "Lkotlin/jvm/internal/l;", "Ljava/io/Serializable;", "", "arity", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "I", "getArity", "()I", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class r implements l, Serializable {
    private final int arity;

    public r(int arity) {
        this.arity = arity;
    }

    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String text = H.j(this);
        p.f(text, "renderLambdaToString(...)");
        return text;
    }
}
