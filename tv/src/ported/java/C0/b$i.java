package C0;

/** OrbotSupporter.kt */
public final class b$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final C0.b$i e;

    static {
        C0.b$i item = new C0.b$i();
        e = item;
    }

    public b$i() {
        super(1);
    }

    public final String a(String text) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Received SOCKS proxy host: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
