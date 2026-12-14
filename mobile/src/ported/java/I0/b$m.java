package I0;

/** OrbotSupporter.kt */
public final class b$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final I0.b$m e;

    static {
        I0.b$m item = new I0.b$m();
        e = item;
    }

    public b$m() {
        super(1);
    }

    public final String a(String text) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Received status: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
