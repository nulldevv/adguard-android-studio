package N;

/** AutomationSettingsImpExData.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        N.a item2 = this.b(item);
        return item2;
    }

    public N.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.AutomationEnabled;
        String text = item.getIdentifier();
        Boolean item2 = view.g(text);
        J.b item3 = J.b.AutomationPinCode;
        String text2 = item3.getIdentifier();
        String text3 = view.o(text2);
        return new N.a(item2, text3);
    }

    public final N.a c() {
        return new N.a((Boolean) null, (String) null);
    }
}
