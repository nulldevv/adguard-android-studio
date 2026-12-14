package K;

/** IconsProvider.kt */
public final class a$e extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final Q3.l i;

    public a$e(String text, Q3.l item) {
        super(0);
        this.e = text;
        this.i = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        String text = this.e;
        Q3.l item = this.i;
        int value = item.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request fail result: url=\'");
        stringBuilder.append(text);
        stringBuilder.append("\' responseCode=");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
