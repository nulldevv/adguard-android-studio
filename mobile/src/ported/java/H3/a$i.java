package H3;

/** DnsProvidersParser.kt */
public final class a$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final H3.a$d e;
    public final String i;
    public final H3.a$a j;

    public a$i(H3.a$d item, String text, H3.a$a item2) {
        super(2);
        this.e = item;
        this.i = text;
        this.j = item2;
    }

    public final String a(String locale, String localeWithCountryCode) {
        kotlin.jvm.internal.p.g((Object) locale, "locale");
        kotlin.jvm.internal.p.g((Object) localeWithCountryCode, "localeWithCountryCode");
        H3.a item = H3.a.a;
        H3.a$d item2 = this.e;
        String text = this.i;
        String text2 = H3.a.b(item, item2, text, locale, localeWithCountryCode);
        if (text2 != null) {
            return text2;
        }
        H3.a$a item3 = this.j;
        return item3.c();
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        String text2 = (String) object2;
        String text3 = this.a(text, text2);
        return text3;
    }
}
