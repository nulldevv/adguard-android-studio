package M2;

/** EventUserAgentOs.kt */
public final class p$a implements a3.a {
    public p$a() {}

    public p$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        M2.p item2 = this.b(item);
        return item2;
    }

    public M2.p b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("name");
        if (text != null) {
            String text2 = view.o("platform");
            String text3 = view.o("version");
            if (text3 != null) {
                return new M2.p(text, text2, text3);
            }
            return new M2.p(text, text2, "");
        }
        String text4 = view.o("platform");
        String text5 = view.o("version");
        if (text5 != null) {
            return new M2.p("", text4, text5);
        }
        return new M2.p("", text4, "");
    }
}
