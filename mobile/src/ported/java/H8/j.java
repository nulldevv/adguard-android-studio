package H8;

/** modifierChecks.kt */
public final class j implements H8.f {
    public static final H8.j a;
    public static final String b;

    static {
        H8.j item = new H8.j();
        a = item;
        b = "second parameter must be of type KProperty<*> or its supertype";
    }

    public j() {}

    public String a(J7.y item) {
        return H8.f$a.a((H8.f) this, item);
    }

    public boolean b(J7.y functionDescriptor) {
        kotlin.jvm.internal.p.g((Object) functionDescriptor, "functionDescriptor");
        java.util.List list = ((J7.a) functionDescriptor).i();
        Object object = list.get(1);
        J7.k0 item = (J7.k0) object;
        G7.j$b item2 = G7.j.k;
        kotlin.jvm.internal.p.d((Object) item);
        J7.H item3 = q8.c.p((J7.m) item);
        A8.G item4 = item2.a(item3);
        if (item4 == null) {
            return false;
        }
        A8.G item5 = ((J7.j0) item).getType();
        kotlin.jvm.internal.p.f((Object) item5, "getType(...)");
        A8.G item6 = F8.a.v(item5);
        boolean flag = F8.a.r(item4, item6);
        return flag;
    }

    public String getDescription() {
        return H8.j.b;
    }
}
