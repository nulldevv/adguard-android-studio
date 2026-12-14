package C0;

/** OrbotSupporter.kt */
public final class b$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final C0.b$k e;

    static {
        C0.b$k item = new C0.b$k();
        e = item;
    }

    public b$k() {
        super(1);
    }

    public final String a(Integer integer) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Received SOCKS proxy port: ");
        stringBuilder.append((Object) integer);
        return stringBuilder.toString();
    }

    public Object invoke(Object object) {
        Integer integer = (Integer) object;
        String text = this.a(integer);
        return text;
    }
}
