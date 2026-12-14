package b0;

/** SamsungPaySettingsImpExData.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        b0.a item2 = this.b(item);
        return item2;
    }

    public b0.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.DetectSamsungPayEnabled;
        String text = item.getIdentifier();
        Boolean item2 = view.g(text);
        return new b0.a(item2);
    }

    public final b0.a c() {
        return new b0.a((Boolean) null);
    }
}
