package I7;

/** IntersectionTypeConstructor.kt */
public final class F$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public F$d(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final CharSequence a(I7.G item) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        kotlin.jvm.internal.p.c((Object) item);
        Object object = function1.invoke((Object) item);
        String text = object.toString();
        return text;
    }

    public Object invoke(Object object) {
        I7.G item = (I7.G) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
