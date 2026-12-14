package J2;

/** DeviceScreenStateAssistant.kt */
public final class a$a extends kotlin.jvm.internal.r implements B6.a {
    public static final J2.a$a e;

    static {
        J2.a$a item = new J2.a$a();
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
        n2.a item = n2.a.a;
        String text = item.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The Android Power manager not found by unexpected reason, the Android version: ");
        stringBuilder.append(text);
        stringBuilder.append(". The default screen state is false");
        return stringBuilder.toString();
    }
}
