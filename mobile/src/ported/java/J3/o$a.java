package J3;

/** EventUserAgent.kt */
public final class o$a implements X3.a {
    public o$a() {}

    public o$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        J3.o item2 = this.b(item);
        return item2;
    }

    public J3.o b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        J3.p$a item = J3.p.j;
        Object object = view.q("device", (X3.a) item);
        J3.p item2 = (J3.p) object;
        J3.q$a item3 = J3.q.k;
        Object object2 = view.q("os", (X3.a) item3);
        J3.q item4 = (J3.q) object2;
        if (item4 != null) {
            return new J3.o(item2, item4);
        }
        J3.q item5 = new J3.q("", (String) null, "");
        return new J3.o(item2, item5);
    }
}
