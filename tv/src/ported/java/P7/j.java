package P7;

/** modifierChecks.kt */
public final class j implements P7.f {
    public static final P7.j a;
    public static final String b;

    static {
        P7.j item = new P7.j();
        a = item;
        b = "second parameter must be of type KProperty<*> or its supertype";
    }

    public j() {}

    public boolean a(R6.y functionDescriptor) {
        kotlin.jvm.internal.p.f((Object) functionDescriptor, "functionDescriptor");
        java.util.List list = ((R6.a) functionDescriptor).i();
        Object object = list.get(1);
        R6.k0 item = (R6.k0) object;
        O6.j$b item2 = O6.j.k;
        kotlin.jvm.internal.p.c((Object) item);
        R6.H item3 = y7.c.p((R6.m) item);
        I7.G item4 = item2.a(item3);
        if (item4 == null) {
            return false;
        }
        I7.G item5 = ((R6.j0) item).getType();
        kotlin.jvm.internal.p.e((Object) item5, "getType(...)");
        I7.G item6 = N7.a.v(item5);
        boolean flag = N7.a.r(item4, item6);
        return flag;
    }

    public String b(R6.y item) {
        return P7.f$a.a((P7.f) this, item);
    }

    public String getDescription() {
        return P7.j.b;
    }
}
