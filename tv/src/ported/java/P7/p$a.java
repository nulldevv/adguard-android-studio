package P7;

/** modifierChecks.kt */
public final class p$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final P7.p$a e;

    static {
        P7.p$a item = new P7.p$a();
        e = item;
    }

    public p$a() {
        super(1);
    }

    public final String a(R6.y item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$$receiver");
        java.util.List list = ((R6.a) item).i();
        kotlin.jvm.internal.p.e((Object) list, "getValueParameters(...)");
        Object object = n6.q.z0(list);
        R6.k0 item2 = (R6.k0) object;
        if (item2 == null) {
            P7.p item3 = P7.p.a;
            if (0 != 0) {
                return null;
            }
            return "last parameter should not have a default value or be a vararg";
        }
        boolean flag = y7.c.c(item2);
        if (flag) {
            P7.p item4 = P7.p.a;
            if (0 != 0) {
                return null;
            }
            return "last parameter should not have a default value or be a vararg";
        }
        I7.G item5 = item2.g0();
        if (item5 != null) {
            P7.p item6 = P7.p.a;
            if (0 != 0) {
                return null;
            }
            return "last parameter should not have a default value or be a vararg";
        }
        P7.p item7 = P7.p.a;
        if (1 != 0) {
            return null;
        }
        return "last parameter should not have a default value or be a vararg";
    }

    public Object invoke(Object object) {
        R6.y item = (R6.y) object;
        String text = this.a(item);
        return text;
    }
}
