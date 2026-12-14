package G1;

/** NameDesc_N85_7efee084.kt */
public final class n$a implements X3.a {
    public n$a() {}

    public n$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        G1.n item2 = this.b(item);
        return item2;
    }

    public G1.n b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("description");
            if (text2 != null) {
                return new G1.n(text, text2);
            }
            return new G1.n(text, "");
        }
        String text3 = view.p("description");
        if (text3 != null) {
            return new G1.n("", text3);
        }
        return new G1.n("", "");
    }
}
