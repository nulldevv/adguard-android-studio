package y;

/** EventUserAgentDevice.kt */
public final class f$a implements a3.a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        y.f item2 = this.b(item);
        return item2;
    }

    public y.f b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("brand");
        if (text != null) {
            String text2 = view.o("model");
            if (text2 != null) {
                return new y.f(text, text2);
            }
            return new y.f(text, "");
        }
        String text3 = view.o("model");
        if (text3 != null) {
            return new y.f("", text3);
        }
        return new y.f("", "");
    }
}
