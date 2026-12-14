package G1;

/** UserscriptMeta_N85_7efee084.kt */
public final class C$a implements X3.a {
    public C$a() {}

    public C$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        G1.C item2 = this.b(item);
        return item2;
    }

    public G1.C b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        Boolean item = view.g("enabled");
        String text2 = view.p("url");
        Long item2 = view.a("lastTimeDownloaded");
        return new G1.C(text, item, text2, item2);
    }
}
