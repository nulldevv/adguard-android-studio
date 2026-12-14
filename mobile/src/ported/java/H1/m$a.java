package H1;

/** LocalizationInfo_N86_4509e61d.kt */
public final class m$a implements X3.a {
    public m$a() {}

    public m$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        H1.m item2 = this.b(item);
        return item2;
    }

    public H1.m b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("description");
            if (text2 != null) {
                return new H1.m(text, text2);
            }
            return new H1.m(text, "");
        }
        String text3 = view.p("description");
        if (text3 != null) {
            return new H1.m("", text3);
        }
        return new H1.m("", "");
    }
}
