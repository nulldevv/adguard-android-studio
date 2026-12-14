package H1;

/** OutboundProxy_N86_4509e61d.kt */
public final class p$a implements X3.a {
    public p$a() {}

    public p$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        H1.p item2 = this.b(item);
        return item2;
    }

    public H1.p b(c4.a item) {
        kotlin.jvm.internal.p.g((Object) item, "view");
        Integer integer = item.b("id");
        String text = item.p("name");
        if (text != null) {
            H1.p$b$a item2 = H1.p$b.q;
            Object object = item.q("settings", (X3.a) item2);
            H1.p$b item3 = (H1.p$b) object;
            Boolean item4 = item.g("orbotIntegration");
            if (item4 == null) {
                if (item3 != null) {
                    return new H1.p(integer, text, item3, false);
                }
                H1.p$b item5 = new H1.p$b((String) null, 0, (H1.o) null, (String) null, (String) null, false, false, false, false, 511, (kotlin.jvm.internal.h) null);
                return new H1.p(integer, text, item5, false);
            }
            boolean flag = item4.booleanValue();
            if (item3 != null) {
                return new H1.p(integer, text, item3, flag);
            }
            H1.p$b item6 = new H1.p$b((String) null, 0, (H1.o) null, (String) null, (String) null, false, false, false, false, 511, (kotlin.jvm.internal.h) null);
            return new H1.p(integer, text, item6, flag);
        }
        H1.p$b$a item7 = H1.p$b.q;
        Object object2 = item.q("settings", (X3.a) item7);
        H1.p$b item8 = (H1.p$b) object2;
        Boolean item9 = item.g("orbotIntegration");
        if (item9 == null) {
            if (item8 != null) {
                return new H1.p(integer, "", item8, false);
            }
            H1.p$b item10 = new H1.p$b((String) null, 0, (H1.o) null, (String) null, (String) null, false, false, false, false, 511, (kotlin.jvm.internal.h) null);
            return new H1.p(integer, "", item10, false);
        }
        boolean flag2 = item9.booleanValue();
        if (item8 != null) {
            return new H1.p(integer, "", item8, flag2);
        }
        H1.p$b item11 = new H1.p$b((String) null, 0, (H1.o) null, (String) null, (String) null, false, false, false, false, 511, (kotlin.jvm.internal.h) null);
        return new H1.p(integer, "", item11, flag2);
    }
}
