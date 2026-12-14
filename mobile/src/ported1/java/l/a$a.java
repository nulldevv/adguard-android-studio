package l;

/** CustomFilterMeta.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        l.a item2 = this.b(item);
        return item2;
    }

    public l.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("url");
            if (text2 != null) {
                return new l.a(text, text2);
            }
            return new l.a(text, "");
        }
        String text3 = view.p("url");
        if (text3 != null) {
            return new l.a("", text3);
        }
        return new l.a("", "");
    }
}
