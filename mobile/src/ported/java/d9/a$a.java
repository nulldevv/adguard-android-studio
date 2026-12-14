package d9;

/** Escaping.java */
public final class a$a implements d9.a$c {
    public a$a() {}

    public void a(String text, StringBuilder stringBuilder) {
        char value = text.charAt(0);
        if ((int) value != 92) {
            String text2 = d9.b.a(text);
            stringBuilder.append(text2);
            return;
        }
        int value2 = text.length();
        stringBuilder.append((CharSequence) text, 1, value2);
    }
}
