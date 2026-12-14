package A;

/** EventPageView.kt */
public final class d$a implements X3.a {
    public d$a() {}

    public d$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        A.d item2 = this.b(item);
        return item2;
    }

    public A.d b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("ref_name");
            return new A.d(text, text2);
        }
        String text3 = view.p("ref_name");
        return new A.d("", text3);
    }
}
