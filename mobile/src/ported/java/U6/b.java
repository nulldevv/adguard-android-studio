package U6;

/** ObjectHelper.java */
public final class b {
    public static final S6.b a;

    private b() {}

    static {
        U6.b$a item = new U6.b$a();
        a = item;
    }

    public static int a(int value, String text) {
        if (value <= 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(text);
            stringBuilder.append(" > 0 required but it was ");
            stringBuilder.append(value);
            String text2 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        return value;
    }
}
