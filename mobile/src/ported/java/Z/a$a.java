package Z;

/** IntegrationSettingsImpExData.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        Z.a item2 = this.b(item);
        return item2;
    }

    public Z.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.IntegrationEnabled;
        String text = item.getIdentifier();
        Boolean item2 = view.g(text);
        return new Z.a(item2);
    }

    public final Z.a c() {
        return new Z.a((Boolean) null);
    }
}
