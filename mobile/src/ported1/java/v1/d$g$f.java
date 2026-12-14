package v1;

/** BaseRespawnConfigurator.kt */
public final class d$g$f extends kotlin.jvm.internal.r implements t7.a {
    public final x5.c e;

    public d$g$f(x5.c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        x5.c item = this.e;
        Boolean item2 = item.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Serial codes matched: ");
        stringBuilder.append((Object) item2);
        return stringBuilder.toString();
    }
}
