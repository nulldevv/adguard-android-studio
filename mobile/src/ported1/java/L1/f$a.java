package L1;

/** DnsFilterJsonDto_N93_3707ec4543.kt */
public final class f$a implements X3.a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.f item2 = this.b(item);
        return item2;
    }

    public L1.f b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L1.g$a item = L1.g.t;
        Object object = view.q("meta", (X3.a) item);
        L1.g item2 = (L1.g) object;
        String text = view.p("relativePathToFilteringRules");
        return new L1.f(item2, text);
    }
}
