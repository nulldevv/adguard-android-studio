package G1;

/** UserscriptInfo_N85_7efee084.kt */
public final class A$a implements X3.a {
    public A$a() {}

    public A$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        G1.A item2 = this.b(item);
        return item2;
    }

    public G1.A b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        String text2 = view.p("url");
        Boolean item = view.g("enabled");
        String text3 = view.p("sourcePath");
        String text4 = view.p("metaPath");
        Long item2 = view.a("lastUpdateTime");
        G1.A item3 = new G1.A(text, text2, item, text3, text4, item2);
        return item3;
    }
}
