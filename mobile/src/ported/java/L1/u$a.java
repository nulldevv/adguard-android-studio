package L1;

/** LocalizationInfo_N93_3707ec4543.kt */
public final class u$a implements X3.a {
    public u$a() {}

    public u$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.u item2 = this.b(item);
        return item2;
    }

    public L1.u b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        if (text != null) {
            String text2 = view.p("description");
            if (text2 != null) {
                return new L1.u(text, text2);
            }
            return new L1.u(text, "");
        }
        String text3 = view.p("description");
        if (text3 != null) {
            return new L1.u("", text3);
        }
        return new L1.u("", "");
    }
}
