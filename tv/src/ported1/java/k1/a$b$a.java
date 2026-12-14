package k1;

/** CompaniesDescriptionsJson.kt */
public final class a$b$a implements a3.a {
    public a$b$a() {}

    public a$b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        k1.a$b item2 = this.b(item);
        return item2;
    }

    public k1.a$b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("description");
        if (text != null) {
            return new k1.a$b(text);
        }
        return new k1.a$b("");
    }
}
