package I0;

/** OrbotSupporter.kt */
public final class b$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final I0.b$e e;

    static {
        I0.b$e item = new I0.b$e();
        e = item;
    }

    public b$e() {
        super(1);
    }

    public final String a(String text) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Received HTTP proxy host: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
