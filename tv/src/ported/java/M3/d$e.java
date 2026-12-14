package M3;

/** Space.kt */
public final class d$e extends kotlin.jvm.internal.r implements B6.a {
    public final boolean e;
    public final M3.d i;

    public d$e(boolean flag, M3.d item) {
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
        M3.d item = this.i;
        String text = M3.d.a(item);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'notify the recycler state activity changed\' received, is active: ");
        stringBuilder.append(flag);
        stringBuilder.append(", name: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
