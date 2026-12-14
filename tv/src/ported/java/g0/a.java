package g0;

/** BaseTimelineTerminal.kt */
public abstract class a implements g0.b {
    public static final g0.a$a c;
    public static final F2.n d;
    public final int a;
    public final q3.n b;

    static {
        g0.a$a item = new g0.a$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = g0.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        d = item3;
    }

    public a(int value, q3.n point) {
        kotlin.jvm.internal.p.f((Object) point, "point");
        this.a = value;
        this.b = point;
    }

    public int getId() {
        return this.a;
    }
}
