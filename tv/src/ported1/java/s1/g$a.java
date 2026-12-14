package s1;

/** FilteringExclusion.kt */
public final class g$a implements a3.a {
    public g$a() {}

    public g$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        s1.g item2 = this.b(item);
        return item2;
    }

    public s1.g b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("package_name");
        if (text != null) {
            String text2 = view.o("public_issue_url");
            String text3 = view.o("private_issue_id");
            return new s1.g(text, text2, text3);
        }
        String text4 = view.o("public_issue_url");
        String text5 = view.o("private_issue_id");
        return new s1.g("", text4, text5);
    }
}
