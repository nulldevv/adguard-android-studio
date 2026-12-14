package O4;

/** Space.kt */
public final class d$f extends kotlin.jvm.internal.r implements t7.a {
    public final boolean e;
    public final O4.d i;

    public d$f(boolean flag, O4.d item) {
        super(0);
        this.e = flag;
        this.i = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        boolean flag = this.e;
        O4.d item = this.i;
        String text = O4.d.a(item);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'notify the recycler state activity changed\' received, is active: ");
        stringBuilder.append(flag);
        stringBuilder.append(", name: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
