package I0;

/** OrbotSupporter.kt */
public final class b$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final I0.b$g e;

    static {
        I0.b$g item = new I0.b$g();
        e = item;
    }

    public b$g() {
        super(1);
    }

    public final String a(Integer integer) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Received HTTP proxy port: ");
        stringBuilder.append((Object) integer);
        return stringBuilder.toString();
    }

    public Object invoke(Object object) {
        Integer integer = (Integer) object;
        String text = this.a(integer);
        return text;
    }
}
