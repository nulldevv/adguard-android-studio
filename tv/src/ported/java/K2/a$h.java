package K2;

/** DnsProvidersParser.kt */
public final class a$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final K2.a$d e;
    public final String i;
    public final K2.a$a j;

    public a$h(K2.a$d item, String text, K2.a$a item2) {
        super(2);
        this.e = item;
        this.i = text;
        this.j = item2;
    }

    public final String a(String locale, String localeWithCountryCode) {
        kotlin.jvm.internal.p.f((Object) locale, "locale");
        kotlin.jvm.internal.p.f((Object) localeWithCountryCode, "localeWithCountryCode");
        K2.a item = K2.a.a;
        K2.a$d item2 = this.e;
        String text = this.i;
        String text2 = K2.a.a(item, item2, text, locale, localeWithCountryCode);
        if (text2 != null) {
            return text2;
        }
        K2.a$a item3 = this.j;
        return item3.a();
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        String text2 = (String) object2;
        String text3 = this.a(text, text2);
        return text3;
    }
}
