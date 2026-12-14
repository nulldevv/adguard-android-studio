package a0;

/** LocalizationSettingsImpExData.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        a0.a item2 = this.b(item);
        return item2;
    }

    public a0.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.FiltersLocalizations;
        String text = item.getIdentifier();
        a0.a$a$a item2 = a0.a$a$a.e;
        b4.a item3 = new b4.a((t7.a) item2);
        Object object = view.q(text, (X3.a) item3);
        java.util.Map map = (java.util.Map) object;
        L.c item4 = L.c.TagsLocalizations;
        String text2 = item4.getIdentifier();
        a0.a$a$b item5 = a0.a$a$b.e;
        b4.a item6 = new b4.a((t7.a) item5);
        Object object2 = view.q(text2, (X3.a) item6);
        java.util.Map map2 = (java.util.Map) object2;
        return new a0.a(map, map2);
    }

    public final a0.a c() {
        return new a0.a((java.util.Map) null, (java.util.Map) null);
    }
}
