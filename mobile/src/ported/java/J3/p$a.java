package J3;

/** EventUserAgentDevice.kt */
public final class p$a implements X3.a {
    public p$a() {}

    public p$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        J3.p item2 = this.b(item);
        return item2;
    }

    public J3.p b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("brand");
        if (text != null) {
            String text2 = view.p("model");
            if (text2 != null) {
                return new J3.p(text, text2);
            }
            return new J3.p(text, "");
        }
        String text3 = view.p("model");
        if (text3 != null) {
            return new J3.p("", text3);
        }
        return new J3.p("", "");
    }
}
