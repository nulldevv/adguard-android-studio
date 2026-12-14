package L1;

/** UserscriptInfo_N93_3707ec4543.kt */
public final class M$a implements X3.a {
    public M$a() {}

    public M$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.M item2 = this.b(item);
        return item2;
    }

    public L1.M b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        String text2 = view.p("url");
        Boolean item = view.g("enabled");
        String text3 = view.p("sourcePath");
        String text4 = view.p("metaPath");
        Long item2 = view.a("lastUpdateTime");
        L1.M item3 = new L1.M(text, text2, item, text3, text4, item2);
        return item3;
    }
}
