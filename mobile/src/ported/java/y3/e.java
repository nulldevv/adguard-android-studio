package y3;

/** Commons.kt */
public final class e {
    public static final e7.g a;

    private e() {}

    static {
        y3.e$a item = y3.e$a.e;
        e7.g item2 = e7.h.b((t7.a) item);
        a = item2;
    }

    public static final C3.a a() {
        e7.g item = y3.e.a;
        Object object = item.getValue();
        return (C3.a) object;
    }

    public static final String b(String US, String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        if (US == null) {
            java.util.Locale locale = java.util.Locale.US;
            kotlin.jvm.internal.p.f((Object) locale, "US");
            String text = value.toLowerCase(locale);
            kotlin.jvm.internal.p.f((Object) text, "toLowerCase(...)");
            return text;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(US);
        stringBuilder.append("_");
        stringBuilder.append(value);
        String text2 = stringBuilder.toString();
        if (text2 != null) {
            java.util.Locale locale2 = java.util.Locale.US;
            kotlin.jvm.internal.p.f((Object) locale2, "US");
            String text3 = text2.toLowerCase(locale2);
            kotlin.jvm.internal.p.f((Object) text3, "toLowerCase(...)");
            return text3;
        }
        java.util.Locale locale3 = java.util.Locale.US;
        kotlin.jvm.internal.p.f((Object) locale3, "US");
        String text4 = value.toLowerCase(locale3);
        kotlin.jvm.internal.p.f((Object) text4, "toLowerCase(...)");
        return text4;
    }
}
