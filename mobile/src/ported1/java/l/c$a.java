package l;

/** PreSetFilterMeta.kt */
public final class c$a implements X3.a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        l.c item2 = this.b(item);
        return item2;
    }

    public l.c b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("id");
        if (integer == null) {
            Boolean item = view.g("enable");
            if (item == null) {
                return new l.c(-1, false);
            }
            boolean flag = item.booleanValue();
            return new l.c(-1, flag);
        }
        int value = integer.intValue();
        Boolean item2 = view.g("enable");
        if (item2 == null) {
            return new l.c(value, false);
        }
        boolean flag2 = item2.booleanValue();
        return new l.c(value, flag2);
    }
}
