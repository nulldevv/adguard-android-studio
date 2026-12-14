package K2;

/** DnsProvidersParser.kt */
public final class a$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final K2.a$d e;
    public final K2.a$e i;

    public a$j(K2.a$d item, K2.a$e item2) {
        super(2);
        this.e = item;
        this.i = item2;
    }

    public final String a(String locale, String localeWithCountryCode) {
        kotlin.jvm.internal.p.f((Object) locale, "locale");
        kotlin.jvm.internal.p.f((Object) localeWithCountryCode, "localeWithCountryCode");
        K2.a item = K2.a.a;
        K2.a$d item2 = this.e;
        K2.a$e item3 = this.i;
        int value = item3.e();
        String text = K2.a.c(item, item2, value, locale, localeWithCountryCode);
        if (text != null) {
            return text;
        }
        K2.a$e item4 = this.i;
        return item4.a();
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        String text2 = (String) object2;
        String text3 = this.a(text, text2);
        return text3;
    }
}
