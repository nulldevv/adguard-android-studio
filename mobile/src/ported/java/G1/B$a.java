package G1;

/** UserscriptJsonDto_N85_7efee084.kt */
public final class B$a implements X3.a {
    public B$a() {}

    public B$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        G1.B item2 = this.b(item);
        return item2;
    }

    public G1.B b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G1.C$a item = G1.C.l;
        Object object = view.q("meta", (X3.a) item);
        G1.C item2 = (G1.C) object;
        String text = view.p("pathToJsonMeta");
        String text2 = view.p("pathToSource");
        return new G1.B(item2, text, text2);
    }
}
