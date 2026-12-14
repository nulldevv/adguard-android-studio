package U;

/** ExtensionMetaImpExEntry.kt */
public final class b$a implements X3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        U.b item2 = this.b(item);
        return item2;
    }

    public U.b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        Boolean item = view.g("enabled");
        String text2 = view.p("url");
        Long item2 = view.a("lastTimeDownloaded");
        return new U.b(text, item, text2, item2);
    }
}
