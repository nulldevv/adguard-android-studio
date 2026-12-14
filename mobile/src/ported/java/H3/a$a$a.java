package H3;

/** DnsProvidersParser.kt */
public final class a$a$a implements X3.a {
    public a$a$a() {}

    public a$a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        H3.a$a item2 = this.b(item);
        return item2;
    }

    public H3.a$a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("type");
            if (text2 != null) {
                String text3 = view.p("description");
                if (text3 != null) {
                    String text4 = view.p("logo");
                    if (text4 != null) {
                        return new H3.a$a(text, text2, text3, text4);
                    }
                    return new H3.a$a(text, text2, text3, "");
                }
                String text5 = view.p("logo");
                if (text5 != null) {
                    return new H3.a$a(text, text2, "", text5);
                }
                return new H3.a$a(text, text2, "", "");
            }
            String text6 = view.p("description");
            if (text6 != null) {
                String text7 = view.p("logo");
                if (text7 != null) {
                    return new H3.a$a(text, "", text6, text7);
                }
                return new H3.a$a(text, "", text6, "");
            }
            String text8 = view.p("logo");
            if (text8 != null) {
                return new H3.a$a(text, "", "", text8);
            }
            return new H3.a$a(text, "", "", "");
        }
        String text9 = view.p("type");
        if (text9 != null) {
            String text10 = view.p("description");
            if (text10 != null) {
                String text11 = view.p("logo");
                if (text11 != null) {
                    return new H3.a$a("", text9, text10, text11);
                }
                return new H3.a$a("", text9, text10, "");
            }
            String text12 = view.p("logo");
            if (text12 != null) {
                return new H3.a$a("", text9, "", text12);
            }
            return new H3.a$a("", text9, "", "");
        }
        String text13 = view.p("description");
        if (text13 != null) {
            String text14 = view.p("logo");
            if (text14 != null) {
                return new H3.a$a("", "", text13, text14);
            }
            return new H3.a$a("", "", text13, "");
        }
        String text15 = view.p("logo");
        if (text15 != null) {
            return new H3.a$a("", "", "", text15);
        }
        return new H3.a$a("", "", "", "");
    }
}
