package O6;

/** ReflectionTypes.kt */
public final class j$b {
    public j$b() {}

    public j$b(kotlin.jvm.internal.h item) {
        this();
    }

    public final I7.G a(R6.H module) {
        kotlin.jvm.internal.p.f((Object) module, "module");
        q7.b item = O6.k$a.u0;
        R6.e item2 = R6.x.a(module, item);
        if (item2 != null) {
            I7.d0$a item3 = I7.d0.i;
            I7.d0 item4 = item3.i();
            I7.h0 item5 = ((R6.h) item2).h();
            java.util.List list = item5.getParameters();
            kotlin.jvm.internal.p.e((Object) list, "getParameters(...)");
            Object object = n6.q.M0(list);
            kotlin.jvm.internal.p.e(object, "single(...)");
            R6.g0 item6 = (R6.g0) object;
            I7.V item7 = new I7.V(item6);
            java.util.List list2 = n6.q.e((Object) item7);
            I7.O item8 = I7.H.g(item4, item2, list2);
            return item8;
        }
        return null;
    }
}
