package J7;

/** IntersectionType.kt */
public final class w$b extends kotlin.jvm.internal.r implements B6.a {
    public final java.util.Set e;

    public w$b(java.util.Set set) {
        super(0);
        this.e = set;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("This collections cannot be empty! input types: ");
        java.util.Set set = this.e;
        String text = n6.q.v0((Iterable) set, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 63, (Object) null);
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
