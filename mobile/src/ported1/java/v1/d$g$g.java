package v1;

/** BaseRespawnConfigurator.kt */
public final class d$g$g extends kotlin.jvm.internal.r implements t7.a {
    public static final v1.d$g$g e;

    static {
        v1.d$g$g item = new v1.d$g$g();
        e = item;
    }

    public d$g$g() {
        super(0);
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        k3.b$a item = k3.b.Companion;
        String text = item.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Device information: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
