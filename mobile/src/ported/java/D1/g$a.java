package D1;

/** FilteringExclusion.kt */
public final class g$a implements X3.a {
    public g$a() {}

    public g$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        D1.g item2 = this.b(item);
        return item2;
    }

    public D1.g b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("package_name");
        if (text != null) {
            String text2 = view.p("public_issue_url");
            String text3 = view.p("private_issue_id");
            return new D1.g(text, text2, text3);
        }
        String text4 = view.p("public_issue_url");
        String text5 = view.p("private_issue_id");
        return new D1.g("", text4, text5);
    }
}
