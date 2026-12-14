package t4;

/** DateStringProviderImpl.kt */
public final class h implements t4.g {
    public final java.util.Locale a;

    public h(java.util.Locale locale) {
        kotlin.jvm.internal.p.f((Object) locale, "locale");
        this.a = locale;
    }

    public String a(String pattern) {
        kotlin.jvm.internal.p.f((Object) pattern, "pattern");
        java.util.Locale locale = this.a;
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat(pattern, locale);
        java.util.Date date = new java.util.Date();
        String text = ((java.text.DateFormat) simpleDateFormat).format(date);
        kotlin.jvm.internal.p.e((Object) text, "format(...)");
        return text;
    }
}
