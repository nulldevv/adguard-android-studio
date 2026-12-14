package G1;

/** OutboundProxy_N85_7efee084.kt */
public final class q$a implements X3.a {
    public q$a() {}

    public q$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        G1.q item2 = this.b(item);
        return item2;
    }

    public G1.q b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("id");
        String text = view.p("name");
        if (text != null) {
            G1.q$b$a item = G1.q$b.p;
            Object object = view.q("settings", (X3.a) item);
            G1.q$b item2 = (G1.q$b) object;
            if (item2 != null) {
                Boolean item3 = view.g("orbotIntegration");
                if (item3 == null) {
                    return new G1.q(integer, text, item2, false);
                }
                boolean flag = item3.booleanValue();
                return new G1.q(integer, text, item2, flag);
            }
            G1.q$b item4 = new G1.q$b((String) null, 0, (G1.p) null, (String) null, (String) null, false, false, false, 255, (kotlin.jvm.internal.h) null);
            Boolean item5 = view.g("orbotIntegration");
            if (item5 == null) {
                return new G1.q(integer, text, item4, false);
            }
            boolean flag2 = item5.booleanValue();
            return new G1.q(integer, text, item4, flag2);
        }
        G1.q$b$a item6 = G1.q$b.p;
        Object object2 = view.q("settings", (X3.a) item6);
        G1.q$b item7 = (G1.q$b) object2;
        if (item7 != null) {
            Boolean item8 = view.g("orbotIntegration");
            if (item8 == null) {
                return new G1.q(integer, "", item7, false);
            }
            boolean flag3 = item8.booleanValue();
            return new G1.q(integer, "", item7, flag3);
        }
        G1.q$b item9 = new G1.q$b((String) null, 0, (G1.p) null, (String) null, (String) null, false, false, false, 255, (kotlin.jvm.internal.h) null);
        Boolean item10 = view.g("orbotIntegration");
        if (item10 == null) {
            return new G1.q(integer, "", item9, false);
        }
        boolean flag4 = item10.booleanValue();
        return new G1.q(integer, "", item9, flag4);
    }
}
