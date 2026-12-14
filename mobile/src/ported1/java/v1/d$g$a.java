package v1;

/** BaseRespawnConfigurator.kt */
public final class d$g$a extends kotlin.jvm.internal.r implements t7.a {
    public final D1.a e;

    public d$g$a(D1.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        D1.a item = this.e;
        String text = item.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("App version: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
