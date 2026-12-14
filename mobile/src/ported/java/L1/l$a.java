package L1;

/** FilterJsonDto_N93_3707ec4543.kt */
public final class l$a implements X3.a {
    public l$a() {}

    public l$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.l item2 = this.b(item);
        return item2;
    }

    public L1.l b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L1.m$a item = L1.m.t;
        Object object = view.q("meta", (X3.a) item);
        L1.m item2 = (L1.m) object;
        String text = view.p("relativePathToFilteringRules");
        return new L1.l(item2, text);
    }
}
