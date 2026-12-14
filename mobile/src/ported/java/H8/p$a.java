package H8;

/** modifierChecks.kt */
public final class p$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final H8.p$a e;

    static {
        H8.p$a item = new H8.p$a();
        e = item;
    }

    public p$a() {
        super(1);
    }

    public final String a(J7.y item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$$receiver");
        java.util.List list = ((J7.a) item).i();
        kotlin.jvm.internal.p.f((Object) list, "getValueParameters(...)");
        Object object = f7.q.y0(list);
        J7.k0 item2 = (J7.k0) object;
        if (item2 == null) {
            H8.p item3 = H8.p.a;
            if (0 != 0) {
                return null;
            }
            return "last parameter should not have a default value or be a vararg";
        }
        boolean flag = q8.c.c(item2);
        if (flag) {
            H8.p item4 = H8.p.a;
            if (0 != 0) {
                return null;
            }
            return "last parameter should not have a default value or be a vararg";
        }
        A8.G item5 = item2.d0();
        if (item5 != null) {
            H8.p item6 = H8.p.a;
            if (0 != 0) {
                return null;
            }
            return "last parameter should not have a default value or be a vararg";
        }
        H8.p item7 = H8.p.a;
        if (1 != 0) {
            return null;
        }
        return "last parameter should not have a default value or be a vararg";
    }

    public Object invoke(Object object) {
        J7.y item = (J7.y) object;
        String text = this.a(item);
        return text;
    }
}
