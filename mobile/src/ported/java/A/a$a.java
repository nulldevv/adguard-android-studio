package A;

/** EventEntity.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        A.a item2 = this.b(item);
        return item2;
    }

    public A.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("ref_name");
            return new A.a(text, text2);
        }
        String text3 = view.p("ref_name");
        return new A.a("", text3);
    }
}
