package l;

/** DnsFilterMeta.kt */
public final class b$a implements X3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        l.b item2 = this.b(item);
        return item2;
    }

    public l.b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("url");
            if (text2 != null) {
                return new l.b(text, text2);
            }
            return new l.b(text, "");
        }
        String text3 = view.p("url");
        if (text3 != null) {
            return new l.b("", text3);
        }
        return new l.b("", "");
    }
}
