package U;

/** ExtensionImpExEntry.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        U.a item2 = this.b(item);
        return item2;
    }

    public U.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        U.b$a item = U.b.l;
        Object object = view.q("meta", (X3.a) item);
        U.b item2 = (U.b) object;
        String text = view.p("pathToJsonMeta");
        String text2 = view.p("pathToSource");
        return new U.a(item2, text, text2);
    }
}
