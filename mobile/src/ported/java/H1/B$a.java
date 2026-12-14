package H1;

/** UserscriptJsonDto_N86_4509e61d.kt */
public final class B$a implements X3.a {
    public B$a() {}

    public B$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        H1.B item2 = this.b(item);
        return item2;
    }

    public H1.B b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        H1.C$a item = H1.C.l;
        Object object = view.q("meta", (X3.a) item);
        H1.C item2 = (H1.C) object;
        String text = view.p("pathToJsonMeta");
        String text2 = view.p("pathToSource");
        return new H1.B(item2, text, text2);
    }
}
