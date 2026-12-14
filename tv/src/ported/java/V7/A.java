package V7;

/** _Strings.kt */
public class A extends V7.z {
    public A() {
        super();
    }

    public static final String h1(String text, int value) {
        kotlin.jvm.internal.p.f((Object) text, "<this>");
        if (value < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Requested character count ");
            stringBuilder.append(value);
            stringBuilder.append(" is less than zero.");
            String text2 = stringBuilder.toString();
            String text3 = text2.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
            throw illegalArgumentException;
        }
        int value2 = text.length();
        int value3 = H6.l.e(value, value2);
        String text4 = text.substring(value3);
        kotlin.jvm.internal.p.e((Object) text4, "substring(...)");
        return text4;
    }

    public static String i1(String text, int value) {
        kotlin.jvm.internal.p.f((Object) text, "<this>");
        if (value < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Requested character count ");
            stringBuilder.append(value);
            stringBuilder.append(" is less than zero.");
            String text2 = stringBuilder.toString();
            String text3 = text2.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
            throw illegalArgumentException;
        }
        int value2 = text.length();
        int value3 = (value2 - value);
        int value4 = H6.l.c(value3, 0);
        return V7.o.l1(text, value4);
    }

    public static char j1(CharSequence charSequence) {
        kotlin.jvm.internal.p.f((Object) charSequence, "<this>");
        int value = charSequence.length();
        if (value == 0) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException("Char sequence is empty.");
            throw noSuchElementException;
        }
        int value2 = V7.o.W(charSequence);
        return charSequence.charAt(value2);
    }

    public static Character k1(CharSequence charSequence) {
        kotlin.jvm.internal.p.f((Object) charSequence, "<this>");
        int value = charSequence.length();
        if (value != 0) {
            int value2 = charSequence.length();
            int value3 = (value2 + -1);
            char value4 = charSequence.charAt(value3);
            return Character.valueOf(value4);
        }
        return null;
    }

    public static String l1(String text, int value) {
        kotlin.jvm.internal.p.f((Object) text, "<this>");
        if (value < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Requested character count ");
            stringBuilder.append(value);
            stringBuilder.append(" is less than zero.");
            String text2 = stringBuilder.toString();
            String text3 = text2.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
            throw illegalArgumentException;
        }
        int value2 = text.length();
        int value3 = H6.l.e(value, value2);
        String text4 = text.substring(0, value3);
        kotlin.jvm.internal.p.e((Object) text4, "substring(...)");
        return text4;
    }
}
