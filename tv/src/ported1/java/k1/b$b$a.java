package k1;

/** CompaniesJson.kt */
public final class b$b$a implements a3.a {
    public b$b$a() {}

    public b$b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        k1.b$b item2 = this.b(item);
        return item2;
    }

    public k1.b$b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("name");
        if (text != null) {
            Integer integer = view.b("categoryId");
            if (integer == null) {
                String text2 = view.o("url");
                String text3 = view.o("companyId");
                return new k1.b$b(text, 0, text2, text3);
            }
            int value = integer.intValue();
            String text4 = view.o("url");
            String text5 = view.o("companyId");
            return new k1.b$b(text, value, text4, text5);
        }
        Integer integer2 = view.b("categoryId");
        if (integer2 == null) {
            String text6 = view.o("url");
            String text7 = view.o("companyId");
            return new k1.b$b("", 0, text6, text7);
        }
        int value2 = integer2.intValue();
        String text8 = view.o("url");
        String text9 = view.o("companyId");
        return new k1.b$b("", value2, text8, text9);
    }
}
