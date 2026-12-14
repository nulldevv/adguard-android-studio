package Q;

/** ExtensionMetaImpExEntry.kt */
public final class b$a implements a3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        Q.b item2 = this.b(item);
        return item2;
    }

    public Q.b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("name");
        Boolean item = view.g("enabled");
        String text2 = view.o("url");
        Long item2 = view.a("lastTimeDownloaded");
        return new Q.b(text, item, text2, item2);
    }
}
