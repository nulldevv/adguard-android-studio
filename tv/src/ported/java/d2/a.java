package d2;

/** AndroidUtils.kt */
public final class a {
    public static final d2.a a;

    static {
        d2.a item = new d2.a();
        a = item;
    }

    public a() {}

    public final String a() {
        String text = android.os.Build.MANUFACTURER;
        String text2 = android.os.Build.MODEL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append(" ");
        stringBuilder.append(text2);
        return stringBuilder.toString();
    }
}
