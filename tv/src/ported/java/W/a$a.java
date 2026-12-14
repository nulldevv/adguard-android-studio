package W;

/** LocalizationSettingsImpExData.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        W.a item2 = this.b(item);
        return item2;
    }

    public W.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.FiltersLocalizations;
        String text = item.getIdentifier();
        W.a$a$a item2 = W.a$a$a.e;
        e3.a item3 = new e3.a((B6.a) item2);
        Object object = view.p(text, (a3.a) item3);
        java.util.Map map = (java.util.Map) object;
        J.b item4 = J.b.TagsLocalizations;
        String text2 = item4.getIdentifier();
        W.a$a$b item5 = W.a$a$b.e;
        e3.a item6 = new e3.a((B6.a) item5);
        Object object2 = view.p(text2, (a3.a) item6);
        java.util.Map map2 = (java.util.Map) object2;
        return new W.a(map, map2);
    }

    public final W.a c() {
        return new W.a((java.util.Map) null, (java.util.Map) null);
    }
}
