package R;

/** AutomationSettingsImpExData.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        R.a item2 = this.b(item);
        return item2;
    }

    public R.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.AutomationEnabled;
        String text = item.getIdentifier();
        Boolean item2 = view.g(text);
        L.c item3 = L.c.AutomationPinCode;
        String text2 = item3.getIdentifier();
        String text3 = view.p(text2);
        return new R.a(item2, text3);
    }

    public final R.a c() {
        return new R.a((Boolean) null, (String) null);
    }
}
