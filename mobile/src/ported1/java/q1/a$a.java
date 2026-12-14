package q1;

/** LocalizationInfo.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        q1.a item2 = this.b(item);
        return item2;
    }

    public q1.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("description");
            if (text2 != null) {
                return new q1.a(text, text2);
            }
            return new q1.a(text, "");
        }
        String text3 = view.p("description");
        if (text3 != null) {
            return new q1.a("", text3);
        }
        return new q1.a("", "");
    }
}
