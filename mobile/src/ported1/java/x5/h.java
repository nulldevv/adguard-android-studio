package x5;

/** DateStringProviderImpl.kt */
public final class h implements x5.g {
    public final java.util.Locale a;

    public h(java.util.Locale locale) {
        kotlin.jvm.internal.p.g((Object) locale, "locale");
        this.a = locale;
    }

    public String a(String pattern) {
        kotlin.jvm.internal.p.g((Object) pattern, "pattern");
        java.util.Locale locale = this.a;
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat(pattern, locale);
        java.util.Date date = new java.util.Date();
        String text = ((java.text.DateFormat) simpleDateFormat).format(date);
        kotlin.jvm.internal.p.f((Object) text, "format(...)");
        return text;
    }
}
