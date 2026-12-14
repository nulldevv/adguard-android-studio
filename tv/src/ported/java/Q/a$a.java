package Q;

/** ExtensionImpExEntry.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        Q.a item2 = this.b(item);
        return item2;
    }

    public Q.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Q.b$a item = Q.b.l;
        Object object = view.p("meta", (a3.a) item);
        Q.b item2 = (Q.b) object;
        String text = view.o("pathToJsonMeta");
        String text2 = view.o("pathToSource");
        return new Q.a(item2, text, text2);
    }
}
