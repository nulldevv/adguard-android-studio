package L1;

/** UserscriptMeta_N93_3707ec4543.kt */
public final class O$a implements X3.a {
    public O$a() {}

    public O$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.O item2 = this.b(item);
        return item2;
    }

    public L1.O b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        Boolean item = view.g("enabled");
        String text2 = view.p("url");
        Long item2 = view.a("lastTimeDownloaded");
        return new L1.O(text, item, text2, item2);
    }
}
