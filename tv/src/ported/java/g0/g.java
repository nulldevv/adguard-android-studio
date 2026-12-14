package g0;

/** TimelineZipTerminal.kt */
public abstract class g extends g0.a {
    public static final g0.g$a f;
    public static final F2.n g;
    public final u3.j e;

    static {
        g0.g$a item = new g0.g$a((kotlin.jvm.internal.h) null);
        f = item;
        F2.q item2 = F2.q.a;
        Class type = g0.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        g = item3;
    }

    public g(int value, q3.n point, u3.j zipper) {
        super(value, point);
        kotlin.jvm.internal.p.f((Object) point, "point");
        kotlin.jvm.internal.p.f((Object) zipper, "zipper");
        this.e = zipper;
    }
}
