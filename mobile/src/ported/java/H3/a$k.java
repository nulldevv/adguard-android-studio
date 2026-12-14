package H3;

/** DnsProvidersParser.kt */
public final class a$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final H3.a$d e;
    public final H3.a$e i;

    public a$k(H3.a$d item, H3.a$e item2) {
        super(2);
        this.e = item;
        this.i = item2;
    }

    public final String a(String locale, String localeWithCountryCode) {
        kotlin.jvm.internal.p.g((Object) locale, "locale");
        kotlin.jvm.internal.p.g((Object) localeWithCountryCode, "localeWithCountryCode");
        H3.a item = H3.a.a;
        H3.a$d item2 = this.e;
        H3.a$e item3 = this.i;
        int value = item3.e();
        String text = H3.a.d(item, item2, value, locale, localeWithCountryCode);
        if (text != null) {
            return text;
        }
        H3.a$e item4 = this.i;
        return item4.d();
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        String text2 = (String) object2;
        String text3 = this.a(text, text2);
        return text3;
    }
}
