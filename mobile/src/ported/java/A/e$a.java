package A;

/** EventUserAgent.kt */
public final class e$a implements X3.a {
    public e$a() {}

    public e$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        A.e item2 = this.b(item);
        return item2;
    }

    public A.e b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        A.f$a item = A.f.j;
        Object object = view.q("device", (X3.a) item);
        A.f item2 = (A.f) object;
        A.g$a item3 = A.g.k;
        Object object2 = view.q("os", (X3.a) item3);
        A.g item4 = (A.g) object2;
        if (item4 != null) {
            return new A.e(item2, item4);
        }
        A.g item5 = new A.g("", (String) null, "");
        return new A.e(item2, item5);
    }
}
