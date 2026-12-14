package h1;

/** FilterMeta.kt */
public final class b$a implements a3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        h1.b item2 = this.b(item);
        return item2;
    }

    public h1.b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Integer integer = view.b("id");
        if (integer == null) {
            Boolean item = view.g("enabled");
            if (item == null) {
                Boolean item2 = view.g("trusted");
                if (item2 == null) {
                    return new h1.b(-1, false, false);
                }
                boolean flag = item2.booleanValue();
                return new h1.b(-1, false, flag);
            }
            boolean flag2 = item.booleanValue();
            Boolean item3 = view.g("trusted");
            if (item3 == null) {
                return new h1.b(-1, flag2, false);
            }
            boolean flag3 = item3.booleanValue();
            return new h1.b(-1, flag2, flag3);
        }
        int value = integer.intValue();
        Boolean item4 = view.g("enabled");
        if (item4 == null) {
            Boolean item5 = view.g("trusted");
            if (item5 == null) {
                return new h1.b(value, false, false);
            }
            boolean flag4 = item5.booleanValue();
            return new h1.b(value, false, flag4);
        }
        boolean flag5 = item4.booleanValue();
        Boolean item6 = view.g("trusted");
        if (item6 == null) {
            return new h1.b(value, flag5, false);
        }
        boolean flag6 = item6.booleanValue();
        return new h1.b(value, flag5, flag6);
    }
}
