package A;

/** EventUserAgentOs.kt */
public final class g$a implements X3.a {
    public g$a() {}

    public g$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        A.g item2 = this.b(item);
        return item2;
    }

    public A.g b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("platform");
            String text3 = view.p("version");
            if (text3 != null) {
                return new A.g(text, text2, text3);
            }
            return new A.g(text, text2, "");
        }
        String text4 = view.p("platform");
        String text5 = view.p("version");
        if (text5 != null) {
            return new A.g("", text4, text5);
        }
        return new A.g("", text4, "");
    }
}
