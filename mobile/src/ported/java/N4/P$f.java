package N4;

/** RecyclerAdapter.kt */
public final class P$f extends kotlin.jvm.internal.r implements t7.a {
    public final CharSequence e;

    public P$f(CharSequence charSequence) {
        super(0);
        this.e = charSequence;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        CharSequence charSequence = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'filter\' received, the query: \'");
        stringBuilder.append((Object) charSequence);
        stringBuilder.append("\'");
        return stringBuilder.toString();
    }
}
