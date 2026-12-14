package L1;

/** UserscriptJsonDto_N93_3707ec4543.kt */
public final class N$a implements X3.a {
    public N$a() {}

    public N$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.N item2 = this.b(item);
        return item2;
    }

    public L1.N b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L1.O$a item = L1.O.l;
        Object object = view.q("meta", (X3.a) item);
        L1.O item2 = (L1.O) object;
        String text = view.p("pathToJsonMeta");
        String text2 = view.p("pathToSource");
        return new L1.N(item2, text, text2);
    }
}
