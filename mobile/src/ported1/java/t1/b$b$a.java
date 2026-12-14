package t1;

/** CompaniesJson.kt */
public final class b$b$a implements X3.a {
    public b$b$a() {}

    public b$b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        t1.b$b item2 = this.b(item);
        return item2;
    }

    public t1.b$b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            Integer integer = view.b("categoryId");
            if (integer == null) {
                String text2 = view.p("url");
                String text3 = view.p("companyId");
                return new t1.b$b(text, 0, text2, text3);
            }
            int value = integer.intValue();
            String text4 = view.p("url");
            String text5 = view.p("companyId");
            return new t1.b$b(text, value, text4, text5);
        }
        Integer integer2 = view.b("categoryId");
        if (integer2 == null) {
            String text6 = view.p("url");
            String text7 = view.p("companyId");
            return new t1.b$b("", 0, text6, text7);
        }
        int value2 = integer2.intValue();
        String text8 = view.p("url");
        String text9 = view.p("companyId");
        return new t1.b$b("", value2, text8, text9);
    }
}
