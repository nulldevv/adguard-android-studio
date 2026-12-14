package t1;

/** CompaniesDescriptionsJson.kt */
public final class a$b$a implements X3.a {
    public a$b$a() {}

    public a$b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        t1.a$b item2 = this.b(item);
        return item2;
    }

    public t1.a$b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("description");
        if (text != null) {
            return new t1.a$b(text);
        }
        return new t1.a$b("");
    }
}
