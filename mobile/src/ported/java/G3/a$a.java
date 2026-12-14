package G3;

/** DeviceScreenStateAssistant.kt */
public final class a$a extends kotlin.jvm.internal.r implements t7.a {
    public static final G3.a$a e;

    static {
        G3.a$a item = new G3.a$a();
        e = item;
    }

    public a$a() {
        super(0);
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        k3.a item = k3.a.a;
        String text = item.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The Android Power manager not found by unexpected reason, the Android version: ");
        stringBuilder.append(text);
        stringBuilder.append(". The default screen state is false");
        return stringBuilder.toString();
    }
}
