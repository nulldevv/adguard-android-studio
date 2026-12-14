package A;

/** EventUserAgentDevice.kt */
public final class f$a implements X3.a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        A.f item2 = this.b(item);
        return item2;
    }

    public A.f b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("brand");
        if (text != null) {
            String text2 = view.p("model");
            if (text2 != null) {
                return new A.f(text, text2);
            }
            return new A.f(text, "");
        }
        String text3 = view.p("model");
        if (text3 != null) {
            return new A.f("", text3);
        }
        return new A.f("", "");
    }
}
