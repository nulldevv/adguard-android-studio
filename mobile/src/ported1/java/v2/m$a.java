package v2;

/** GeneralSuggestionResponse.kt */
public final class m$a implements X3.a {
    public m$a() {}

    public m$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        v2.m item2 = this.b(item);
        return item2;
    }

    public v2.m b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        v2.m$a$a item = v2.m$a$a.e;
        java.util.List list = view.h((kotlin.jvm.functions.Function1) item);
        if (list == null) {
            java.util.List list2 = f7.q.m();
            return new v2.m(list2);
        }
        java.util.List list3 = f7.q.i0((Iterable) list);
        if (list3 == null) {
            java.util.List list4 = f7.q.m();
            return new v2.m(list4);
        }
        java.util.List list5 = f7.q.z((Iterable) list3);
        if (list5 == null) {
            java.util.List list6 = f7.q.m();
            return new v2.m(list6);
        }
        java.util.List list7 = f7.q.i0((Iterable) list5);
        if (list7 == null) {
            java.util.List list8 = f7.q.m();
            return new v2.m(list8);
        }
        return new v2.m(list7);
    }
}
