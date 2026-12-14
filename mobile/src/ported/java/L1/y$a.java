package L1;

/** OutboundProxy_N93_3707ec4543.kt */
public final class y$a implements X3.a {
    public y$a() {}

    public y$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.y item2 = this.b(item);
        return item2;
    }

    public L1.y b(c4.a item) {
        kotlin.jvm.internal.p.g((Object) item, "view");
        Integer integer = item.b("id");
        String text = item.p("name");
        if (text != null) {
            L1.y$b$a item2 = L1.y$b.q;
            Object object = item.q("settings", (X3.a) item2);
            L1.y$b item3 = (L1.y$b) object;
            Boolean item4 = item.g("orbotIntegration");
            if (item4 == null) {
                if (item3 != null) {
                    return new L1.y(integer, text, item3, false);
                }
                L1.y$b item5 = new L1.y$b((String) null, 0, (L1.x) null, (String) null, (String) null, false, false, false, false, 511, (kotlin.jvm.internal.h) null);
                return new L1.y(integer, text, item5, false);
            }
            boolean flag = item4.booleanValue();
            if (item3 != null) {
                return new L1.y(integer, text, item3, flag);
            }
            L1.y$b item6 = new L1.y$b((String) null, 0, (L1.x) null, (String) null, (String) null, false, false, false, false, 511, (kotlin.jvm.internal.h) null);
            return new L1.y(integer, text, item6, flag);
        }
        L1.y$b$a item7 = L1.y$b.q;
        Object object2 = item.q("settings", (X3.a) item7);
        L1.y$b item8 = (L1.y$b) object2;
        Boolean item9 = item.g("orbotIntegration");
        if (item9 == null) {
            if (item8 != null) {
                return new L1.y(integer, "", item8, false);
            }
            L1.y$b item10 = new L1.y$b((String) null, 0, (L1.x) null, (String) null, (String) null, false, false, false, false, 511, (kotlin.jvm.internal.h) null);
            return new L1.y(integer, "", item10, false);
        }
        boolean flag2 = item9.booleanValue();
        if (item8 != null) {
            return new L1.y(integer, "", item8, flag2);
        }
        L1.y$b item11 = new L1.y$b((String) null, 0, (L1.x) null, (String) null, (String) null, false, false, false, false, 511, (kotlin.jvm.internal.h) null);
        return new L1.y(integer, "", item11, flag2);
    }
}
