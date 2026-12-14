package O4;

/** Space.kt */
public final class d$g extends kotlin.jvm.internal.r implements t7.a {
    public final O4.d e;

    public d$g(O4.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        O4.d item = this.e;
        String text = O4.d.a(item);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append(": Can\'t replace an entity, the entities cache doesn\'t exist");
        return stringBuilder.toString();
    }
}
