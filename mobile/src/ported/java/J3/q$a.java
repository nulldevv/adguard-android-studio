package J3;

/** EventUserAgentOs.kt */
public final class q$a implements X3.a {
    public q$a() {}

    public q$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        J3.q item2 = this.b(item);
        return item2;
    }

    public J3.q b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("platform");
            String text3 = view.p("version");
            if (text3 != null) {
                return new J3.q(text, text2, text3);
            }
            return new J3.q(text, text2, "");
        }
        String text4 = view.p("platform");
        String text5 = view.p("version");
        if (text5 != null) {
            return new J3.q("", text4, text5);
        }
        return new J3.q("", text4, "");
    }
}
