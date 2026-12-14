package P;

/** DnsFilterImpExEntry.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        P.a item2 = this.b(item);
        return item2;
    }

    public P.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        P.b$a item = P.b.s;
        Object object = view.p("meta", (a3.a) item);
        P.b item2 = (P.b) object;
        String text = view.o("relativePathToFilteringRules");
        return new P.a(item2, text);
    }
}
