package m1;

/** BaseRespawnConfigurator.kt */
public final class d$g$g extends kotlin.jvm.internal.r implements B6.a {
    public static final m1.d$g$g e;

    static {
        m1.d$g$g item = new m1.d$g$g();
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
        n2.b$a item = n2.b.Companion;
        String text = item.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Device information: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
