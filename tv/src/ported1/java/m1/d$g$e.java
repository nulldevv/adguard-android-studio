package m1;

/** BaseRespawnConfigurator.kt */
public final class d$g$e extends kotlin.jvm.internal.r implements B6.a {
    public final android.content.Context e;

    public d$g$e(android.content.Context context) {
        super(0);
        this.e = context;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        android.content.Context context = this.e;
        String text = t4.a.b(context);
        if (text != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AdGuard APK size: ");
            stringBuilder.append(text);
            stringBuilder.append(" Mb");
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("AdGuard APK size: ");
        stringBuilder2.append("unknown");
        stringBuilder2.append(" Mb");
        return stringBuilder2.toString();
    }
}
