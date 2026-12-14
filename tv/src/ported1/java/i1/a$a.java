package i1;

/** LocalizationInfo.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        i1.a item2 = this.b(item);
        return item2;
    }

    public i1.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("name");
        if (text != null) {
            String text2 = view.o("description");
            if (text2 != null) {
                return new i1.a(text, text2);
            }
            return new i1.a(text, "");
        }
        String text3 = view.o("description");
        if (text3 != null) {
            return new i1.a("", text3);
        }
        return new i1.a("", "");
    }
}
