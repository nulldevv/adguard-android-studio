package y;

/** EventEntity.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        y.a item2 = this.b(item);
        return item2;
    }

    public y.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("name");
        if (text != null) {
            String text2 = view.o("ref_name");
            return new y.a(text, text2);
        }
        String text3 = view.o("ref_name");
        return new y.a("", text3);
    }
}
