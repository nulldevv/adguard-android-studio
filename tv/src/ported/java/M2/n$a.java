package M2;

/** EventUserAgent.kt */
public final class n$a implements a3.a {
    public n$a() {}

    public n$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        M2.n item2 = this.b(item);
        return item2;
    }

    public M2.n b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        M2.o$a item = M2.o.j;
        Object object = view.p("device", (a3.a) item);
        M2.o item2 = (M2.o) object;
        M2.p$a item3 = M2.p.k;
        Object object2 = view.p("os", (a3.a) item3);
        M2.p item4 = (M2.p) object2;
        if (item4 != null) {
            return new M2.n(item2, item4);
        }
        M2.p item5 = new M2.p("", (String) null, "");
        return new M2.n(item2, item5);
    }
}
