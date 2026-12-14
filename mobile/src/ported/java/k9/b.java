package k9;

/** Normalizer.java */
public final class b {
    public b() {}

    public static String a(String text) {
        if (text == null) {
            return "";
        }
        java.util.Locale locale = java.util.Locale.ENGLISH;
        String text2 = text.toLowerCase(locale);
        return text2;
    }

    public static String b(String text) {
        String text2 = k9.b.a(text);
        return text2.trim();
    }

    public static String c(String text, boolean flag) {
        if (!flag) {
            return k9.b.b(text);
        }
        String text2 = k9.b.a(text);
        return text2;
    }
}
