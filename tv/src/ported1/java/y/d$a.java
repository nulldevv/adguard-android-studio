package y;

/** EventPageView.kt */
public final class d$a implements a3.a {
    public d$a() {}

    public d$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        y.d item2 = this.b(item);
        return item2;
    }

    public y.d b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("name");
        if (text != null) {
            String text2 = view.o("ref_name");
            return new y.d(text, text2);
        }
        String text3 = view.o("ref_name");
        return new y.d("", text3);
    }
}
