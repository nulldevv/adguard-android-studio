package V;

/** IntegrationSettingsImpExData.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        V.a item2 = this.b(item);
        return item2;
    }

    public V.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.IntegrationEnabled;
        String text = item.getIdentifier();
        Boolean item2 = view.g(text);
        return new V.a(item2);
    }

    public final V.a c() {
        return new V.a((Boolean) null);
    }
}
