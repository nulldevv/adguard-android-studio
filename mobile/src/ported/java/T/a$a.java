package T;

/** DnsFilterImpExEntry.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        T.a item2 = this.b(item);
        return item2;
    }

    public T.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        T.b$a item = T.b.s;
        Object object = view.q("meta", (X3.a) item);
        T.b item2 = (T.b) object;
        String text = view.p("relativePathToFilteringRules");
        return new T.a(item2, text);
    }
}
