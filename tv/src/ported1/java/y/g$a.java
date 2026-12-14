package y;

/** EventUserAgentOs.kt */
public final class g$a implements a3.a {
    public g$a() {}

    public g$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        y.g item2 = this.b(item);
        return item2;
    }

    public y.g b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("name");
        if (text != null) {
            String text2 = view.o("platform");
            String text3 = view.o("version");
            if (text3 != null) {
                return new y.g(text, text2, text3);
            }
            return new y.g(text, text2, "");
        }
        String text4 = view.o("platform");
        String text5 = view.o("version");
        if (text5 != null) {
            return new y.g("", text4, text5);
        }
        return new y.g("", text4, "");
    }
}
