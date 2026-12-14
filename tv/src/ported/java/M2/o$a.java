package M2;

/** EventUserAgentDevice.kt */
public final class o$a implements a3.a {
    public o$a() {}

    public o$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        M2.o item2 = this.b(item);
        return item2;
    }

    public M2.o b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("brand");
        if (text != null) {
            String text2 = view.o("model");
            if (text2 != null) {
                return new M2.o(text, text2);
            }
            return new M2.o(text, "");
        }
        String text3 = view.o("model");
        if (text3 != null) {
            return new M2.o("", text3);
        }
        return new M2.o("", "");
    }
}
