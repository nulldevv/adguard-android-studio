package k;

/** RawData.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        k.a item2 = this.b(item);
        return item2;
    }

    public k.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("version");
        if (integer == null) {
            k.b$a item = k.b.E;
            k.b item2 = item.b(view);
            return item2;
        }
        int value = integer.intValue();
        if (value != 1) {
            k.b$a item3 = k.b.E;
            k.b item4 = item3.b(view);
            return item4;
        }
        k.b$a item5 = k.b.E;
        k.b item6 = item5.b(view);
        return item6;
    }
}
