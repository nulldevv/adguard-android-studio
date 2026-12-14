package V7;

/** _OneToManyTitlecaseMappings.kt */
public final class C {
    private C() {}

    public static final String a(char value) {
        String text = String.valueOf(value);
        kotlin.jvm.internal.p.d((Object) text, "null cannot be cast to non-null type java.lang.String");
        java.util.Locale locale = java.util.Locale.ROOT;
        String text2 = text.toUpperCase(locale);
        kotlin.jvm.internal.p.e((Object) text2, "toUpperCase(...)");
        int value2 = text2.length();
        if (value2 <= 1) {
            char value3 = Character.toTitleCase(value);
            return String.valueOf(value3);
        }
        if ((int) value != 329) {
            char value4 = text2.charAt(0);
            kotlin.jvm.internal.p.d((Object) text2, "null cannot be cast to non-null type java.lang.String");
            String text3 = text2.substring(1);
            kotlin.jvm.internal.p.e((Object) text3, "substring(...)");
            kotlin.jvm.internal.p.d((Object) text3, "null cannot be cast to non-null type java.lang.String");
            String text4 = text3.toLowerCase(locale);
            kotlin.jvm.internal.p.e((Object) text4, "toLowerCase(...)");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(value4);
            stringBuilder.append(text4);
            return stringBuilder.toString();
        }
        return text2;
    }
}
