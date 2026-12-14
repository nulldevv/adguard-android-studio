package y;

/** EventUserAgent.kt */
public final class e$a implements a3.a {
    public e$a() {}

    public e$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        y.e item2 = this.b(item);
        return item2;
    }

    public y.e b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        y.f$a item = y.f.j;
        Object object = view.p("device", (a3.a) item);
        y.f item2 = (y.f) object;
        y.g$a item3 = y.g.k;
        Object object2 = view.p("os", (a3.a) item3);
        y.g item4 = (y.g) object2;
        if (item4 != null) {
            return new y.e(item2, item4);
        }
        y.g item5 = new y.g("", (String) null, "");
        return new y.e(item2, item5);
    }
}
