package f0;

/** SamsungPaySettingsImpExData.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        f0.a item2 = this.b(item);
        return item2;
    }

    public f0.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.DetectSamsungPayEnabled;
        String text = item.getIdentifier();
        Boolean item2 = view.g(text);
        return new f0.a(item2);
    }

    public final f0.a c() {
        return new f0.a((Boolean) null);
    }
}
