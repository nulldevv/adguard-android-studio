package G7;

/** ReflectionTypes.kt */
public final class j$b {
    public j$b() {}

    public j$b(kotlin.jvm.internal.h item) {
        this();
    }

    public final A8.G a(J7.H module) {
        kotlin.jvm.internal.p.g((Object) module, "module");
        i8.b item = G7.k$a.u0;
        J7.e item2 = J7.x.a(module, item);
        if (item2 != null) {
            A8.d0$a item3 = A8.d0.i;
            A8.d0 item4 = item3.i();
            A8.h0 item5 = ((J7.h) item2).h();
            java.util.List list = item5.getParameters();
            kotlin.jvm.internal.p.f((Object) list, "getParameters(...)");
            Object object = f7.q.M0(list);
            kotlin.jvm.internal.p.f(object, "single(...)");
            J7.g0 item6 = (J7.g0) object;
            A8.V item7 = new A8.V(item6);
            java.util.List list2 = f7.q.e((Object) item7);
            A8.O item8 = A8.H.g(item4, item2, list2);
            return item8;
        }
        return null;
    }
}
